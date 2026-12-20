package com.leistdev.weartranslator.model

import com.leistdev.weartranslator.data.LanguageCatalog

data class AppSettings(
    val sourceLanguageCode: String = LanguageCatalog.DEFAULT_SOURCE_CODE,
    val targetLanguageCode: String = LanguageCatalog.DEFAULT_TARGET_CODE,
    val voiceButtonEnabled: Boolean = true,
    val dialogueButtonEnabled: Boolean = true,
    val hapticsEnabled: Boolean = true,
    val hapticStrength: HapticStrength = HapticStrength.DEFAULT,
    val autoTranslateAfterVoice: Boolean = false,
    val speakButtonMode: SpeakButtonMode = SpeakButtonMode.DEFAULT,
    val uiLanguage: UiLanguage = UiLanguage.DEFAULT,
    val recentLanguageCodes: List<String> = emptyList(),
    val favoriteLanguageCodes: List<String> = emptyList(),
) {
    /** Replaces unknown codes, removes equal source/target languages and cleans language lists. */
    fun sanitized(): AppSettings {
        val source =
            if (sourceLanguageCode == LanguageCatalog.AUTO_DETECT_CODE) {
                LanguageCatalog.AUTO_DETECT_CODE
            } else {
                LanguageCatalog.byCode(sourceLanguageCode)?.code
                    ?: LanguageCatalog.DEFAULT_SOURCE_CODE
            }
        var target = LanguageCatalog.byCode(targetLanguageCode)?.code
        if (target == null) {
            target =
                if (source == LanguageCatalog.DEFAULT_TARGET_CODE) {
                    LanguageCatalog.DEFAULT_SOURCE_CODE
                } else {
                    LanguageCatalog.DEFAULT_TARGET_CODE
                }
        } else if (target == source) {
            target =
                if (source == LanguageCatalog.DEFAULT_TARGET_CODE) {
                    LanguageCatalog.DEFAULT_SOURCE_CODE
                } else {
                    LanguageCatalog.DEFAULT_TARGET_CODE
                }
        }
        val cleanRecent =
            recentLanguageCodes
                .mapNotNull { LanguageCatalog.byCode(it)?.code }
                .distinct()
                .take(MAX_RECENT_LANGUAGES)
        val cleanFavorites =
            favoriteLanguageCodes.mapNotNull { LanguageCatalog.byCode(it)?.code }.distinct()
        return copy(
            sourceLanguageCode = source,
            targetLanguageCode = target,
            recentLanguageCodes = cleanRecent,
            favoriteLanguageCodes = cleanFavorites,
        )
    }

    companion object {
        const val MAX_RECENT_LANGUAGES = 5
    }
}
