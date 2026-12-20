package com.leistdev.weartranslator

import android.content.Context
import com.leistdev.weartranslator.data.AndroidHapticFeedback
import com.leistdev.weartranslator.data.AndroidTextSpeaker
import com.leistdev.weartranslator.data.DataStoreHistoryRepository
import com.leistdev.weartranslator.data.DataStoreSettingsRepository
import com.leistdev.weartranslator.data.HapticFeedback
import com.leistdev.weartranslator.data.HistoryRepository
import com.leistdev.weartranslator.data.LanguageDetector
import com.leistdev.weartranslator.data.MlKitLanguageDetector
import com.leistdev.weartranslator.data.MlKitTranslationEngine
import com.leistdev.weartranslator.data.NetworkMonitor
import com.leistdev.weartranslator.data.SettingsRepository
import com.leistdev.weartranslator.data.TextSpeaker
import com.leistdev.weartranslator.data.TranslationEngine
import com.leistdev.weartranslator.data.TranslationModels

class AppContainer(context: Context) {
    private val appContext = context.applicationContext
    private val networkMonitor = NetworkMonitor(appContext)

    val settingsRepository: SettingsRepository = DataStoreSettingsRepository(appContext)

    val historyRepository: HistoryRepository = DataStoreHistoryRepository(appContext)

    private val mlKitTranslationEngine =
        MlKitTranslationEngine(isNetworkAvailable = networkMonitor::isNetworkAvailable)

    val translationEngine: TranslationEngine = mlKitTranslationEngine

    val translationModels: TranslationModels = mlKitTranslationEngine

    val textSpeaker: TextSpeaker = AndroidTextSpeaker(appContext)

    val languageDetector: LanguageDetector = MlKitLanguageDetector()

    val hapticFeedback: HapticFeedback = AndroidHapticFeedback(appContext)
}
