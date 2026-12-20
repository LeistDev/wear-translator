package com.leistdev.weartranslator

import com.leistdev.weartranslator.model.UiLanguage
import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Test

class ReadmeTest {
    private val rootDir: File =
        listOf(File("."), File("..")).firstOrNull { File(it, "README.md").isFile }
            ?: error("Cannot locate repository root with README.md")

    private val readmeByLanguage: Map<UiLanguage, String> =
        UiLanguage.entries
            .filterNot { it == UiLanguage.SYSTEM }
            .associateWith { language ->
                if (language == UiLanguage.ENGLISH) "README.md" else "README.${language.storageKey}.md"
            }

    @Test
    fun everyInterfaceLanguageHasReadmeWithFullLanguageSwitcher() {
        for ((language, fileName) in readmeByLanguage) {
            val file = File(rootDir, fileName)
            assertTrue("Missing $fileName", file.isFile)
            val text = file.readText(Charsets.UTF_8)
            val switcher =
                text.lineSequence().firstOrNull { line ->
                    line.contains("](README.md)") || line.contains("](README.ru.md)")
                } ?: failWith("$fileName has no language switcher")
            assertTrue(
                "$fileName switcher must mark the current language in bold",
                Regex("\\*\\*[^*]+\\*\\*").containsMatchIn(switcher),
            )
            for ((otherLanguage, otherFileName) in readmeByLanguage) {
                if (otherLanguage == language) continue
                assertTrue(
                    "$fileName switcher should link to $otherFileName",
                    switcher.contains("]($otherFileName)"),
                )
            }
            assertTrue("$fileName should start with a top-level heading", text.startsWith("# "))
        }
    }

    private fun failWith(message: String): Nothing = throw AssertionError(message)
}
