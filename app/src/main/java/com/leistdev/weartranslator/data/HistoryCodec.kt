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
        val duplicate = entries.firstOrNull { isSameTranslation(it, entry) }
        val favorite = entry.favorite || duplicate?.favorite == true
        val withoutDuplicate = entries.filterNot { isSameTranslation(it, entry) }
        return (listOf(entry.copy(favorite = favorite)) + withoutDuplicate).take(MAX_ENTRIES)
    }

    /** Returns entries with the favorite flag updated on the matching entry. */
    fun setFavorite(
        entries: List<HistoryEntry>,
        entry: HistoryEntry,
        favorite: Boolean,
    ): List<HistoryEntry> =
        entries.map {
            if (it.createdAtMillis == entry.createdAtMillis && isSameTranslation(it, entry)) {
                it.copy(favorite = favorite)
            } else {
                it
            }
        }

    private fun isSameTranslation(first: HistoryEntry, second: HistoryEntry): Boolean =
        first.sourceLanguageCode == second.sourceLanguageCode &&
            first.targetLanguageCode == second.targetLanguageCode &&
            first.sourceText == second.sourceText &&
            first.translatedText == second.translatedText
}
