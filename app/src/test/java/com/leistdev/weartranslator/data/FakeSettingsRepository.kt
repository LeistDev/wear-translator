package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.AppSettings
import com.leistdev.weartranslator.model.HapticStrength
import com.leistdev.weartranslator.model.SpeakButtonMode
import com.leistdev.weartranslator.model.UiLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeSettingsRepository(initial: AppSettings = AppSettings()) : SettingsRepository {
    private val state = MutableStateFlow(initial.sanitized())

    override val settings: Flow<AppSettings> = state

    var lastSavedLanguages: Pair<String, String>? = null
        private set
    var lastSavedVoiceButtonEnabled: Boolean? = null
        private set
    var lastSavedDialogueButtonEnabled: Boolean? = null
        private set
    var lastSavedHapticsEnabled: Boolean? = null
        private set
    var lastSavedHapticStrength: HapticStrength? = null
        private set
    var lastSavedAutoTranslateAfterVoice: Boolean? = null
        private set
    var lastSavedSpeakButtonMode: SpeakButtonMode? = null
        private set
    var lastSavedUiLanguage: UiLanguage? = null
        private set
    var lastSavedRecentLanguageCodes: List<String>? = null
        private set
    var lastSavedFavoriteLanguageCodes: List<String>? = null
        private set

    override suspend fun setLanguages(sourceLanguageCode: String, targetLanguageCode: String) {
        lastSavedLanguages = sourceLanguageCode to targetLanguageCode
        state.value =
            state.value
                .copy(
                    sourceLanguageCode = sourceLanguageCode,
                    targetLanguageCode = targetLanguageCode,
                ).sanitized()
    }

    override suspend fun setVoiceButtonEnabled(enabled: Boolean) {
        lastSavedVoiceButtonEnabled = enabled
        state.value = state.value.copy(voiceButtonEnabled = enabled)
    }

    override suspend fun setDialogueButtonEnabled(enabled: Boolean) {
        lastSavedDialogueButtonEnabled = enabled
        state.value = state.value.copy(dialogueButtonEnabled = enabled)
    }

    override suspend fun setHapticsEnabled(enabled: Boolean) {
        lastSavedHapticsEnabled = enabled
        state.value = state.value.copy(hapticsEnabled = enabled)
    }

    override suspend fun setHapticStrength(strength: HapticStrength) {
        lastSavedHapticStrength = strength
        state.value = state.value.copy(hapticStrength = strength)
    }

    override suspend fun setAutoTranslateAfterVoice(enabled: Boolean) {
        lastSavedAutoTranslateAfterVoice = enabled
        state.value = state.value.copy(autoTranslateAfterVoice = enabled)
    }

    override suspend fun setSpeakButtonMode(mode: SpeakButtonMode) {
        lastSavedSpeakButtonMode = mode
        state.value = state.value.copy(speakButtonMode = mode)
    }

    override suspend fun setUiLanguage(language: UiLanguage) {
        lastSavedUiLanguage = language
        state.value = state.value.copy(uiLanguage = language)
    }

    override suspend fun setRecentLanguageCodes(codes: List<String>) {
        lastSavedRecentLanguageCodes = codes
        state.value = state.value.copy(recentLanguageCodes = codes).sanitized()
    }

    override suspend fun setFavoriteLanguageCodes(codes: List<String>) {
        lastSavedFavoriteLanguageCodes = codes
        state.value = state.value.copy(favoriteLanguageCodes = codes).sanitized()
    }
}
