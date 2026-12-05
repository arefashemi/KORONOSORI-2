package com.example.theory

import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.model.FavoriteScale
import com.example.model.NotationSystem
import kotlin.math.pow

object MusicTheory {

    val QUARTER_TONE_SCALE = listOf(
        "دو", "دو سری", "دو دیز", "ر کرن",
        "ر", "ر سری", "ر دیز", "می کرن",
        "می", "فا کرن", "فا", "فا سری",
        "فا دیز", "سل کرن", "سل", "سل سری",
        "سل دیز", "لا کرن", "لا", "لا سری",
        "لا دیز", "سی کرن", "سی", "دو کرن"
    )

    val ROOT_OPTIONS = listOf("دو", "ر", "می", "فا", "سل", "لا", "سی")

    val ACCIDENTAL_OPTIONS = listOf("بکار", "دیز", "بمل", "سری", "کرن")

    val SCALE_OPTIONS = listOf(
        "شور",
        "سه گاه",
        "چهارگاه",
        "ماهور",
        "همایون",
        "نوا",
        "راست پنجگاه"
    )

    val ACCIDENTAL_OFFSETS = mapOf(
        "بکار" to 0,
        "دیز" to 2,
        "بمل" to -2,
        "سری" to 1,
        "کرن" to -1
    )

    val NOTE_BASE_INDICES = mapOf(
        "دو" to 0,
        "ر" to 4,
        "می" to 8,
        "فا" to 10,
        "سل" to 14,
        "لا" to 18,
        "سی" to 22
    )

    val SHUR_INTERVALS = listOf(0, 3, 6, 10, 14, 16, 20)
    val SEGAH_INTERVALS = listOf(0, 3, 7, 10, 14, 17, 21)
    val CHAHARGAH_INTERVALS = listOf(0, 3, 8, 10, 14, 17, 22)
    val HOMAYOUN_INTERVALS = listOf(0, 3, 8, 10, 14, 16, 20)
    val MAHUR_INTERVALS = listOf(0, 4, 8, 10, 14, 18, 22)
    val NAVA_INTERVALS = listOf(0, 4, 7, 10, 14, 17, 20)
    val RAST_PANJGAH_INTERVALS = listOf(0, 4, 8, 10, 14, 18, 22)

    val DASTGAH_INTERVALS_MAP = mapOf(
        "شور" to SHUR_INTERVALS,
        "سه گاه" to SEGAH_INTERVALS,
        "چهارگاه" to CHAHARGAH_INTERVALS,
        "همایون" to HOMAYOUN_INTERVALS,
        "ماهور" to MAHUR_INTERVALS,
        "نوا" to NAVA_INTERVALS,
        "راست پنجگاه" to RAST_PANJGAH_INTERVALS
    )

    val ALPHABET_NOTES = mapOf(
        "دو" to "C",
        "ر" to "D",
        "می" to "E",
        "فا" to "F",
        "سل" to "G",
        "لا" to "A",
        "سی" to "B"
    )

    fun getRootIndex(rootName: String, rootAccidental: String): Int {
        var rootIndex = NOTE_BASE_INDICES[rootName] ?: 0
        val offset = ACCIDENTAL_OFFSETS[rootAccidental]
        if (offset != null) {
            rootIndex += offset
        }
        return ((rootIndex % 24) + 24) % 24
    }

    fun getScaleNotes(rootName: String, rootAccidental: String, type: String): List<String> {
        val rootIndex = getRootIndex(rootName, rootAccidental)
        val intervals = DASTGAH_INTERVALS_MAP[type] ?: MAHUR_INTERVALS

        val notes = mutableListOf<String>()
        val rootBaseIndex = ROOT_OPTIONS.indexOf(rootName)
        val safeRootBaseIndex = if (rootBaseIndex >= 0) rootBaseIndex else 0

        for (i in intervals.indices) {
            val noteIndex = (rootIndex + intervals[i]) % 24
            val expectedBaseIndex = (safeRootBaseIndex + i) % 7
            val expectedBaseName = ROOT_OPTIONS[expectedBaseIndex]
            val baseNoteStandardIndex = NOTE_BASE_INDICES[expectedBaseName] ?: 0

            var diff = (noteIndex - baseNoteStandardIndex + 24) % 24
            if (diff > 12) diff -= 24

            val noteString = when (diff) {
                0 -> expectedBaseName
                1 -> "$expectedBaseName سری"
                2 -> "$expectedBaseName دیز"
                3 -> "$expectedBaseName دیز سری"
                4 -> "$expectedBaseName دوبل دیز"
                -1 -> "$expectedBaseName کرن"
                -2 -> "$expectedBaseName بمل"
                -3 -> "$expectedBaseName بمل کرن"
                -4 -> "$expectedBaseName دوبل بمل"
                else -> QUARTER_TONE_SCALE[noteIndex]
            }
            notes.add(noteString)
        }
        return notes
    }

    fun translateNote(noteStr: String, lang: AppLanguage, notation: NotationSystem): String {
        if (noteStr.isBlank()) return ""
        val strings = AppStrings.forLang(lang)
        val firstSpaceIndex = noteStr.indexOf(' ')
        val base = if (firstSpaceIndex == -1) noteStr else noteStr.substring(0, firstSpaceIndex)
        val acc = if (firstSpaceIndex == -1) "" else noteStr.substring(firstSpaceIndex + 1)

        val trBase = if (notation == NotationSystem.ALPHABET) {
            ALPHABET_NOTES[base] ?: base
        } else {
            strings.notes[base] ?: base
        }
        val trAcc = if (acc.isNotEmpty()) (strings.accidentals[acc] ?: acc) else ""
        return if (trAcc.isNotEmpty()) "$trBase $trAcc" else trBase
    }

    fun splitNoteParts(noteStr: String, lang: AppLanguage, notation: NotationSystem): Triple<String, String, Boolean> {
        val firstSpaceIndex = noteStr.indexOf(' ')
        val base = if (firstSpaceIndex == -1) noteStr else noteStr.substring(0, firstSpaceIndex)
        val acc = if (firstSpaceIndex == -1) "" else noteStr.substring(firstSpaceIndex + 1)
        val isMicrotonal = acc.contains("کرن") || acc.contains("سری")
        val strings = AppStrings.forLang(lang)
        val displayBase = if (notation == NotationSystem.ALPHABET) {
            ALPHABET_NOTES[base] ?: base
        } else {
            strings.notes[base] ?: base
        }
        val displayAcc = if (acc.isNotEmpty()) (strings.accidentals[acc] ?: acc) else ""
        return Triple(displayBase, displayAcc, isMicrotonal)
    }

    fun computeDisplayRoot(root: String, accidental: String, lang: AppLanguage, notation: NotationSystem): String {
        val strings = AppStrings.forLang(lang)
        val trRoot = if (notation == NotationSystem.ALPHABET) {
            ALPHABET_NOTES[root] ?: root
        } else {
            strings.notes[root] ?: root
        }
        val trAcc = if (accidental == "بکار") "" else (strings.accidentals[accidental] ?: accidental)
        return if (trAcc.isNotEmpty()) "$trRoot $trAcc" else trRoot
    }

    fun computeKeySignature(notes: List<String>, lang: AppLanguage, notation: NotationSystem): String {
        val keySigNotes = notes
            .filter {
                it.contains(' ') || it.contains("دیز") || it.contains("بمل") || it.contains("سری") || it.contains("کرن")
            }
            .map { translateNote(it, lang, notation) }

        return if (keySigNotes.isNotEmpty()) {
            val sep = if (lang == AppLanguage.FA) "، " else ", "
            keySigNotes.joinToString(sep)
        } else {
            if (lang == AppLanguage.FA) "بدون علامت" else "No accidentals"
        }
    }

    fun getFavoriteLabel(fav: FavoriteScale, lang: AppLanguage, notation: NotationSystem): String {
        val strings = AppStrings.forLang(lang)
        val displayRoot = computeDisplayRoot(fav.root, fav.accidental, lang, notation)
        val displayScale = strings.scales[fav.scaleType] ?: fav.scaleType
        return if (lang == AppLanguage.FA) "$displayScale $displayRoot" else "$displayRoot $displayScale"
    }

    fun computeNoteFrequencyHz(rootName: String, rootAccidental: String, intervalOffset: Int): Double {
        val rootIndex = getRootIndex(rootName, rootAccidental)
        val absoluteStep = rootIndex + intervalOffset
        return 261.63 * 2.0.pow(absoluteStep / 24.0)
    }
}
