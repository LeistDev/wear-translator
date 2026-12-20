package com.leistdev.weartranslator.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AppSettingsTest {
    @Test
    fun defaults_areRuToEnWithVoiceEnabled() {
        val settings = AppSettings()

        assertEquals("ru", settings.sourceLanguageCode)
        assertEquals("en", settings.targetLanguageCode)
        assertEquals(true, settings.voiceButtonEnabled)
        assertEquals(true, settings.dialogueButtonEnabled)
        assertEquals(true, settings.hapticsEnabled)
        assertEquals(HapticStrength.MEDIUM, settings.hapticStrength)
        assertEquals(false, settings.autoTranslateAfterVoice)
        assertEquals(SpeakButtonMode.BOTH, settings.speakButtonMode)
        assertEquals(UiLanguage.SYSTEM, settings.uiLanguage)
        assertEquals(emptyList<String>(), settings.recentLanguageCodes)
        assertEquals(emptyList<String>(), settings.favoriteLanguageCodes)
    }

    @Test
    fun speakButtonMode_mapsStorageKeysAndFallsBackToDefault() {
        assertEquals(SpeakButtonMode.BOTH, SpeakButtonMode.fromStorageKey("both"))
        assertEquals(SpeakButtonMode.INPUT_ONLY, SpeakButtonMode.fromStorageKey("input"))
        assertEquals(SpeakButtonMode.OUTPUT_ONLY, SpeakButtonMode.fromStorageKey("output"))
        assertEquals(SpeakButtonMode.OFF, SpeakButtonMode.fromStorageKey("off"))
        assertEquals(SpeakButtonMode.BOTH, SpeakButtonMode.fromStorageKey(null))
        assertEquals(SpeakButtonMode.BOTH, SpeakButtonMode.fromStorageKey("unknown"))
    }

    @Test
    fun hapticStrength_mapsStorageKeysAndFallsBackToMedium() {
        for (strength in HapticStrength.entries) {
            assertEquals(strength, HapticStrength.fromStorageKey(strength.storageKey))
        }
        assertEquals(HapticStrength.MEDIUM, HapticStrength.fromStorageKey(null))
        assertEquals(HapticStrength.MEDIUM, HapticStrength.fromStorageKey("unknown"))
        assertTrue(HapticStrength.LIGHT.amplitude < HapticStrength.MEDIUM.amplitude)
        assertTrue(HapticStrength.MEDIUM.amplitude < HapticStrength.STRONG.amplitude)
    }

    @Test
    fun uiLanguage_mapsStorageKeysAndFallsBackToSystem() {
        for (language in UiLanguage.entries) {
            assertEquals(language, UiLanguage.fromStorageKey(language.storageKey))
        }
        assertEquals(UiLanguage.SYSTEM, UiLanguage.fromStorageKey(null))
        assertEquals(UiLanguage.SYSTEM, UiLanguage.fromStorageKey("unknown"))
        assertTrue(UiLanguage.entries.filterNot { it == UiLanguage.SYSTEM }.all { it.nativeName.isNotBlank() })
    }

    @Test
    fun speakButtonMode_flagsShowCorrectButtons() {
        assertTrue(SpeakButtonMode.BOTH.showsInput && SpeakButtonMode.BOTH.showsOutput)
        assertTrue(SpeakButtonMode.INPUT_ONLY.showsInput && !SpeakButtonMode.INPUT_ONLY.showsOutput)
        assertTrue(!SpeakButtonMode.OUTPUT_ONLY.showsInput && SpeakButtonMode.OUTPUT_ONLY.showsOutput)
        assertTrue(!SpeakButtonMode.OFF.showsInput && !SpeakButtonMode.OFF.showsOutput)
    }

    @Test
    fun sanitized_keepsValidPair() {
        val settings = AppSettings("de", "fr", voiceButtonEnabled = false)

        assertEquals(settings, settings.sanitized())
    }

    @Test
    fun sanitized_replacesUnknownCodesWithDefaults() {
        val settings = AppSettings("xx", "yy")

        val clean = settings.sanitized()

        assertEquals("ru", clean.sourceLanguageCode)
        assertEquals("en", clean.targetLanguageCode)
    }

    @Test
    fun sanitized_fixesEqualLanguages() {
        val settings = AppSettings("de", "de")

        val clean = settings.sanitized()

        assertEquals("de", clean.sourceLanguageCode)
        assertEquals("en", clean.targetLanguageCode)
    }

    @Test
    fun sanitized_acceptsAutoDetectAsSource() {
        val settings = AppSettings(sourceLanguageCode = "auto", targetLanguageCode = "en")

        assertEquals(settings, settings.sanitized())
    }

    @Test
    fun sanitized_dropsAutoDetectFromRecentAndFavoritesAndTarget() {
        val settings =
            AppSettings(
                sourceLanguageCode = "auto",
                targetLanguageCode = "auto",
                recentLanguageCodes = listOf("auto", "de"),
                favoriteLanguageCodes = listOf("auto", "fr"),
            )

        val clean = settings.sanitized()

        assertEquals("auto", clean.sourceLanguageCode)
        assertEquals("en", clean.targetLanguageCode)
        assertEquals(listOf("de"), clean.recentLanguageCodes)
        assertEquals(listOf("fr"), clean.favoriteLanguageCodes)
    }

    @Test
    fun sanitized_cleansRecentAndFavoriteLists() {
        val settings =
            AppSettings(
                recentLanguageCodes = listOf("de", "xx", "de", "fr", "it", "es", "pt"),
                favoriteLanguageCodes = listOf("xx", "fr", "fr", "en"),
            )

        val clean = settings.sanitized()

        assertEquals(listOf("de", "fr", "it", "es", "pt"), clean.recentLanguageCodes)
        assertEquals(listOf("fr", "en"), clean.favoriteLanguageCodes)
    }
}
