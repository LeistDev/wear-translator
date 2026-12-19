package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.HistoryEntry
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object HistoryCodec {
    const val MAX_ENTRIES = 30

    private val json =
        Json {
            ignoreUnknownKeys = true
            encodeDefaults = true
        }

    fun encode(entries: List<HistoryEntry>): String = json.encodeToString(entries)

    fun decode(raw: String?): List<HistoryEntry> {
        if (raw.isNullOrBlank()) return emptyList()
        return runCatching { json.decodeFromString<List<HistoryEntry>>(raw) }
            .getOrDefault(emptyList())
    }

    /** Adds a new entry at the top, removes an identical old entry and keeps only the newest ones. */
    fun addEntry(entries: List<HistoryEntry>, entry: HistoryEntry): List<HistoryEntry> {
        val withoutDuplicate =
            entries.filterNot {
                it.sourceLanguageCode == entry.sourceLanguageCode &&
                    it.targetLanguageCode == entry.targetLanguageCode &&
                    it.sourceText == entry.sourceText &&
                    it.translatedText == entry.translatedText
            }
        return (listOf(entry) + withoutDuplicate).take(MAX_ENTRIES)
    }
}
