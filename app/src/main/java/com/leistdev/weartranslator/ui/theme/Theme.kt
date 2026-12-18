package com.leistdev.weartranslator.ui.theme

import androidx.compose.runtime.Composable
import androidx.wear.compose.material3.ColorScheme
import androidx.wear.compose.material3.MaterialTheme

private val WearTranslatorColorScheme =
    ColorScheme(
        primary = Ink,
        primaryDim = InkEmphasis,
        primaryContainer = SurfaceSelected,
        onPrimary = PageBackground,
        onPrimaryContainer = Ink,
        secondary = AccentBlue,
        secondaryDim = AccentBlueDim,
        secondaryContainer = SurfaceSelected,
        onSecondary = PageBackground,
        onSecondaryContainer = Ink,
        tertiary = InkMuted,
        tertiaryDim = InkSubtle,
        tertiaryContainer = SurfaceSubtle,
        onTertiary = PageBackground,
        onTertiaryContainer = InkEmphasis,
        surfaceContainerLow = SurfaceCard,
        surfaceContainer = SurfaceCard,
        surfaceContainerHigh = SurfaceSubtle,
        onSurface = Ink,
        onSurfaceVariant = InkMuted,
        outline = OutlineStrong,
        outlineVariant = OutlineSoft,
        background = PageBackground,
        onBackground = Ink,
        error = ErrorRed,
        errorDim = ErrorRedDim,
        errorContainer = ErrorContainerDark,
        onError = PageBackground,
        onErrorContainer = OnErrorContainerLight,
    )

@Composable
fun TranslatorTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WearTranslatorColorScheme,
        typography = TranslatorTypography,
        shapes = TranslatorShapes,
        content = content,
    )
}
