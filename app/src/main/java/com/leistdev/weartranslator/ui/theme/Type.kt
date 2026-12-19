package com.leistdev.weartranslator.ui.theme

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.wear.compose.material3.Typography
import com.leistdev.weartranslator.R

/**
 * Official OpenCode font (OpenMono 1.001, built on Iosevka, SIL OFL 1.1).
 * Supports Latin, Cyrillic, Greek and more; see licenses/OpenMono-OFL.txt.
 */
val OpenMono: FontFamily =
    FontFamily(
        Font(R.font.openmono_regular, FontWeight.Normal),
        Font(R.font.openmono_bold, FontWeight.Bold),
    )

private val BaseTypography = Typography(defaultFontFamily = FontFamily.SansSerif)

/** Large readable sans-serif style for translations shown full screen. */
val TranslationLargeTextStyle = BaseTypography.displaySmall.copy(fontFamily = FontFamily.SansSerif)

/**
 * OpenCode-inspired typography: OpenMono headings and labels (regular weight, no ligatures),
 * readable system sans-serif for body text and translations.
 */
val TranslatorTypography: Typography =
    BaseTypography.copy(
        displayLarge =
            BaseTypography.displayLarge.copy(
                fontFamily = OpenMono,
                fontWeight = FontWeight.Normal,
                fontFeatureSettings = NO_LIGATURES,
            ),
        displayMedium =
            BaseTypography.displayMedium.copy(
                fontFamily = OpenMono,
                fontWeight = FontWeight.Normal,
                fontFeatureSettings = NO_LIGATURES,
            ),
        displaySmall =
            BaseTypography.displaySmall.copy(
                fontFamily = OpenMono,
                fontWeight = FontWeight.Normal,
                fontFeatureSettings = NO_LIGATURES,
            ),
        titleLarge =
            BaseTypography.titleLarge.copy(
                fontFamily = OpenMono,
                fontWeight = FontWeight.Normal,
                fontFeatureSettings = NO_LIGATURES,
            ),
        titleMedium =
            BaseTypography.titleMedium.copy(
                fontFamily = OpenMono,
                fontWeight = FontWeight.Normal,
                fontFeatureSettings = NO_LIGATURES,
            ),
        titleSmall =
            BaseTypography.titleSmall.copy(
                fontFamily = OpenMono,
                fontWeight = FontWeight.Normal,
                fontFeatureSettings = NO_LIGATURES,
            ),
        labelLarge =
            BaseTypography.labelLarge.copy(
                fontFamily = OpenMono,
                fontWeight = FontWeight.Normal,
                fontFeatureSettings = NO_LIGATURES,
            ),
        labelMedium =
            BaseTypography.labelMedium.copy(
                fontFamily = OpenMono,
                fontWeight = FontWeight.Normal,
                fontFeatureSettings = NO_LIGATURES,
            ),
        labelSmall =
            BaseTypography.labelSmall.copy(
                fontFamily = OpenMono,
                fontWeight = FontWeight.Normal,
                fontFeatureSettings = NO_LIGATURES,
            ),
    )

private const val NO_LIGATURES = "calt 0"
