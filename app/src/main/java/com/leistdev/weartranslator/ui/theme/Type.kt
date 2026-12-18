package com.leistdev.weartranslator.ui.theme

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.wear.compose.material3.Typography

private val BaseTypography = Typography(defaultFontFamily = FontFamily.SansSerif)

/**
 * OpenCode-inspired typography: monospace headings and labels, readable sans-serif body text.
 * Uses system fonts until bundled fonts with a compatible license are added.
 */
val TranslatorTypography: Typography =
    BaseTypography.copy(
        displayLarge =
            BaseTypography.displayLarge.copy(
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Normal,
            ),
        displayMedium =
            BaseTypography.displayMedium.copy(
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Normal,
            ),
        displaySmall =
            BaseTypography.displaySmall.copy(
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Normal,
            ),
        titleLarge =
            BaseTypography.titleLarge.copy(
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Normal,
            ),
        titleMedium =
            BaseTypography.titleMedium.copy(
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Normal,
            ),
        titleSmall =
            BaseTypography.titleSmall.copy(
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Normal,
            ),
        labelLarge =
            BaseTypography.labelLarge.copy(
                fontFamily = FontFamily.Monospace,
            ),
        labelMedium =
            BaseTypography.labelMedium.copy(
                fontFamily = FontFamily.Monospace,
            ),
        labelSmall =
            BaseTypography.labelSmall.copy(
                fontFamily = FontFamily.Monospace,
            ),
    )
