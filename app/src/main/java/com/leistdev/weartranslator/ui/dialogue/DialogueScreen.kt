package com.leistdev.weartranslator.ui.dialogue

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.TransformingLazyColumn
import androidx.wear.compose.foundation.lazy.rememberTransformingLazyColumnState
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.ButtonDefaults
import androidx.wear.compose.material3.Card
import androidx.wear.compose.material3.CardDefaults
import androidx.wear.compose.material3.CircularProgressIndicator
import androidx.wear.compose.material3.FilledTonalButton
import androidx.wear.compose.material3.Icon
import androidx.wear.compose.material3.IconButton
import androidx.wear.compose.material3.ListHeader
import androidx.wear.compose.material3.ListHeaderDefaults
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.ScreenScaffold
import androidx.wear.compose.material3.Text
import com.leistdev.weartranslator.R
import com.leistdev.weartranslator.model.AppError
import com.leistdev.weartranslator.model.Language
import com.leistdev.weartranslator.ui.components.displayName
import com.leistdev.weartranslator.ui.components.messageRes
import com.leistdev.weartranslator.ui.main.DialogueSide
import com.leistdev.weartranslator.ui.main.DialogueState
import com.leistdev.weartranslator.ui.theme.TranslationLargeTextStyle

@Composable
fun DialogueScreen(
    state: DialogueState,
    sourceLanguage: Language,
    targetLanguage: Language,
    onVoiceResult: (DialogueSide, String?) -> Unit,
    onVoiceUnavailable: () -> Unit,
    onSpeakResult: () -> Unit,
    onSwapLanguages: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val voicePrompt = stringResource(R.string.voice_prompt)
    var pendingSide by rememberSaveable { mutableStateOf<DialogueSide?>(null) }
    val voiceLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val side = pendingSide
            pendingSide = null
            if (side != null && result.resultCode == Activity.RESULT_OK) {
                val results =
                    result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                onVoiceResult(side, results?.firstOrNull())
            }
        }

    fun launchVoice(side: DialogueSide) {
        val language =
            if (side == DialogueSide.SOURCE) sourceLanguage else targetLanguage
        val intent =
            Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM,
                )
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, language.code)
                putExtra(RecognizerIntent.EXTRA_PROMPT, voicePrompt)
            }
        pendingSide = side
        try {
            if (intent.resolveActivity(context.packageManager) != null) {
                voiceLauncher.launch(intent)
            } else {
                pendingSide = null
                onVoiceUnavailable()
            }
        } catch (_: ActivityNotFoundException) {
            pendingSide = null
            onVoiceUnavailable()
        }
    }

    val columnState = rememberTransformingLazyColumnState()
    LaunchedEffect(state.resultScrollRequest) {
        if (state.resultScrollRequest > 0) {
            val targetIndex =
                when {
                    state.error != null -> 4
                    state.speechError != null && state.hasResult -> 5
                    state.hasResult -> 4
                    else -> null
                }
            if (targetIndex != null) {
                columnState.animateScrollToItem(targetIndex)
            }
        }
    }

    // Static rows keep the dialogue controls and result from morphing while scrolling.
    ScreenScaffold(scrollState = columnState, modifier = modifier) { contentPadding ->
        TransformingLazyColumn(
            state = columnState,
            contentPadding = contentPadding,
            modifier = Modifier.fillMaxSize(),
        ) {
            item(key = "header") {
                ListHeader(
                    modifier =
                        Modifier.fillMaxWidth()
                            .minimumVerticalContentPadding(
                                ListHeaderDefaults.minimumTopListContentPadding,
                                ListHeaderDefaults.minimumBottomListContentPadding,
                            ),
                ) {
                    Text(text = stringResource(R.string.dialogue_title))
                }
            }
            item(key = "hint") {
                Card(
                    modifier =
                        Modifier.fillMaxWidth()
                            .minimumVerticalContentPadding(
                                CardDefaults.minimumVerticalListContentPadding,
                            ),
                    colors =
                        CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        ),
                ) {
                    Text(
                        text = stringResource(R.string.dialogue_hint),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            item(key = "source") {
                Button(
                    onClick = { launchVoice(DialogueSide.SOURCE) },
                    enabled = !state.isBusy,
                    modifier =
                        Modifier.fillMaxWidth()
                            .minimumVerticalContentPadding(
                                ButtonDefaults.minimumVerticalListContentPadding,
                            ),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_mic),
                            contentDescription = null,
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = sourceLanguage.displayName(),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
            item(key = "target") {
                FilledTonalButton(
                    onClick = { launchVoice(DialogueSide.TARGET) },
                    enabled = !state.isBusy,
                    modifier =
                        Modifier.fillMaxWidth()
                            .minimumVerticalContentPadding(
                                ButtonDefaults.minimumVerticalListContentPadding,
                            ),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_mic),
                            contentDescription = null,
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = targetLanguage.displayName(),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
            if (state.isBusy) {
                item(key = "status") {
                    Card(
                        modifier =
                            Modifier.fillMaxWidth()
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                        colors =
                            CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainer,
                            ),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp,
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text =
                                    stringResource(
                                        if (state.downloadingModel) {
                                            R.string.downloading_language
                                        } else {
                                            R.string.translating
                                        },
                                    ),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
            state.error?.let { error ->
                item(key = "error") {
                    DialogueErrorCard(
                        error = error,
                        modifier =
                            Modifier.fillMaxWidth()
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                    )
                }
            }
            if (state.hasResult) {
                item(key = "result") {
                    Card(
                        modifier =
                            Modifier.fillMaxWidth()
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                        colors =
                            CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainer,
                            ),
                    ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            if (state.sourceText.isNotBlank()) {
                                Text(
                                    text = state.sourceText,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                            }
                            Text(
                                text = state.translatedText,
                                style = TranslationLargeTextStyle,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                            ) {
                                IconButton(onClick = onSpeakResult) {
                                    Icon(
                                        painter =
                                            painterResource(
                                                if (state.speaking) R.drawable.ic_stop
                                                else R.drawable.ic_volume_up,
                                            ),
                                        contentDescription =
                                            stringResource(
                                                if (state.speaking) R.string.stop_speaking
                                                else R.string.speak_result,
                                            ),
                                        tint =
                                            if (state.speaking) {
                                                MaterialTheme.colorScheme.secondary
                                            } else {
                                                MaterialTheme.colorScheme.onSurfaceVariant
                                            },
                                    )
                                }
                            }
                        }
                    }
                }
            }
            state.speechError?.let { error ->
                item(key = "speech_error") {
                    DialogueErrorCard(
                        error = error,
                        modifier =
                            Modifier.fillMaxWidth()
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                    )
                }
            }
            item(key = "swap") {
                FilledTonalButton(
                    onClick = onSwapLanguages,
                    enabled = !state.isBusy,
                    modifier =
                        Modifier.fillMaxWidth()
                            .minimumVerticalContentPadding(
                                ButtonDefaults.minimumVerticalListContentPadding,
                            ),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_swap),
                            contentDescription = null,
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.swap_languages),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DialogueErrorCard(error: AppError, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = stringResource(R.string.error_label).uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.error,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(error.messageRes()),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}
