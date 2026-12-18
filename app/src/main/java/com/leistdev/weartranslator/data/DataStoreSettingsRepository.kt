package com.leistdev.weartranslator.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.leistdev.weartranslator.model.AppSettings
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.translatorDataStore: DataStore<Preferences> by
    preferencesDataStore(name = "translator_settings")

class DataStoreSettingsRepository(context: Context) : SettingsRepository {
    private val dataStore = context.applicationContext.translatorDataStore

    override val settings: Flow<AppSettings> =
        dataStore.data
            .catch { error ->
                if (error is IOException) emit(emptyPreferences()) else throw error
            }.map { preferences ->
                AppSettings(
                        sourceLanguageCode =
                            preferences[Keys.SOURCE_LANGUAGE] ?: LanguageCatalog.DEFAULT_SOURCE_CODE,
                        targetLanguageCode =
                            preferences[Keys.TARGET_LANGUAGE] ?: LanguageCatalog.DEFAULT_TARGET_CODE,
                        voiceButtonEnabled = preferences[Keys.VOICE_BUTTON_ENABLED] ?: true,
                    )
                    .sanitized()
            }

    override suspend fun setLanguages(sourceLanguageCode: String, targetLanguageCode: String) {
        dataStore.edit { preferences ->
            preferences[Keys.SOURCE_LANGUAGE] = sourceLanguageCode
            preferences[Keys.TARGET_LANGUAGE] = targetLanguageCode
        }
    }

    override suspend fun setVoiceButtonEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[Keys.VOICE_BUTTON_ENABLED] = enabled
        }
    }

    private object Keys {
        val SOURCE_LANGUAGE = stringPreferencesKey("source_language")
        val TARGET_LANGUAGE = stringPreferencesKey("target_language")
        val VOICE_BUTTON_ENABLED = booleanPreferencesKey("voice_button_enabled")
    }
}
