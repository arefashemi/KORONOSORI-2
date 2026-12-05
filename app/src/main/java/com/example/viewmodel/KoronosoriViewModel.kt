package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.PersianAudioEngine
import com.example.data.AppStrings
import com.example.data.KoronosoriPreferencesRepository
import com.example.data.TipsRepository
import com.example.model.AppLanguage
import com.example.model.AppView
import com.example.model.BeatStrength
import com.example.model.FavoriteScale
import com.example.model.InfoSubTab
import com.example.model.NotationSystem
import com.example.model.RhythmPreset
import com.example.model.SoundType
import com.example.theory.MusicTheory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.random.Random

data class KoronosoriUiState(
    val showSplash: Boolean = true,
    val lang: AppLanguage = AppLanguage.FA,
    val darkMode: Boolean = false,
    val notation: NotationSystem = NotationSystem.SOLFEGE,
    val currentView: AppView = AppView.HOME,
    val infoSubTab: InfoSubTab = InfoSubTab.ABOUT,
    val selectedScaleType: String = "شور",
    val selectedRoot: String = "سل",
    val selectedAccidental: String = "بکار",
    val showScaleInfoModal: Boolean = false,
    val playingIndex: Int? = null,
    val isLooping: Boolean = false,
    val favorites: List<FavoriteScale> = emptyList(),
    val favSearch: String = "",
    val favFilter: String? = null,
    val editingNoteId: String? = null,
    val editingNoteText: String = "",
    val appVersion: String = "1.0.0"
) {
    val resultNotes: List<String>
        get() = MusicTheory.getScaleNotes(selectedRoot, selectedAccidental, selectedScaleType)

    val isCurrentFavorite: Boolean
        get() = favorites.any {
            it.root == selectedRoot &&
                it.accidental == selectedAccidental &&
                it.scaleType == selectedScaleType
        }
}

data class MetronomeUiState(
    val numerator: Int = 4,
    val denominator: Int = 4,
    val beatPattern: List<BeatStrength> = listOf(
        BeatStrength.ACCENT,
        BeatStrength.NORMAL,
        BeatStrength.MEDIUM,
        BeatStrength.NORMAL
    ),
    val bpm: Int = 90,
    val isPlaying: Boolean = false,
    val currentBeat: Int = 0,
    val soundType: SoundType = SoundType.WOODBLOCK,
    val volume: Float = 0.85f,
    val isMuted: Boolean = false
)

class KoronosoriViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = KoronosoriPreferencesRepository(application)
    private val audioEngine = PersianAudioEngine()

    private val _uiState = MutableStateFlow(
        KoronosoriUiState(
            lang = prefsRepo.loadLanguage(),
            darkMode = prefsRepo.loadDarkMode(),
            notation = prefsRepo.loadNotation(),
            favorites = prefsRepo.loadFavorites()
        )
    )
    val uiState: StateFlow<KoronosoriUiState> = _uiState.asStateFlow()

    private val _metronomeState = MutableStateFlow(MetronomeUiState())
    val metronomeState: StateFlow<MetronomeUiState> = _metronomeState.asStateFlow()

    private var scalePlaybackJob: Job? = null
    private var metronomeJob: Job? = null
    private val tapTimes = mutableListOf<Long>()

    init {
        viewModelScope.launch {
            delay(1100L)
            _uiState.update { it.copy(showSplash = false) }
        }
    }

    fun dismissSplash() {
        _uiState.update { it.copy(showSplash = false) }
    }

    fun toggleLanguage() {
        _uiState.update { current ->
            val next = if (current.lang == AppLanguage.FA) AppLanguage.EN else AppLanguage.FA
            prefsRepo.saveLanguage(next)
            current.copy(lang = next)
        }
    }

    fun toggleNotation() {
        _uiState.update { current ->
            val next = if (current.notation == NotationSystem.SOLFEGE) NotationSystem.ALPHABET else NotationSystem.SOLFEGE
            prefsRepo.saveNotation(next)
            current.copy(notation = next)
        }
    }

    fun toggleDarkMode() {
        _uiState.update { current ->
            val next = !current.darkMode
            prefsRepo.saveDarkMode(next)
            current.copy(darkMode = next)
        }
    }

    fun navigateTo(view: AppView, infoSubTab: InfoSubTab? = null) {
        _uiState.update {
            if (it.currentView == view && (infoSubTab == null || it.infoSubTab == infoSubTab)) {
                it
            } else {
                it.copy(
                    currentView = view,
                    infoSubTab = infoSubTab ?: it.infoSubTab
                )
            }
        }
    }

    fun setInfoSubTab(tab: InfoSubTab) {
        _uiState.update { it.copy(infoSubTab = tab) }
    }

    fun toggleTipsView() {
        _uiState.update {
            val nextView = if (it.currentView == AppView.TIPS) AppView.HOME else AppView.TIPS
            it.copy(currentView = nextView)
        }
    }

    fun selectScaleType(scaleType: String) {
        stopPlayback()
        _uiState.update { it.copy(selectedScaleType = scaleType) }
    }

    fun selectRoot(root: String) {
        stopPlayback()
        _uiState.update { it.copy(selectedRoot = root) }
    }

    fun selectAccidental(accidental: String) {
        stopPlayback()
        _uiState.update { it.copy(selectedAccidental = accidental) }
    }

    fun setShowScaleInfoModal(show: Boolean) {
        _uiState.update { it.copy(showScaleInfoModal = show) }
    }

    // --- Favorites Actions ---

    fun toggleCurrentFavorite() {
        _uiState.update { state ->
            val exists = state.isCurrentFavorite
            val updated = if (exists) {
                state.favorites.filterNot {
                    it.root == state.selectedRoot &&
                        it.accidental == state.selectedAccidental &&
                        it.scaleType == state.selectedScaleType
                }
            } else {
                val newFav = FavoriteScale(
                    id = "${state.selectedRoot}-${state.selectedAccidental}-${state.selectedScaleType}-${System.currentTimeMillis()}",
                    root = state.selectedRoot,
                    accidental = state.selectedAccidental,
                    scaleType = state.selectedScaleType
                )
                state.favorites + newFav
            }
            prefsRepo.saveFavorites(updated)
            state.copy(favorites = updated)
        }
    }

    fun removeFavorite(id: String) {
        _uiState.update { state ->
            val updated = state.favorites.filterNot { it.id == id }
            prefsRepo.saveFavorites(updated)
            state.copy(favorites = updated)
        }
    }

    fun clearAllFavorites() {
        prefsRepo.saveFavorites(emptyList())
        _uiState.update { it.copy(favorites = emptyList(), favFilter = null) }
    }

    fun loadFavorite(fav: FavoriteScale) {
        stopPlayback()
        _uiState.update {
            it.copy(
                selectedRoot = fav.root,
                selectedAccidental = fav.accidental,
                selectedScaleType = fav.scaleType,
                currentView = AppView.HOME
            )
        }
    }

    fun updateFavSearch(query: String) {
        _uiState.update { it.copy(favSearch = query) }
    }

    fun updateFavFilter(filter: String?) {
        _uiState.update { it.copy(favFilter = filter) }
    }

    fun startEditingNote(fav: FavoriteScale) {
        _uiState.update {
            it.copy(editingNoteId = fav.id, editingNoteText = fav.note ?: "")
        }
    }

    fun updateEditingNoteText(text: String) {
        _uiState.update { it.copy(editingNoteText = text) }
    }

    fun cancelEditingNote() {
        _uiState.update { it.copy(editingNoteId = null, editingNoteText = "") }
    }

    fun saveFavoriteNote(id: String, noteText: String) {
        _uiState.update { state ->
            val trimmed = noteText.trim().ifEmpty { null }
            val updated = state.favorites.map { fav ->
                if (fav.id == id) fav.copy(note = trimmed) else fav
            }
            prefsRepo.saveFavorites(updated)
            state.copy(favorites = updated, editingNoteId = null, editingNoteText = "")
        }
    }

    // --- Scale Audio Playback ---

    fun stopPlayback() {
        scalePlaybackJob?.cancel()
        scalePlaybackJob = null
        audioEngine.stopAllTones()
        _uiState.update { it.copy(playingIndex = null, isLooping = false) }
    }

    fun playSingleNoteByIndex(index: Int) {
        val state = _uiState.value
        stopPlayback()
        val rawIntervals = MusicTheory.DASTGAH_INTERVALS_MAP[state.selectedScaleType] ?: MusicTheory.MAHUR_INTERVALS
        val fullIntervals = rawIntervals + 24
        val interval = fullIntervals.getOrElse(index) { 0 }
        val freq = MusicTheory.computeNoteFrequencyHz(state.selectedRoot, state.selectedAccidental, interval)

        audioEngine.playTone(freq, durationSec = 0.48, peakGain = 0.25)
        _uiState.update { it.copy(playingIndex = index) }

        scalePlaybackJob = viewModelScope.launch {
            delay(450L)
            _uiState.update { current ->
                if (current.playingIndex == index && !current.isLooping) {
                    current.copy(playingIndex = null)
                } else {
                    current
                }
            }
        }
    }

    fun playSingleNoteDirectly(root: String, accidental: String, intervalOffset: Int) {
        val freq = MusicTheory.computeNoteFrequencyHz(root, accidental, intervalOffset)
        audioEngine.playTone(freq, durationSec = 0.45, peakGain = 0.25)
    }

    fun playScale() {
        val state = _uiState.value
        if (state.playingIndex != null && !state.isLooping) {
            stopPlayback()
            return
        }
        startScaleSequence(
            root = state.selectedRoot,
            accidental = state.selectedAccidental,
            scaleType = state.selectedScaleType,
            loop = false
        )
    }

    fun playScaleLoop() {
        val state = _uiState.value
        if (state.isLooping) {
            stopPlayback()
            return
        }
        startScaleSequence(
            root = state.selectedRoot,
            accidental = state.selectedAccidental,
            scaleType = state.selectedScaleType,
            loop = true
        )
    }

    fun playFavoriteScaleDirectly(fav: FavoriteScale) {
        _uiState.update {
            it.copy(
                selectedRoot = fav.root,
                selectedAccidental = fav.accidental,
                selectedScaleType = fav.scaleType
            )
        }
        startScaleSequence(
            root = fav.root,
            accidental = fav.accidental,
            scaleType = fav.scaleType,
            loop = false
        )
    }

    private fun startScaleSequence(
        root: String,
        accidental: String,
        scaleType: String,
        loop: Boolean
    ) {
        stopPlayback()
        val rawIntervals = MusicTheory.DASTGAH_INTERVALS_MAP[scaleType] ?: MusicTheory.MAHUR_INTERVALS
        val fullIntervals = rawIntervals + 24
        val intervalMs = if (loop) 500L else 550L
        val noteDurationSec = if (loop) 0.45 else 0.50

        _uiState.update { it.copy(playingIndex = 0, isLooping = loop) }

        scalePlaybackJob = viewModelScope.launch {
            do {
                for (idx in fullIntervals.indices) {
                    if (!isActive) break
                    val freq = MusicTheory.computeNoteFrequencyHz(root, accidental, fullIntervals[idx])
                    _uiState.update { it.copy(playingIndex = idx) }
                    audioEngine.playTone(freq, durationSec = noteDurationSec, peakGain = 0.22)
                    delay(intervalMs)
                }
                if (loop && isActive) {
                    _uiState.update { it.copy(playingIndex = null) }
                    delay(650L)
                }
            } while (loop && isActive)

            if (isActive) {
                _uiState.update { it.copy(playingIndex = null, isLooping = false) }
            }
        }
    }

    // --- Metronome Actions ---

    fun setNumerator(newNumerator: Int) {
        val clamped = newNumerator.coerceIn(1, 16)
        _metronomeState.update { state ->
            val currentPattern = state.beatPattern
            val updatedPattern = when {
                currentPattern.size == clamped -> currentPattern
                currentPattern.size < clamped -> currentPattern + List(clamped - currentPattern.size) { i ->
                    if (currentPattern.size + i == 0) BeatStrength.ACCENT else BeatStrength.NORMAL
                }
                else -> currentPattern.take(clamped)
            }
            val safeBeat = if (state.currentBeat >= clamped) 0 else state.currentBeat
            state.copy(numerator = clamped, beatPattern = updatedPattern, currentBeat = safeBeat)
        }
    }

    fun stepDenominator(delta: Int) {
        val valid = listOf(1, 2, 4, 8, 16)
        _metronomeState.update { state ->
            val idx = valid.indexOf(state.denominator).let { if (it == -1) 2 else it }
            val nextIdx = (idx + delta).coerceIn(0, valid.lastIndex)
            state.copy(denominator = valid[nextIdx])
        }
    }

    fun setBpm(newBpm: Int) {
        _metronomeState.update { it.copy(bpm = newBpm.coerceIn(30, 250)) }
    }

    fun adjustBpm(delta: Int) {
        _metronomeState.update { it.copy(bpm = (it.bpm + delta).coerceIn(30, 250)) }
    }

    fun cycleBeatStrength(index: Int) {
        _metronomeState.update { state ->
            if (index !in state.beatPattern.indices) return@update state
            val nextStrength = when (state.beatPattern[index]) {
                BeatStrength.ACCENT -> BeatStrength.MEDIUM
                BeatStrength.MEDIUM -> BeatStrength.NORMAL
                BeatStrength.NORMAL -> BeatStrength.MUTE
                BeatStrength.MUTE -> BeatStrength.ACCENT
            }
            if (!state.isMuted) {
                audioEngine.playMetronomeClick(state.soundType, nextStrength, state.volume)
            }
            val updated = state.beatPattern.toMutableList().apply { this[index] = nextStrength }
            state.copy(beatPattern = updated)
        }
    }

    fun applyRhythmPreset(preset: RhythmPreset) {
        _metronomeState.update {
            it.copy(
                numerator = preset.numerator,
                denominator = preset.denominator,
                beatPattern = preset.pattern,
                currentBeat = 0
            )
        }
    }

    fun setSoundType(soundType: SoundType) {
        _metronomeState.update { it.copy(soundType = soundType) }
    }

    fun toggleMute() {
        _metronomeState.update { it.copy(isMuted = !it.isMuted) }
    }

    fun handleTapTempo() {
        val now = System.currentTimeMillis()
        if (tapTimes.isNotEmpty() && now - tapTimes.last() > 2000L) {
            tapTimes.clear()
        }
        tapTimes.add(now)
        if (tapTimes.size > 5) {
            tapTimes.removeAt(0)
        }
        if (tapTimes.size >= 2) {
            val intervals = (1 until tapTimes.size).map { tapTimes[it] - tapTimes[it - 1] }
            val avg = intervals.average()
            if (avg > 0) {
                val calculatedBpm = (60000.0 / avg).toInt().coerceIn(30, 250)
                setBpm(calculatedBpm)
            }
        }
    }

    fun toggleMetronome() {
        if (_metronomeState.value.isPlaying) {
            stopMetronome()
        } else {
            startMetronome()
        }
    }

    fun startMetronome() {
        metronomeJob?.cancel()
        _metronomeState.update { it.copy(isPlaying = true, currentBeat = 0) }
        metronomeJob = viewModelScope.launch(Dispatchers.Default) {
            var beatIndex = 0
            var nextBeatNano = System.nanoTime()
            while (isActive && _metronomeState.value.isPlaying) {
                val snap = _metronomeState.value
                val safeNum = snap.numerator.coerceAtLeast(1)
                val beatToPlay = beatIndex % safeNum
                val strength = snap.beatPattern.getOrElse(beatToPlay) { BeatStrength.NORMAL }

                _metronomeState.update { it.copy(currentBeat = beatToPlay) }
                if (!snap.isMuted) {
                    audioEngine.playMetronomeClick(snap.soundType, strength, snap.volume)
                }

                val intervalNanos = (60_000_000_000.0 / snap.bpm.coerceIn(30, 250)).toLong()
                nextBeatNano += intervalNanos
                val sleepMs = ((nextBeatNano - System.nanoTime()) / 1_000_000L).coerceAtLeast(1L)
                delay(sleepMs)
                beatIndex = (beatToPlay + 1) % safeNum
            }
        }
    }

    fun stopMetronome() {
        metronomeJob?.cancel()
        metronomeJob = null
        _metronomeState.update { it.copy(isPlaying = false, currentBeat = 0) }
    }

    override fun onCleared() {
        super.onCleared()
        scalePlaybackJob?.cancel()
        metronomeJob?.cancel()
        audioEngine.release()
    }
}
