package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.HistoryEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeHistoryRepository(initial: List<HistoryEntry> = emptyList()) : HistoryRepository {
    private val state = MutableStateFlow(initial)

    override val history: Flow<List<HistoryEntry>> = state

    val entries: List<HistoryEntry>
        get() = state.value

    override suspend fun addEntry(entry: HistoryEntry) {
        state.value = HistoryCodec.addEntry(state.value, entry)
    }

    override suspend fun setFavorite(entry: HistoryEntry, favorite: Boolean) {
        state.value = HistoryCodec.setFavorite(state.value, entry, favorite)
    }

    override suspend fun clear() {
        state.value = emptyList()
    }
}
