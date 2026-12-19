package com.leistdev.weartranslator.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LanguageDetectorTest {
    @Test
    fun normalize_mapsRawMlKitTagsToCatalogCodes() {
        assertEquals("ru", normalizeDetectedLanguageCode("ru"))
        assertEquals("de", normalizeDetectedLanguageCode("DE"))
        assertEquals("zh", normalizeDetectedLanguageCode("zh-Hans"))
        assertEquals("tl", normalizeDetectedLanguageCode("fil"))
        assertEquals("he", normalizeDetectedLanguageCode("iw"))
        assertEquals("id", normalizeDetectedLanguageCode("in"))
        assertEquals("no", normalizeDetectedLanguageCode("nb"))
        assertEquals("zh", normalizeDetectedLanguageCode("cmn"))
    }

    @Test
    fun normalize_rejectsUndeterminedAndUnknownCodes() {
        assertNull(normalizeDetectedLanguageCode(null))
        assertNull(normalizeDetectedLanguageCode(""))
        assertNull(normalizeDetectedLanguageCode("und"))
        assertNull(normalizeDetectedLanguageCode("xx"))
    }
}
