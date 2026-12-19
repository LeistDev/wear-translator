package com.leistdev.weartranslator.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable data object MainRoute : NavKey

@Serializable data class LanguagePickerRoute(val forSource: Boolean) : NavKey

@Serializable data object SettingsRoute : NavKey

@Serializable data object DialogueRoute : NavKey

@Serializable data object ModelsRoute : NavKey

@Serializable data object HistoryRoute : NavKey

@Serializable data object FavoritesRoute : NavKey

@Serializable data object FullscreenResultRoute : NavKey

@Serializable data object AboutRoute : NavKey

@Serializable data object LicenseRoute : NavKey
