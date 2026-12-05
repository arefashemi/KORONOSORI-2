package com.example.data

import android.content.Context
import com.example.model.AppLanguage
import com.example.model.FavoriteScale
import com.example.model.NotationSystem
import com.example.theory.MusicTheory
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class KoronosoriPreferencesRepository(context: Context) {

    private val prefs = context.getSharedPreferences("koronosori_prefs", Context.MODE_PRIVATE)
    private val json = Json { ignoreUnknownKeys = true }

    fun loadFavorites(): List<FavoriteScale> {
        val raw = prefs.getString(KEY_FAVORITES, null) ?: return emptyList()
        return try {
            val validScales = MusicTheory.SCALE_OPTIONS.toSet()
            json.decodeFromString<List<FavoriteScale>>(raw)
                .filter { it.scaleType in validScales }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveFavorites(favorites: List<FavoriteScale>) {
        val raw = json.encodeToString(favorites)
        prefs.edit().putString(KEY_FAVORITES, raw).apply()
    }

    fun loadLanguage(): AppLanguage {
        return when (prefs.getString(KEY_LANG, "FA")) {
            "EN" -> AppLanguage.EN
            else -> AppLanguage.FA
        }
    }

    fun saveLanguage(lang: AppLanguage) {
        prefs.edit().putString(KEY_LANG, lang.name).apply()
    }

    fun loadDarkMode(): Boolean = prefs.getBoolean(KEY_DARK_MODE, false)

    fun saveDarkMode(dark: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, dark).apply()
    }

    fun loadNotation(): NotationSystem {
        return when (prefs.getString(KEY_NOTATION, "SOLFEGE")) {
            "ALPHABET" -> NotationSystem.ALPHABET
            else -> NotationSystem.SOLFEGE
        }
    }

    fun saveNotation(notation: NotationSystem) {
        prefs.edit().putString(KEY_NOTATION, notation.name).apply()
    }

    companion object {
        private const val KEY_FAVORITES = "koronosori_favorites"
        private const val KEY_LANG = "koronosori_lang"
        private const val KEY_DARK_MODE = "koronosori_dark_mode"
        private const val KEY_NOTATION = "koronosori_notation"
    }
}
