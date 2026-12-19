package com.leistdev.weartranslator.ui.main

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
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
import androidx.wear.compose.material3.FilledTonalIconButton
import androidx.wear.compose.material3.Icon
import androidx.wear.compose.material3.IconButton
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.ScreenScaffold
import androidx.wear.compose.material3.SurfaceTransformation
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.lazy.rememberTransformationSpec
import androidx.wear.compose.material3.lazy.transformedHeight
import com.leistdev.weartranslator.R
import com.leistdev.weartranslator.model.AppError
import com.leistdev.weartranslator.model.Language
import com.leistdev.weartranslator.ui.components.displayName
import com.leistdev.weartranslator.ui.components.messageRes

private const val RESULT_ITEM_INDEX = 3

@Composable
fun MainScreen(
    state: TranslatorUiState,
    onInputTextChange: (String) -> Unit,
    onClearInput: () -> Unit,
    onPickLanguage: (forSource: Boolean) -> Unit,
    onSwapLanguages: () -> Unit,
    onTranslate: () -> Unit,
    onVoiceResult: (String?) -> Unit,
    onVoiceUnavailable: () -> Unit,
    onSpeakInput: () -> Unit,
    onSpeakResult: () -> Unit,
    onToggleResultFavorite: () -> Unit,
    onExpandResult: () -> Unit,
    onDialogueClick: () -> Unit,
    onHistoryClick: () -> Unit,
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val voicePrompt = stringResource(R.string.voice_prompt)
    val voiceLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val results =
                    result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                onVoiceResult(results?.firstOrNull())
            }
        }
    val sourceCode = state.sourceLanguage.code
    val voiceIntent =
        remember(sourceCode, voicePrompt) {
            Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM,
                )
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, sourceCode)
                putExtra(RecognizerIntent.EXTRA_PROMPT, voicePrompt)
            }
        }

    MainScreenContent(
        state = state,
        onInputTextChange = onInputTextChange,
        onClearInput = onClearInput,
        onPickLanguage = onPickLanguage,
        onSwapLanguages = onSwapLanguages,
        onTranslate = onTranslate,
        onVoiceClick = {
            try {
                if (voiceIntent.resolveActivity(context.packageManager) != null) {
                    voiceLauncher.launch(voiceIntent)
                } else {
                    onVoiceUnavailable()
                }
            } catch (_: ActivityNotFoundException) {
                onVoiceUnavailable()
            }
        },
        onSpeakInput = onSpeakInput,
        onSpeakResult = onSpeakResult,
        onToggleResultFavorite = onToggleResultFavorite,
        onExpandResult = onExpandResult,
        onDialogueClick = onDialogueClick,
        onHistoryClick = onHistoryClick,
        onSettingsClick = onSettingsClick,
        modifier = modifier,
    )
}

@Composable
fun MainScreenContent(
    state: TranslatorUiState,
    onInputTextChange: (String) -> Unit,
    onClearInput: () -> Unit,
    onPickLanguage: (forSource: Boolean) -> Unit,
    onSwapLanguages: () -> Unit,
    onTranslate: () -> Unit,
    onVoiceClick: () -> Unit,
    onSpeakInput: () -> Unit,
    onSpeakResult: () -> Unit,
    onToggleResultFavorite: () -> Unit,
    onExpandResult: () -> Unit,
    onDialogueClick: () -> Unit,
    onHistoryClick: () -> Unit,
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val columnState = rememberTransformingLazyColumnState()
    val transformationSpec = rememberTransformationSpec()
    val resultVisible = state.translationState !is TranslationState.Idle
    val speechError = state.speechError

    LaunchedEffect(state.resultScrollRequest) {
        if (state.resultScrollRequest > 0) {
            val targetIndex =
                when {
                    resultVisible && speechError != null -> RESULT_ITEM_INDEX + 1
                    resultVisible || speechError != null -> RESULT_ITEM_INDEX
                    else -> null
                }
            if (targetIndex != null) {
                columnState.animateScrollToItem(targetIndex)
            }
        }
    }

    ScreenScaffold(scrollState = columnState, modifier = modifier) { contentPadding ->
        TransformingLazyColumn(
            state = columnState,
            contentPadding = contentPadding,
            modifier = Modifier.fillMaxSize(),
        ) {
            item(key = "languages") {
                LanguagePairCard(
                    sourceLanguage = state.sourceLanguage,
                    targetLanguage = state.targetLanguage,
                    onPickSource = { onPickLanguage(true) },
                    onPickTarget = { onPickLanguage(false) },
                    onSwap = onSwapLanguages,
                    modifier =
                        Modifier.fillMaxWidth()
                            .transformedHeight(this, transformationSpec)
                            .minimumVerticalContentPadding(
                                CardDefaults.minimumVerticalListContentPadding,
                            ),
                    transformation = SurfaceTransformation(transformationSpec),
                )
            }
            item(key = "input") {
                InputCard(
                    text = state.inputText,
                    onTextChange = onInputTextChange,
                    onClear = onClearInput,
                    showSpeakButton = state.showInputSpeakButton,
                    isSpeaking = state.speakingTarget == SpeakTarget.INPUT,
                    onSpeak = onSpeakInput,
                    modifier =
                        Modifier.fillMaxWidth()
                            .transformedHeight(this, transformationSpec)
                            .minimumVerticalContentPadding(
                                CardDefaults.minimumVerticalListContentPadding,
                            ),
                    transformation = SurfaceTransformation(transformationSpec),
                )
            }
            item(key = "actions") {
                Row(
                    modifier =
                        Modifier.fillMaxWidth()
                            .transformedHeight(this, transformationSpec)
                            .minimumVerticalContentPadding(
                                ButtonDefaults.minimumVerticalListContentPadding,
                            ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Button(
                        onClick = onTranslate,
                        enabled = state.canTranslate,
                        modifier = Modifier.weight(1f),
                        transformation = SurfaceTransformation(transformationSpec),
                    ) {
                        Text(
                            text = stringResource(R.string.translate_button),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    if (state.voiceButtonEnabled) {
                        FilledTonalIconButton(
                            onClick = onVoiceClick,
                            enabled = !state.isBusy,
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_mic),
                                contentDescription = stringResource(R.string.voice_input),
                            )
                        }
                    }
                }
            }
            if (resultVisible) {
                item(key = "result") {
                    ResultCard(
                        state = state.translationState,
                        showSpeakButton = state.showResultSpeakButton,
                        isSpeaking = state.speakingTarget == SpeakTarget.OUTPUT,
                        onSpeak = onSpeakResult,
                        isFavorite = state.isResultFavorite,
                        onToggleFavorite = onToggleResultFavorite,
                        onExpand = onExpandResult,
                        modifier =
                            Modifier.fillMaxWidth()
                                .transformedHeight(this, transformationSpec)
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                        transformation = SurfaceTransformation(transformationSpec),
                    )
                }
            }
            if (speechError != null) {
                item(key = "speech_error") {
                    SpeechErrorCard(
                        error = speechError,
                        modifier =
                            Modifier.fillMaxWidth()
                                .transformedHeight(this, transformationSpec)
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                        transformation = SurfaceTransformation(transformationSpec),
                    )
                }
            }
            if (state.dialogueButtonEnabled) {
                item(key = "dialogue") {
                    FilledTonalButton(
                        onClick = onDialogueClick,
                        modifier =
                            Modifier.fillMaxWidth()
                                .transformedHeight(this, transformationSpec)
                                .minimumVerticalContentPadding(
                                    ButtonDefaults.minimumVerticalListContentPadding,
                                ),
                        transformation = SurfaceTransformation(transformationSpec),
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.ic_forum),
                                contentDescription = null,
                            )
                        },
                        label = {
                            Text(
                                text = stringResource(R.string.dialogue_title),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        },
                    )
                }
            }
            item(key = "history") {
                FilledTonalButton(
                    onClick = onHistoryClick,
                    modifier =
                        Modifier.fillMaxWidth()
                            .transformedHeight(this, transformationSpec)
                            .minimumVerticalContentPadding(
                                ButtonDefaults.minimumVerticalListContentPadding,
                            ),
                    transformation = SurfaceTransformation(transformationSpec),
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_history),
                            contentDescription = null,
                        )
                    },
                    label = {
                        Text(
                            text = stringResource(R.string.history_title),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                )
            }
            item(key = "settings") {
                FilledTonalButton(
                    onClick = onSettingsClick,
                    modifier =
                        Modifier.fillMaxWidth()
                            .transformedHeight(this, transformationSpec)
                            .minimumVerticalContentPadding(
                                ButtonDefaults.minimumVerticalListContentPadding,
                            ),
                    transformation = SurfaceTransformation(transformationSpec),
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_settings),
                            contentDescription = null,
                        )
                    },
                    label = {
                        Text(
                            text = stringResource(R.string.settings_title),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                )
            }
        }
    }
}

@Composable
private fun LanguagePairCard(
    sourceLanguage: Language,
    targetLanguage: Language,
    onPickSource: () -> Unit,
    onPickTarget: () -> Unit,
    onSwap: () -> Unit,
    modifier: Modifier = Modifier,
    transformation: SurfaceTransformation? = null,
) {
    Card(
        modifier = modifier,
        transformation = transformation,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
    ) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                LanguageSlot(
                    label = stringResource(R.string.source_language_label),
                    language = sourceLanguage,
                    onClick = onPickSource,
                )
                Box(
                    modifier =
                        Modifier.fillMaxWidth()
                            .padding(horizontal = 4.dp)
                            .height(1.dp)
                            .background(MaterialTheme.colorScheme.outlineVariant),
                )
                LanguageSlot(
                    label = stringResource(R.string.target_language_label),
                    language = targetLanguage,
                    onClick = onPickTarget,
                )
            }
            IconButton(onClick = onSwap, modifier = Modifier.padding(start = 4.dp)) {
                Icon(
                    painter = painterResource(R.drawable.ic_swap),
                    contentDescription = stringResource(R.string.swap_languages),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

@Composable
private fun LanguageSlot(
    label: String,
    language: Language,
    onClick: () -> Unit,
) {
    Column(
        modifier =
            Modifier.fillMaxWidth()
                .clickable(role = Role.Button, onClick = onClick)
                .padding(horizontal = 4.dp, vertical = 4.dp)
                .defaultMinSize(minHeight = 48.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = language.displayName(),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun InputCard(
    text: String,
    onTextChange: (String) -> Unit,
    onClear: () -> Unit,
    showSpeakButton: Boolean,
    isSpeaking: Boolean,
    onSpeak: () -> Unit,
    modifier: Modifier = Modifier,
    transformation: SurfaceTransformation? = null,
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    Card(
        modifier = modifier,
        transformation = transformation,
        colors =
            CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            ),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                BasicTextField(
                    value = text,
                    onValueChange = onTextChange,
                    modifier =
                        Modifier.weight(1f)
                            .defaultMinSize(minHeight = 48.dp)
                            .padding(vertical = 10.dp),
                    textStyle =
                        MaterialTheme.typography.bodyLarge.copy(
                            color = MaterialTheme.colorScheme.onSurface,
                        ),
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.secondary),
                    maxLines = 3,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { keyboardController?.hide() }),
                    decorationBox = { innerTextField ->
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.CenterStart,
                        ) {
                            if (text.isEmpty()) {
                                Text(
                                    text = stringResource(R.string.input_placeholder),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            innerTextField()
                        }
                    },
                )
                if (text.isNotEmpty()) {
                    IconButton(onClick = onClear) {
                        Icon(
                            painter = painterResource(R.drawable.ic_close),
                            contentDescription = stringResource(R.string.clear_input),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
            if (showSpeakButton) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                ) {
                    IconButton(onClick = onSpeak) {
                        Icon(
                            painter =
                                painterResource(
                                    if (isSpeaking) R.drawable.ic_stop
                                    else R.drawable.ic_volume_up,
                                ),
                            contentDescription =
                                stringResource(
                                    if (isSpeaking) R.string.stop_speaking
                                    else R.string.speak_input,
                                ),
                            tint =
                                if (isSpeaking) {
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

@Composable
private fun ResultCard(
    state: TranslationState,
    showSpeakButton: Boolean,
    isSpeaking: Boolean,
    onSpeak: () -> Unit,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onExpand: () -> Unit,
    modifier: Modifier = Modifier,
    transformation: SurfaceTransformation? = null,
) {
    Card(
        modifier = modifier,
        transformation = transformation,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            when (state) {
                TranslationState.Idle -> Unit
                TranslationState.DownloadingModel ->
                    ProgressRow(textRes = R.string.downloading_language)
                TranslationState.Translating -> ProgressRow(textRes = R.string.translating)
                is TranslationState.Success -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(R.string.translation_label).uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.weight(1f),
                        )
                        if (showSpeakButton) {
                            IconButton(onClick = onSpeak) {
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
                                    tint =
                                        if (isSpeaking) {
                                            MaterialTheme.colorScheme.secondary
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = state.translatedText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                    ) {
                        IconButton(onClick = onToggleFavorite) {
                            Icon(
                                painter =
                                    painterResource(
                                        if (isFavorite) R.drawable.ic_star_filled
                                        else R.drawable.ic_star,
                                    ),
                                contentDescription =
                                    stringResource(
                                        if (isFavorite) R.string.remove_from_favorites
                                        else R.string.add_to_favorites,
                                    ),
                                tint =
                                    if (isFavorite) {
                                        MaterialTheme.colorScheme.secondary
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                            )
                        }
                        IconButton(onClick = onExpand) {
                            Icon(
                                painter = painterResource(R.drawable.ic_fullscreen),
                                contentDescription = stringResource(R.string.expand_translation),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
                is TranslationState.Error -> ErrorMessage(error = state.error)
            }
        }
    }
}

@Composable
private fun SpeechErrorCard(
    error: AppError,
    modifier: Modifier = Modifier,
    transformation: SurfaceTransformation? = null,
) {
    Card(
        modifier = modifier,
        transformation = transformation,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) { ErrorMessage(error = error) }
    }
}

@Composable
private fun ErrorMessage(error: AppError) {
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

@Composable
private fun ProgressRow(@StringRes textRes: Int) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = stringResource(textRes),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
