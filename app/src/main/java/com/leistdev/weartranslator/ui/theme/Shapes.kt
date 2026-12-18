package com.leistdev.weartranslator.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.Shapes

/**
 * OpenCode-inspired rounded shapes. Cards and buttons use `large` (12 dp); compact controls
 * use smaller radii. Round icon buttons keep their own circular shape.
 */
val TranslatorShapes: Shapes =
    Shapes(
        extraSmall = RoundedCornerShape(4.dp),
        small = RoundedCornerShape(6.dp),
        medium = RoundedCornerShape(8.dp),
        large = RoundedCornerShape(12.dp),
        extraLarge = RoundedCornerShape(16.dp),
    )
