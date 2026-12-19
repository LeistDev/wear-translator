package com.leistdev.weartranslator.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.leistdev.weartranslator.model.HistoryEntry
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.historyDataStore: DataStore<Preferences> by
    preferencesDataStore(name = "translator_history")

class DataStoreHistoryRepository(context: Context) : HistoryRepository {
    private val dataStore = context.applicationContext.historyDataStore

    override val history: Flow<List<HistoryEntry>> =
        dataStore.data
            .catch { error ->
                if (error is IOException) emit(emptyPreferences()) else throw error
            }.map { preferences -> HistoryCodec.decode(preferences[Keys.HISTORY_JSON]) }

    override suspend fun addEntry(entry: HistoryEntry) {
        dataStore.edit { preferences ->
            val current = HistoryCodec.decode(preferences[Keys.HISTORY_JSON])
            preferences[Keys.HISTORY_JSON] = HistoryCodec.encode(HistoryCodec.addEntry(current, entry))
        }
    }

    override suspend fun setFavorite(entry: HistoryEntry, favorite: Boolean) {
        dataStore.edit { preferences ->
            val current = HistoryCodec.decode(preferences[Keys.HISTORY_JSON])
            preferences[Keys.HISTORY_JSON] =
                HistoryCodec.encode(HistoryCodec.setFavorite(current, entry, favorite))
        }
    }

    override suspend fun clear() {
        dataStore.edit { preferences -> preferences.remove(Keys.HISTORY_JSON) }
    }

    private object Keys {
        val HISTORY_JSON = stringPreferencesKey("history_json")
    }
}
