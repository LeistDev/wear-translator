package com.leistdev.weartranslator.data

import com.leistdev.weartranslator.model.AppSettings
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val settings: Flow<AppSettings>

    suspend fun setLanguages(sourceLanguageCode: String, targetLanguageCode: String)

    suspend fun setVoiceButtonEnabled(enabled: Boolean)
}
