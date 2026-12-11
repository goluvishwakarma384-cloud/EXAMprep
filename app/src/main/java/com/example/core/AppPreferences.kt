package com.example.core

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.LanguageMode
import com.example.data.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "examprep_prefs")

class AppPreferences(private val context: Context) {
    private val languageKey = stringPreferencesKey("language_mode")
    private val themeKey = stringPreferencesKey("theme_mode")

    val languageModeFlow: Flow<LanguageMode> = context.dataStore.data.map { prefs ->
        val raw = prefs[languageKey] ?: LanguageMode.BILINGUAL.name
        LanguageMode.entries.firstOrNull { it.name == raw } ?: LanguageMode.BILINGUAL
    }

    val themeModeFlow: Flow<ThemeMode> = context.dataStore.data.map { prefs ->
        val raw = prefs[themeKey] ?: ThemeMode.LIGHT.name
        ThemeMode.entries.firstOrNull { it.name == raw } ?: ThemeMode.LIGHT
    }

    suspend fun setLanguageMode(mode: LanguageMode) {
        context.dataStore.edit { prefs ->
            prefs[languageKey] = mode.name
        }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { prefs ->
            prefs[themeKey] = mode.name
        }
    }
}
