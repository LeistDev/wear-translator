package com.leistdev.weartranslator.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.MaterialTheme

/**
 * OpenCode-style rectangular switch: rounded track with a small square-ish thumb.
 * Purely visual; the surrounding row provides toggle semantics and the touch target.
 * Uses only the monochrome OpenCode palette: off is grey with a light thumb,
 * on is white with a dark thumb.
 */
@Composable
fun OpenCodeSwitch(checked: Boolean, modifier: Modifier = Modifier) {
    val thumbOffset by
        animateDpAsState(
            targetValue = if (checked) 23.dp else 3.dp,
            animationSpec = tween(durationMillis = 120),
            label = "OpenCodeSwitchThumbOffset",
        )
    val trackColor by
        animateColorAsState(
            targetValue =
                if (checked) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.outline
                },
            animationSpec = tween(durationMillis = 120),
            label = "OpenCodeSwitchTrackColor",
        )
    val thumbColor by
        animateColorAsState(
            targetValue =
                if (checked) {
                    MaterialTheme.colorScheme.onPrimary
                } else {
                    MaterialTheme.colorScheme.primary
                },
            animationSpec = tween(durationMillis = 120),
            label = "OpenCodeSwitchThumbColor",
        )

    Box(
        modifier =
            modifier
                .size(width = 42.dp, height = 24.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(trackColor),
        contentAlignment = Alignment.CenterStart,
    ) {
        Box(
            modifier =
                Modifier.offset(x = thumbOffset)
                    .size(16.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(thumbColor),
        )
    }
}
