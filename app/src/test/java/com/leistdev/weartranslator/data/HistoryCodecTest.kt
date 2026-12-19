package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.HistoryEntry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HistoryCodecTest {
    private fun entry(
        id: Long,
        source: String = "Привет",
        translated: String = "Hello",
        from: String = "ru",
        to: String = "en",
    ) = HistoryEntry(
        createdAtMillis = id,
        sourceLanguageCode = from,
        targetLanguageCode = to,
        sourceText = source,
        translatedText = translated,
    )

    @Test
    fun encodeDecode_roundTripsSpecialCharacters() {
        val entries =
            listOf(
                entry(1, source = "Привет,\nмир! \"Ёлка\" 😀", translated = "Hello,\nworld!"),
                entry(2, source = "A & B", translated = "А и Б", from = "en", to = "ru"),
            )

        assertEquals(entries, HistoryCodec.decode(HistoryCodec.encode(entries)))
    }

    @Test
    fun decode_returnsEmptyListForMissingOrBrokenData() {
        assertEquals(emptyList<HistoryEntry>(), HistoryCodec.decode(null))
        assertEquals(emptyList<HistoryEntry>(), HistoryCodec.decode("  "))
        assertEquals(emptyList<HistoryEntry>(), HistoryCodec.decode("not json"))
    }

    @Test
    fun addEntry_prependsAndRemovesExactDuplicate() {
        val first = entry(1)
        val second = entry(2, source = "Пока", translated = "Bye")

        val withSecond = HistoryCodec.addEntry(listOf(first), second)
        assertEquals(listOf(second, first), withSecond)

        val duplicateUpdated = entry(3)
        val deduped = HistoryCodec.addEntry(withSecond, duplicateUpdated)
        assertEquals(listOf(duplicateUpdated, second), deduped)
    }

    @Test
    fun favorites_roundTripAndMissingFieldDefaultsToFalse() {
        val favorite = entry(1).copy(favorite = true)

        assertEquals(listOf(favorite), HistoryCodec.decode(HistoryCodec.encode(listOf(favorite))))

        val legacyJson =
            "[{\"createdAtMillis\":5,\"sourceLanguageCode\":\"ru\",\"targetLanguageCode\":\"en\"," +
                "\"sourceText\":\"Да\",\"translatedText\":\"Yes\"}]"
        val legacy = HistoryCodec.decode(legacyJson)
        assertEquals(1, legacy.size)
        assertFalse(legacy.single().favorite)
    }

    @Test
    fun addEntry_keepsFavoriteFlagOfRepeatedTranslation() {
        val favorite = entry(1).copy(favorite = true)

        val result = HistoryCodec.addEntry(listOf(favorite), entry(2))

        assertEquals(1, result.size)
        assertEquals(2L, result.single().createdAtMillis)
        assertTrue(result.single().favorite)
    }

    @Test
    fun setFavorite_updatesOnlyMatchingEntry() {
        val first = entry(1)
        val second = entry(2, source = "Пока", translated = "Bye")

        val updated = HistoryCodec.setFavorite(listOf(first, second), first, true)

        assertTrue(updated[0].favorite)
        assertFalse(updated[1].favorite)
    }

    @Test
    fun addEntry_keepsOnlyNewestEntries() {
        var entries = emptyList<HistoryEntry>()
        for (i in 1..(HistoryCodec.MAX_ENTRIES + 5)) {
            entries = HistoryCodec.addEntry(entries, entry(i.toLong(), source = "text $i"))
        }

        assertEquals(HistoryCodec.MAX_ENTRIES, entries.size)
        assertEquals((HistoryCodec.MAX_ENTRIES + 5).toLong(), entries.first().createdAtMillis)
        assertEquals(6L, entries.last().createdAtMillis)
    }
}
