package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.HistoryEntry
import kotlinx.coroutines.flow.Flow

interface HistoryRepository {
    val history: Flow<List<HistoryEntry>>

    suspend fun addEntry(entry: HistoryEntry)

    suspend fun setFavorite(entry: HistoryEntry, favorite: Boolean)

    suspend fun clear()
}
