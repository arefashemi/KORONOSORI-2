package com.example.model

import kotlinx.serialization.Serializable

enum class AppLanguage { FA, EN }

enum class NotationSystem { SOLFEGE, ALPHABET }

enum class AppView { HOME, FAVORITES, METRONOME, INFO_HUB, SUPPORT, TIPS }

enum class InfoSubTab { ABOUT, VAZIRI, CHANGELOG }

enum class BeatStrength { ACCENT, MEDIUM, NORMAL, MUTE }

enum class SoundType { WOODBLOCK, BEEP, TICK }

@Serializable
data class FavoriteScale(
    val id: String,
    val root: String,
    val accidental: String,
    val scaleType: String,
    val note: String? = null
)

data class RhythmPreset(
    val id: String,
    val nameFa: String,
    val nameEn: String,
    val numerator: Int,
    val denominator: Int,
    val pattern: List<BeatStrength>
)

data class TipCategory(
    val id: String,
    val labelFa: String,
    val labelEn: String,
    val icon: String
)

data class TipItem(
    val id: Int,
    val category: String,
    val titleFa: String,
    val titleEn: String,
    val descFa: String,
    val descEn: String,
    val tagFa: String,
    val tagEn: String,
    val icon: String
)

data class ChangelogEntry(
    val version: String,
    val dateFa: String,
    val dateEn: String,
    val notesFa: List<String>,
    val notesEn: List<String>
)

data class SupportTier(
    val id: Int,
    val type: String,
    val amountFa: String,
    val amountEn: String,
    val titleFa: String,
    val titleEn: String,
    val descFa: String,
    val descEn: String
)
