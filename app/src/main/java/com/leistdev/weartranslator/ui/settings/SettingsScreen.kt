package com.leistdev.weartranslator.ui.settings

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.TransformingLazyColumn
import androidx.wear.compose.foundation.lazy.rememberTransformingLazyColumnState
import androidx.wear.compose.material3.AlertDialog
import androidx.wear.compose.material3.AlertDialogDefaults
import androidx.wear.compose.material3.ButtonDefaults
import androidx.wear.compose.material3.CardDefaults
import androidx.wear.compose.material3.FilledTonalButton
import androidx.wear.compose.material3.ListHeader
import androidx.wear.compose.material3.ListHeaderDefaults
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.RadioButton
import androidx.wear.compose.material3.ScreenScaffold
import androidx.wear.compose.material3.SurfaceTransformation
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.lazy.rememberTransformationSpec
import androidx.wear.compose.material3.lazy.transformedHeight
import com.leistdev.weartranslator.R
import com.leistdev.weartranslator.model.SpeakButtonMode
import com.leistdev.weartranslator.ui.components.OpenCodeSwitch

@Composable
fun SettingsScreen(
    voiceButtonEnabled: Boolean,
    onVoiceButtonEnabledChange: (Boolean) -> Unit,
    autoTranslateAfterVoice: Boolean,
    onAutoTranslateAfterVoiceChange: (Boolean) -> Unit,
    speakButtonMode: SpeakButtonMode = SpeakButtonMode.DEFAULT,
    onSpeakButtonModeChange: (SpeakButtonMode) -> Unit = {},
    onAboutClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val columnState = rememberTransformingLazyColumnState()
    val transformationSpec = rememberTransformationSpec()
    var showSpeakModeDialog by rememberSaveable { mutableStateOf(false) }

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
                            .transformedHeight(this, transformationSpec)
                            .minimumVerticalContentPadding(
                                ListHeaderDefaults.minimumTopListContentPadding,
                                ListHeaderDefaults.minimumBottomListContentPadding,
                            ),
                    transformation = SurfaceTransformation(transformationSpec),
                ) {
                    Text(text = stringResource(R.string.settings_title))
                }
            }
            item(key = "voice") {
                ToggleSettingRow(
                    label = stringResource(R.string.voice_button_setting),
                    description = stringResource(R.string.voice_button_setting_description),
                    checked = voiceButtonEnabled,
                    onCheckedChange = onVoiceButtonEnabledChange,
                    modifier =
                        Modifier.fillMaxWidth()
                            .transformedHeight(this, transformationSpec)
                            .minimumVerticalContentPadding(
                                CardDefaults.minimumVerticalListContentPadding,
                            ),
                    transformation = SurfaceTransformation(transformationSpec),
                )
            }
            item(key = "auto_translate") {
                ToggleSettingRow(
                    label = stringResource(R.string.auto_translate_after_voice),
                    description =
                        stringResource(R.string.auto_translate_after_voice_description),
                    checked = autoTranslateAfterVoice,
                    onCheckedChange = onAutoTranslateAfterVoiceChange,
                    modifier =
                        Modifier.fillMaxWidth()
                            .transformedHeight(this, transformationSpec)
                            .minimumVerticalContentPadding(
                                CardDefaults.minimumVerticalListContentPadding,
                            ),
                    transformation = SurfaceTransformation(transformationSpec),
                )
            }
            item(key = "speak_button") {
                ChoiceSettingRow(
                    label = stringResource(R.string.speak_button_setting),
                    value = stringResource(speakButtonModeLabelRes(speakButtonMode)),
                    onClick = { showSpeakModeDialog = true },
                    modifier =
                        Modifier.fillMaxWidth()
                            .transformedHeight(this, transformationSpec)
                            .minimumVerticalContentPadding(
                                CardDefaults.minimumVerticalListContentPadding,
                            ),
                    transformation = SurfaceTransformation(transformationSpec),
                )
            }
            item(key = "about") {
                FilledTonalButton(
                    onClick = onAboutClick,
                    modifier =
                        Modifier.fillMaxWidth()
                            .transformedHeight(this, transformationSpec)
                            .minimumVerticalContentPadding(
                                ButtonDefaults.minimumVerticalListContentPadding,
                            ),
                    transformation = SurfaceTransformation(transformationSpec),
                    label = {
                        Text(
                            text = stringResource(R.string.about_title),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                )
            }
        }
    }
    if (showSpeakModeDialog) {
        SpeakButtonModeDialog(
            selectedMode = speakButtonMode,
            onModeSelected = { mode ->
                onSpeakButtonModeChange(mode)
                showSpeakModeDialog = false
            },
            onDismiss = { showSpeakModeDialog = false },
        )
    }
}

@Composable
internal fun SpeakButtonModeDialog(
    selectedMode: SpeakButtonMode,
    onModeSelected: (SpeakButtonMode) -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        visible = true,
        onDismissRequest = onDismiss,
        title = { Text(text = stringResource(R.string.speak_button_setting)) },
        text = { Text(text = stringResource(R.string.speak_button_dialog_text)) },
        confirmButton = { AlertDialogDefaults.ConfirmButton(onClick = onDismiss) },
    ) {
        SpeakButtonMode.entries.forEach { mode ->
            item(key = mode.name) {
                RadioButton(
                    label = {
                        Text(
                            text = stringResource(speakButtonModeLabelRes(mode)),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    selected = mode == selectedMode,
                    onSelect = { onModeSelected(mode) },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@StringRes
private fun speakButtonModeLabelRes(mode: SpeakButtonMode): Int =
    when (mode) {
        SpeakButtonMode.BOTH -> R.string.speak_mode_both
        SpeakButtonMode.INPUT_ONLY -> R.string.speak_mode_input
        SpeakButtonMode.OUTPUT_ONLY -> R.string.speak_mode_output
        SpeakButtonMode.OFF -> R.string.speak_mode_off
    }

@Composable
private fun ChoiceSettingRow(
    label: String,
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    transformation: SurfaceTransformation? = null,
) {
    val shape = MaterialTheme.shapes.large
    Row(
        modifier =
            modifier
                .clip(shape)
                .background(MaterialTheme.colorScheme.surfaceContainer)
                .clickable(role = Role.Button, onClick = onClick)
                .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun ToggleSettingRow(
    label: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    transformation: SurfaceTransformation? = null,
) {
    val shape = MaterialTheme.shapes.large
    Row(
        modifier =
            modifier
                .clip(shape)
                .background(MaterialTheme.colorScheme.surfaceContainer)
                .toggleable(
                    value = checked,
                    role = Role.Switch,
                    onValueChange = onCheckedChange,
                )
                .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        OpenCodeSwitch(checked = checked)
    }
}
