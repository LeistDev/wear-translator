package com.leistdev.weartranslator

import android.content.Context
import com.leistdev.weartranslator.data.AndroidTextSpeaker
import com.leistdev.weartranslator.data.DataStoreHistoryRepository
import com.leistdev.weartranslator.data.DataStoreSettingsRepository
import com.leistdev.weartranslator.data.HistoryRepository
import com.leistdev.weartranslator.data.MlKitTranslationEngine
import com.leistdev.weartranslator.data.NetworkMonitor
import com.leistdev.weartranslator.data.SettingsRepository
import com.leistdev.weartranslator.data.TextSpeaker
import com.leistdev.weartranslator.data.TranslationEngine

class AppContainer(context: Context) {
    private val appContext = context.applicationContext
    private val networkMonitor = NetworkMonitor(appContext)

    val settingsRepository: SettingsRepository = DataStoreSettingsRepository(appContext)

    val historyRepository: HistoryRepository = DataStoreHistoryRepository(appContext)

    val translationEngine: TranslationEngine =
        MlKitTranslationEngine(isNetworkAvailable = networkMonitor::isNetworkAvailable)

    val textSpeaker: TextSpeaker = AndroidTextSpeaker(appContext)
}
