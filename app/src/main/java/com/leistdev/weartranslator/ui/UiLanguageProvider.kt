package com.leistdev.weartranslator.ui

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import com.leistdev.weartranslator.model.UiLanguage
import java.util.Locale

/**
 * Applies the in-app interface language without restarting the activity.
 *
 * [UiLanguage.SYSTEM] keeps the activity resources (the watch locale). Any other value builds a
 * configuration context with the chosen locale and provides localized resources to Compose, so
 * every `stringResource` call inside [content] picks up the selected language immediately.
 */
@Composable
fun ProvideUiLanguage(language: UiLanguage, content: @Composable () -> Unit) {
    val baseContext = LocalContext.current
    val baseConfiguration = LocalConfiguration.current
    val configuration =
        remember(baseConfiguration, language) {
            if (language == UiLanguage.SYSTEM) {
                baseConfiguration
            } else {
                Configuration(baseConfiguration).apply {
                    val locale = Locale.forLanguageTag(language.storageKey)
                    setLocale(locale)
                    setLayoutDirection(locale)
                }
            }
        }
    val localizedContext =
        remember(baseContext, configuration, language) {
            if (language == UiLanguage.SYSTEM) {
                baseContext
            } else {
                baseContext.createConfigurationContext(configuration)
            }
        }
    val localizedResources = localizedContext.resources
    // Keep LocalContext as the Activity context (Dialogs, UriHandler and voice launch rely on
    // it); Compose's stringResource/painterResource read strings through LocalResources.
    CompositionLocalProvider(
        LocalConfiguration provides configuration,
        LocalResources provides localizedResources,
    ) {
        content()
    }
}
