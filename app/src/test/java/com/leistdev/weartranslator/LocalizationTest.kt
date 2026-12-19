package com.leistdev.weartranslator

import com.leistdev.weartranslator.model.UiLanguage
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element

class LocalizationTest {
    private val resDir: File =
        listOf(File("src/main/res"), File("app/src/main/res")).firstOrNull { it.isDirectory }
            ?: error("Cannot locate res directory")

    private val expectedLocales =
        setOf("ru", "es", "de", "fr", "it", "pt", "zh", "ja", "ko", "tr", "uk", "pl", "id")

    private val placeholderRegex = Regex("%(\\d+)\\\$s")

    private fun stringsFor(valuesDirName: String): Map<String, String> {
        val file = File(resDir, "$valuesDirName/strings.xml")
        assertTrue("Missing ${file.path}", file.isFile)
        val document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file)
        val nodes = document.getElementsByTagName("string")
        val result = linkedMapOf<String, String>()
        for (index in 0 until nodes.length) {
            val element = nodes.item(index) as Element
            result[element.getAttribute("name")] = element.textContent
        }
        return result
    }

    @Test
    fun everySupportedLocaleHasAllStringsAndPlaceholders() {
        val base = stringsFor("values")
        val localeDirs =
            resDir.listFiles { file -> file.isDirectory && file.name.startsWith("values-") }
                ?.map { it.name } ?: emptyList()
        val actualLocales = localeDirs.map { it.removePrefix("values-") }.toSet()
        assertTrue(
            "Expected locales $expectedLocales, found $actualLocales",
            actualLocales.containsAll(expectedLocales),
        )
        assertEquals(
            "UiLanguage entries must match locale resource directories (English uses the base values/)",
            expectedLocales,
            UiLanguage.entries
                .filterNot { it == UiLanguage.SYSTEM || it == UiLanguage.ENGLISH }
                .map { it.storageKey }
                .toSet(),
        )
        for (locale in actualLocales) {
            val localized = stringsFor("values-$locale")
            assertEquals("String names differ for $locale", base.keys, localized.keys)
            for ((name, baseValue) in base) {
                val expectedPlaceholders =
                    placeholderRegex.findAll(baseValue).map { it.value }.sorted().toList()
                val actualPlaceholders =
                    placeholderRegex
                        .findAll(localized.getValue(name))
                        .map { it.value }
                        .sorted()
                        .toList()
                assertEquals(
                    "Placeholders differ for $locale/$name",
                    expectedPlaceholders,
                    actualPlaceholders,
                )
            }
        }
    }
}
