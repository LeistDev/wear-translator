package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.LanguageCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LanguageCatalogTest {
    @Test
    fun catalog_containsAllMlKitLanguages() {
        assertEquals(59, LanguageCatalog.languages.size)
        assertEquals(59, LanguageCatalog.languages.map { it.code }.toSet().size)
    }

    @Test
    fun catalog_isSortedByEnglishName() {
        val sorted = LanguageCatalog.languages.sortedBy { it.englishName }
        assertEquals(sorted, LanguageCatalog.languages)
        assertTrue(
            LanguageCatalog.languages.zipWithNext().all {
                it.first.englishName <= it.second.englishName
            },
        )
    }

    @Test
    fun defaults_areRussianAndEnglish() {
        assertEquals("ru", LanguageCatalog.defaultSource.code)
        assertEquals("Русский", LanguageCatalog.defaultSource.nativeName)
        assertEquals("en", LanguageCatalog.defaultTarget.code)
        assertEquals("English", LanguageCatalog.defaultTarget.nativeName)
    }

    @Test
    fun byCode_returnsLanguageAndNullForUnknownCode() {
        assertEquals("Deutsch", LanguageCatalog.byCode("de")?.nativeName)
        assertNull(LanguageCatalog.byCode("xx"))
    }
}
