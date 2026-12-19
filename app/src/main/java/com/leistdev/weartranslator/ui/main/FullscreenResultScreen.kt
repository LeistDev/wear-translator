package com.leistdev.weartranslator.ui.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.wear.compose.foundation.lazy.rememberTransformingLazyColumnState
import androidx.wear.compose.material3.FilledTonalIconButton
import androidx.wear.compose.material3.Icon
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.ScreenScaffold
import androidx.wear.compose.material3.Text
import com.leistdev.weartranslator.R
import com.leistdev.weartranslator.ui.theme.TranslationLargeTextStyle

@Composable
fun FullscreenResultScreen(
    translatedText: String,
    isSpeaking: Boolean,
    showSpeakButton: Boolean,
    onSpeakClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val columnState = rememberTransformingLazyColumnState()
    ScreenScaffold(scrollState = columnState, modifier = modifier) { contentPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(contentPadding)) {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier =
                        Modifier.weight(1f)
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = translatedText,
                        style = TranslationLargeTextStyle,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
                if (showSpeakButton) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        FilledTonalIconButton(onClick = onSpeakClick) {
                            Icon(
                                painter =
                                    painterResource(
                                        if (isSpeaking) R.drawable.ic_stop
                                        else R.drawable.ic_volume_up,
                                    ),
                                contentDescription =
                                    stringResource(
                                        if (isSpeaking) R.string.stop_speaking
                                        else R.string.speak_result,
                                    ),
                            )
                        }
                    }
                }
            }
        }
    }
}
