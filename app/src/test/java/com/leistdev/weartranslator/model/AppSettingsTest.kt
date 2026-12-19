package com.leistdev.weartranslator.model

import org.junit.Assert.assertEquals
import org.junit.Test

class AppSettingsTest {
    @Test
    fun defaults_areRuToEnWithVoiceEnabled() {
        val settings = AppSettings()

        assertEquals("ru", settings.sourceLanguageCode)
        assertEquals("en", settings.targetLanguageCode)
        assertEquals(true, settings.voiceButtonEnabled)
        assertEquals(false, settings.autoTranslateAfterVoice)
        assertEquals(emptyList<String>(), settings.recentLanguageCodes)
        assertEquals(emptyList<String>(), settings.favoriteLanguageCodes)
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
