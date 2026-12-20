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
import com.leistdev.weartranslator.model.HapticStrength
import com.leistdev.weartranslator.model.SpeakButtonMode
import com.leistdev.weartranslator.model.UiLanguage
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
                        dialogueButtonEnabled =
                            preferences[Keys.DIALOGUE_BUTTON_ENABLED] ?: true,
                        hapticsEnabled = preferences[Keys.HAPTICS_ENABLED] ?: true,
                        hapticStrength =
                            HapticStrength.fromStorageKey(preferences[Keys.HAPTIC_STRENGTH]),
                        autoTranslateAfterVoice =
                            preferences[Keys.AUTO_TRANSLATE_AFTER_VOICE] ?: false,
                        speakButtonMode =
                            SpeakButtonMode.fromStorageKey(preferences[Keys.SPEAK_BUTTON_MODE]),
                        uiLanguage = UiLanguage.fromStorageKey(preferences[Keys.UI_LANGUAGE]),
                        recentLanguageCodes = decodeCodes(preferences[Keys.RECENT_LANGUAGES]),
                        favoriteLanguageCodes = decodeCodes(preferences[Keys.FAVORITE_LANGUAGES]),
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
        dataStore.edit { preferences -> preferences[Keys.VOICE_BUTTON_ENABLED] = enabled }
    }

    override suspend fun setDialogueButtonEnabled(enabled: Boolean) {
        dataStore.edit { preferences -> preferences[Keys.DIALOGUE_BUTTON_ENABLED] = enabled }
    }

    override suspend fun setHapticsEnabled(enabled: Boolean) {
        dataStore.edit { preferences -> preferences[Keys.HAPTICS_ENABLED] = enabled }
    }

    override suspend fun setHapticStrength(strength: HapticStrength) {
        dataStore.edit { preferences -> preferences[Keys.HAPTIC_STRENGTH] = strength.storageKey }
    }

    override suspend fun setAutoTranslateAfterVoice(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[Keys.AUTO_TRANSLATE_AFTER_VOICE] = enabled
        }
    }

    override suspend fun setSpeakButtonMode(mode: SpeakButtonMode) {
        dataStore.edit { preferences ->
            preferences[Keys.SPEAK_BUTTON_MODE] = mode.storageKey
        }
    }

    override suspend fun setUiLanguage(language: UiLanguage) {
        dataStore.edit { preferences -> preferences[Keys.UI_LANGUAGE] = language.storageKey }
    }

    override suspend fun setRecentLanguageCodes(codes: List<String>) {
        dataStore.edit { preferences ->
            preferences[Keys.RECENT_LANGUAGES] = codes.joinToString(",")
        }
    }

    override suspend fun setFavoriteLanguageCodes(codes: List<String>) {
        dataStore.edit { preferences ->
            preferences[Keys.FAVORITE_LANGUAGES] = codes.joinToString(",")
        }
    }

    private fun decodeCodes(raw: String?): List<String> =
        raw.orEmpty().split(",").map { it.trim() }.filter { it.isNotEmpty() }

    private object Keys {
        val SOURCE_LANGUAGE = stringPreferencesKey("source_language")
        val TARGET_LANGUAGE = stringPreferencesKey("target_language")
        val VOICE_BUTTON_ENABLED = booleanPreferencesKey("voice_button_enabled")
        val DIALOGUE_BUTTON_ENABLED = booleanPreferencesKey("dialogue_button_enabled")
        val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
        val HAPTIC_STRENGTH = stringPreferencesKey("haptic_strength")
        val AUTO_TRANSLATE_AFTER_VOICE = booleanPreferencesKey("auto_translate_after_voice")
        val SPEAK_BUTTON_MODE = stringPreferencesKey("speak_button_mode")
        val UI_LANGUAGE = stringPreferencesKey("ui_language")
        val RECENT_LANGUAGES = stringPreferencesKey("recent_languages")
        val FAVORITE_LANGUAGES = stringPreferencesKey("favorite_languages")
    }
}
