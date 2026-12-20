package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.AppSettings
import com.leistdev.weartranslator.model.HapticStrength
import com.leistdev.weartranslator.model.SpeakButtonMode
import com.leistdev.weartranslator.model.UiLanguage
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val settings: Flow<AppSettings>

    suspend fun setLanguages(sourceLanguageCode: String, targetLanguageCode: String)

    suspend fun setVoiceButtonEnabled(enabled: Boolean)

    suspend fun setDialogueButtonEnabled(enabled: Boolean)

    suspend fun setHapticsEnabled(enabled: Boolean)

    suspend fun setHapticStrength(strength: HapticStrength)

    suspend fun setAutoTranslateAfterVoice(enabled: Boolean)

    suspend fun setSpeakButtonMode(mode: SpeakButtonMode)

    suspend fun setUiLanguage(language: UiLanguage)

    suspend fun setRecentLanguageCodes(codes: List<String>)

    suspend fun setFavoriteLanguageCodes(codes: List<String>)
}
