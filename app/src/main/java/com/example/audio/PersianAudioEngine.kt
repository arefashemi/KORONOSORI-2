package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import com.example.model.BeatStrength
import com.example.model.SoundType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.floor
import kotlin.math.sin

class PersianAudioEngine {

    private val sampleRate = 44100
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val activeTracks = mutableListOf<AudioTrack>()
    private val trackLock = Any()

    private val noteCache = java.util.concurrent.ConcurrentHashMap<String, ShortArray>()
    private val clickCache = java.util.concurrent.ConcurrentHashMap<String, ShortArray>()

    init {
        scope.launch {
            listOf(BeatStrength.ACCENT, BeatStrength.MEDIUM, BeatStrength.NORMAL).forEach { strength ->
                val key = "${SoundType.WOODBLOCK.name}_${strength.name}_85"
                clickCache.getOrPut(key) { synthesizeClick(SoundType.WOODBLOCK, strength, 0.85) }
            }
        }
    }

    fun playTone(freqHz: Double, durationSec: Double = 0.48, peakGain: Double = 0.25) {
        scope.launch {
            val roundedFreq = (freqHz * 100.0).toInt()
            val key = "${roundedFreq}_${(durationSec * 100).toInt()}_${(peakGain * 100).toInt()}"
            val pcm = noteCache[key] ?: synthesizeMicrotonalNote(freqHz, durationSec, peakGain).also {
                if (noteCache.size < 64) noteCache[key] = it
            }
            playPcmBuffer(pcm)
        }
    }

    fun playMetronomeClick(soundType: SoundType, strength: BeatStrength, volume: Float = 0.85f) {
        if (strength == BeatStrength.MUTE) return
        scope.launch {
            val volKey = (volume * 100).toInt()
            val key = "${soundType.name}_${strength.name}_$volKey"
            val pcm = clickCache[key] ?: synthesizeClick(soundType, strength, volume.toDouble()).also {
                if (clickCache.size < 24) clickCache[key] = it
            }
            playPcmBuffer(pcm)
        }
    }

    fun stopAllTones() {
        synchronized(trackLock) {
            val iterator = activeTracks.iterator()
            while (iterator.hasNext()) {
                val track = iterator.next()
                try {
                    if (track.playState == AudioTrack.PLAYSTATE_PLAYING) {
                        track.stop()
                    }
                    track.release()
                } catch (_: Exception) {
                }
                iterator.remove()
            }
        }
    }

    fun release() {
        stopAllTones()
        scope.cancel()
    }

    private fun playPcmBuffer(pcm: ShortArray) {
        if (pcm.isEmpty()) return
        val byteSize = pcm.size * 2
        val track = try {
            AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setTransferMode(AudioTrack.MODE_STATIC)
                .setBufferSizeInBytes(byteSize)
                .build()
        } catch (_: Exception) {
            return
        }

        try {
            track.write(pcm, 0, pcm.size)
            synchronized(trackLock) {
                activeTracks.add(track)
            }
            track.setNotificationMarkerPosition(pcm.size)
            track.setPlaybackPositionUpdateListener(object : AudioTrack.OnPlaybackPositionUpdateListener {
                override fun onMarkerReached(t: AudioTrack?) {
                    synchronized(trackLock) {
                        activeTracks.remove(track)
                    }
                    try {
                        track.release()
                    } catch (_: Exception) {
                    }
                }

                override fun onPeriodicNotification(t: AudioTrack?) {}
            })
            track.play()
        } catch (_: Exception) {
            synchronized(trackLock) {
                activeTracks.remove(track)
            }
            try {
                track.release()
            } catch (_: Exception) {
            }
        }
    }

    private fun synthesizeMicrotonalNote(
        freqHz: Double,
        durationSec: Double,
        peakGain: Double
    ): ShortArray {
        val totalSamples = (sampleRate * durationSec).toInt()
        val pcm = ShortArray(totalSamples)
        var phase = 0.0
        var lowPassOut = 0.0
        val attackSamples = (0.04 * sampleRate).toInt().coerceAtLeast(1)

        for (i in 0 until totalSamples) {
            val t = i.toDouble() / sampleRate
            // Triangle wave in [-1, 1]
            phase += freqHz / sampleRate
            if (phase >= 1.0) phase -= floor(phase)
            val tri = 2.0 * abs(2.0 * phase - 1.0) - 1.0

            // Exponential lowpass cutoff sweep 1200Hz -> 350Hz
            val cutoff = 350.0 + (1200.0 - 350.0) * exp(-6.0 * (t / durationSec))
            val rc = 1.0 / (2.0 * PI * cutoff)
            val dt = 1.0 / sampleRate
            val alpha = dt / (rc + dt)
            lowPassOut += alpha * (tri - lowPassOut)

            // Smooth attack and exponential decay envelope
            val env = if (i < attackSamples) {
                i.toDouble() / attackSamples
            } else {
                val decayProgress = (i - attackSamples).toDouble() / (totalSamples - attackSamples).coerceAtLeast(1)
                exp(-5.5 * decayProgress)
            }

            val sample = (lowPassOut * env * peakGain * 32767.0).toInt().coerceIn(-32767, 32767)
            pcm[i] = sample.toShort()
        }
        return pcm
    }

    private fun synthesizeClick(
        soundType: SoundType,
        strength: BeatStrength,
        volume: Double
    ): ShortArray {
        val volMult = when (strength) {
            BeatStrength.ACCENT -> 1.0
            BeatStrength.MEDIUM -> 0.75
            BeatStrength.NORMAL -> 0.55
            BeatStrength.MUTE -> 0.0
        }
        val effectiveVol = (volume * volMult).coerceIn(0.0, 1.0)

        val durationSec = when (soundType) {
            SoundType.WOODBLOCK -> 0.055
            SoundType.BEEP -> 0.050
            SoundType.TICK -> 0.032
        }
        val totalSamples = (sampleRate * durationSec).toInt()
        val pcm = ShortArray(totalSamples)
        var phase = 0.0

        for (i in 0 until totalSamples) {
            val t = i.toDouble() / sampleRate
            val progress = t / durationSec

            val sampleVal = when (soundType) {
                SoundType.WOODBLOCK -> {
                    val baseFreq = when (strength) {
                        BeatStrength.ACCENT -> 1400.0
                        BeatStrength.MEDIUM -> 1050.0
                        else -> 780.0
                    }
                    val freq = baseFreq * exp(-1.8 * progress)
                    phase += freq / sampleRate
                    val wave = sin(2.0 * PI * phase)
                    val env = if (i < 80) i / 80.0 else exp(-7.5 * progress)
                    wave * env * effectiveVol * 0.85
                }
                SoundType.BEEP -> {
                    val pitch = when (strength) {
                        BeatStrength.ACCENT -> 1760.0
                        BeatStrength.MEDIUM -> 1320.0
                        else -> 880.0
                    }
                    phase += pitch / sampleRate
                    val wave = sin(2.0 * PI * phase)
                    val env = if (i < 80) i / 80.0 else exp(-6.5 * progress)
                    wave * env * effectiveVol * 0.5
                }
                SoundType.TICK -> {
                    val pitch = when (strength) {
                        BeatStrength.ACCENT -> 2400.0
                        BeatStrength.MEDIUM -> 1600.0
                        else -> 1100.0
                    }
                    val freq = 90.0 + (pitch - 90.0) * exp(-8.0 * progress)
                    phase += freq / sampleRate
                    if (phase >= 1.0) phase -= floor(phase)
                    val tri = 2.0 * abs(2.0 * phase - 1.0) - 1.0
                    val env = if (i < 44) i / 44.0 else exp(-9.0 * progress)
                    tri * env * effectiveVol * 0.75
                }
            }

            pcm[i] = (sampleVal * 32767.0).toInt().coerceIn(-32767, 32767).toShort()
        }
        return pcm
    }
}
