package com.leistdev.weartranslator.ui.models

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.TransformingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.foundation.lazy.rememberTransformingLazyColumnState
import androidx.wear.compose.material3.AlertDialog
import androidx.wear.compose.material3.AlertDialogDefaults
import androidx.wear.compose.material3.ButtonDefaults
import androidx.wear.compose.material3.Card
import androidx.wear.compose.material3.CardDefaults
import androidx.wear.compose.material3.CircularProgressIndicator
import androidx.wear.compose.material3.FilledTonalButton
import androidx.wear.compose.material3.Icon
import androidx.wear.compose.material3.IconButton
import androidx.wear.compose.material3.ListHeader
import androidx.wear.compose.material3.ListHeaderDefaults
import androidx.wear.compose.material3.ListSubHeader
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.ScreenScaffold
import androidx.wear.compose.material3.Text
import com.leistdev.weartranslator.R
import com.leistdev.weartranslator.data.LanguageCatalog
import com.leistdev.weartranslator.model.AppError
import com.leistdev.weartranslator.model.Language
import com.leistdev.weartranslator.ui.components.messageRes
import com.leistdev.weartranslator.ui.main.DownloadedModelsState

@Composable
fun ModelsScreen(
    state: DownloadedModelsState,
    onRefresh: () -> Unit,
    onDownloadLanguage: (Language) -> Unit,
    onDeleteLanguage: (Language) -> Unit,
    onDeleteAll: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val columnState = rememberTransformingLazyColumnState()
    var pendingLanguage by remember { mutableStateOf<Language?>(null) }
    var confirmDeleteAll by remember { mutableStateOf(false) }
    val availableLanguages =
        LanguageCatalog.languages.filter { language ->
            language.code != LanguageCatalog.ENGLISH_CODE &&
                state.languages.none { it.code == language.code }
        }

    // Static rows (no transformedHeight/SurfaceTransformation) keep model cards from overlapping
    // while scrolling, matching the settings screen.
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
                    Text(text = stringResource(R.string.downloaded_models_title))
                }
            }
            if (state.loading && state.languages.isEmpty()) {
                item(key = "loading") {
                    ProgressCard(
                        text = stringResource(R.string.models_loading),
                        modifier =
                            Modifier.fillMaxWidth()
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                    )
                }
            }
            val error = state.error
            if (error != null) {
                item(key = "error") {
                    ModelsErrorCard(
                        error = error,
                        modifier =
                            Modifier.fillMaxWidth()
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                    )
                }
                if (!state.loaded) {
                    item(key = "retry") {
                        FilledTonalButton(
                            onClick = onRefresh,
                            enabled = !state.loading,
                            modifier =
                                Modifier.fillMaxWidth()
                                    .minimumVerticalContentPadding(
                                        ButtonDefaults.minimumVerticalListContentPadding,
                                    ),
                            label = {
                                Text(
                                    text = stringResource(R.string.models_retry),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            },
                        )
                    }
                }
            }
            if (state.downloadingCode != null) {
                item(key = "downloading") {
                    ProgressCard(
                        text = stringResource(R.string.downloading_language),
                        modifier =
                            Modifier.fillMaxWidth()
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                    )
                }
            }
            if (state.loaded && state.languages.isEmpty() && !state.loading) {
                item(key = "empty") {
                    InfoCard(
                        text = stringResource(R.string.models_empty),
                        modifier =
                            Modifier.fillMaxWidth()
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                    )
                }
            }
            items(state.languages, key = { "downloaded_${it.code}" }) { language ->
                ModelRow(
                    language = language,
                    deleting = state.deletingAll || language.code in state.deletingCodes,
                    deleteEnabled = !state.isBusy && !state.loading,
                    onDeleteClick = { pendingLanguage = language },
                    modifier =
                        Modifier.fillMaxWidth()
                            .minimumVerticalContentPadding(
                                CardDefaults.minimumVerticalListContentPadding,
                            ),
                )
            }
            if (state.languages.isNotEmpty()) {
                item(key = "delete_all") {
                    FilledTonalButton(
                        onClick = { confirmDeleteAll = true },
                        enabled = !state.isBusy && !state.loading,
                        modifier =
                            Modifier.fillMaxWidth()
                                .minimumVerticalContentPadding(
                                    ButtonDefaults.minimumVerticalListContentPadding,
                                ),
                        label = {
                            Text(
                                text =
                                    stringResource(
                                        if (state.deletingAll) R.string.models_deleting
                                        else R.string.models_delete_all,
                                    ),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                        },
                    )
                }
            }
            if (availableLanguages.isNotEmpty()) {
                item(key = "available_header") {
                    ListSubHeader(
                        modifier =
                            Modifier.fillMaxWidth()
                                .minimumVerticalContentPadding(
                                    ListHeaderDefaults.minimumTopListContentPadding,
                                    ListHeaderDefaults.minimumBottomListContentPadding,
                                ),
                        label = {
                            Text(
                                text = stringResource(R.string.models_available_title),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                        },
                    )
                }
                items(availableLanguages, key = { "available_${it.code}" }) { language ->
                    AvailableModelRow(
                        language = language,
                        downloading = state.downloadingCode == language.code,
                        downloadEnabled = !state.isBusy && !state.loading,
                        onDownloadClick = { onDownloadLanguage(language) },
                        modifier =
                            Modifier.fillMaxWidth()
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                    )
                }
            }
            item(key = "builtin_info") {
                InfoCard(
                    text = stringResource(R.string.models_builtin_info),
                    modifier =
                        Modifier.fillMaxWidth()
                            .minimumVerticalContentPadding(
                                CardDefaults.minimumVerticalListContentPadding,
                            ),
                )
            }
            item(key = "tts_info") {
                InfoCard(
                    text = stringResource(R.string.models_tts_info),
                    modifier =
                        Modifier.fillMaxWidth()
                            .minimumVerticalContentPadding(
                                CardDefaults.minimumVerticalListContentPadding,
                            ),
                )
            }
        }
    }

    pendingLanguage?.let { language ->
        ConfirmModelDeletionDialog(
            title = stringResource(R.string.delete_model_title, language.nativeName),
            text = stringResource(R.string.delete_model_text),
            onConfirm = {
                onDeleteLanguage(language)
                pendingLanguage = null
            },
            onDismiss = { pendingLanguage = null },
        )
    }
    if (confirmDeleteAll) {
        ConfirmModelDeletionDialog(
            title = stringResource(R.string.delete_all_models_title),
            text = stringResource(R.string.delete_all_models_text),
            onConfirm = {
                onDeleteAll()
                confirmDeleteAll = false
            },
            onDismiss = { confirmDeleteAll = false },
        )
    }
}

@Composable
internal fun ConfirmModelDeletionDialog(
    title: String,
    text: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        visible = true,
        onDismissRequest = onDismiss,
        title = { Text(text = title) },
        text = { Text(text = text) },
        confirmButton = { AlertDialogDefaults.ConfirmButton(onClick = onConfirm) },
        dismissButton = { AlertDialogDefaults.DismissButton(onClick = onDismiss) },
    )
}

@Composable
private fun ModelRow(
    language: Language,
    deleting: Boolean,
    deleteEnabled: Boolean,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        contentPadding = PaddingValues(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
    ) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            ModelLabel(language = language, modifier = Modifier.weight(1f))
            if (deleting) {
                Box(modifier = Modifier.size(48.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                    )
                }
            } else {
                IconButton(onClick = onDeleteClick, enabled = deleteEnabled) {
                    Icon(
                        painter = painterResource(R.drawable.ic_delete),
                        contentDescription = stringResource(R.string.models_delete),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun AvailableModelRow(
    language: Language,
    downloading: Boolean,
    downloadEnabled: Boolean,
    onDownloadClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        contentPadding = PaddingValues(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
    ) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            ModelLabel(language = language, modifier = Modifier.weight(1f))
            if (downloading) {
                Box(modifier = Modifier.size(48.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                    )
                }
            } else {
                IconButton(onClick = onDownloadClick, enabled = downloadEnabled) {
                    Icon(
                        painter = painterResource(R.drawable.ic_download),
                        contentDescription = stringResource(R.string.download_model),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun ModelLabel(language: Language, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(vertical = 6.dp)) {
        Text(
            text = language.nativeName,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = stringResource(R.string.models_translation_component),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun ProgressCard(text: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun ModelsErrorCard(error: AppError, modifier: Modifier = Modifier) {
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

@Composable
private fun InfoCard(text: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
