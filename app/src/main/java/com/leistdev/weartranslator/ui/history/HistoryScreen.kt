package com.leistdev.weartranslator.ui.history

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.TransformingLazyColumn
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.foundation.lazy.rememberTransformingLazyColumnState
import androidx.wear.compose.material3.ButtonDefaults
import androidx.wear.compose.material3.Card
import androidx.wear.compose.material3.CardDefaults
import androidx.wear.compose.material3.FilledTonalButton
import androidx.wear.compose.material3.Icon
import androidx.wear.compose.material3.IconButton
import androidx.wear.compose.material3.ListHeader
import androidx.wear.compose.material3.ListHeaderDefaults
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.ScreenScaffold
import androidx.wear.compose.material3.SurfaceTransformation
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.lazy.rememberTransformationSpec
import androidx.wear.compose.material3.lazy.transformedHeight
import com.leistdev.weartranslator.R
import com.leistdev.weartranslator.data.LanguageCatalog
import com.leistdev.weartranslator.model.HistoryEntry

internal fun historyEntryKey(entry: HistoryEntry): String =
    "${entry.createdAtMillis}-${entry.sourceLanguageCode}-${entry.targetLanguageCode}-" +
        "${entry.sourceText.hashCode()}-${entry.translatedText.hashCode()}"

@Composable
fun HistoryScreen(
    history: List<HistoryEntry>,
    onEntryClick: (HistoryEntry) -> Unit,
    onClearHistory: () -> Unit,
    onToggleFavorite: (HistoryEntry) -> Unit,
    onFavoritesClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val columnState = rememberTransformingLazyColumnState()
    val transformationSpec = rememberTransformationSpec()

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
                    Text(text = stringResource(R.string.history_title))
                }
            }
            item(key = "favorites") {
                FilledTonalButton(
                    onClick = onFavoritesClick,
                    modifier =
                        Modifier.fillMaxWidth()
                            .transformedHeight(this, transformationSpec)
                            .minimumVerticalContentPadding(
                                ButtonDefaults.minimumVerticalListContentPadding,
                            ),
                    transformation = SurfaceTransformation(transformationSpec),
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_star_filled),
                            contentDescription = null,
                        )
                    },
                    label = {
                        Text(
                            text = stringResource(R.string.favorite_translations_title),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                )
            }
            if (history.isEmpty()) {
                item(key = "empty") {
                    Card(
                        modifier =
                            Modifier.fillMaxWidth()
                                .transformedHeight(this, transformationSpec)
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                        transformation = SurfaceTransformation(transformationSpec),
                        colors =
                            CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainer,
                            ),
                    ) {
                        Text(
                            text = stringResource(R.string.history_empty),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            } else {
                items(history, key = { historyEntryKey(it) }) { entry ->
                    HistoryCard(
                        entry = entry,
                        onClick = { onEntryClick(entry) },
                        onToggleFavorite = { onToggleFavorite(entry) },
                        modifier =
                            Modifier.fillMaxWidth()
                                .transformedHeight(this, transformationSpec)
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                        transformation = SurfaceTransformation(transformationSpec),
                    )
                }
                item(key = "clear") {
                    FilledTonalButton(
                        onClick = onClearHistory,
                        modifier =
                            Modifier.fillMaxWidth()
                                .transformedHeight(this, transformationSpec)
                                .minimumVerticalContentPadding(
                                    ButtonDefaults.minimumVerticalListContentPadding,
                                ),
                        transformation = SurfaceTransformation(transformationSpec),
                        label = {
                            Text(
                                text = stringResource(R.string.history_clear),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                        },
                    )
                }
            }
        }
    }
}

@Composable
internal fun HistoryCard(
    entry: HistoryEntry,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier,
    transformation: SurfaceTransformation? = null,
) {
    val sourceName =
        LanguageCatalog.byCode(entry.sourceLanguageCode)?.nativeName ?: entry.sourceLanguageCode
    val targetName =
        LanguageCatalog.byCode(entry.targetLanguageCode)?.nativeName ?: entry.targetLanguageCode
    Card(
        onClick = onClick,
        modifier = modifier,
        transformation = transformation,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(R.string.history_pair, sourceName, targetName),
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                IconButton(onClick = onToggleFavorite) {
                    Icon(
                        painter =
                            painterResource(
                                if (entry.favorite) R.drawable.ic_star_filled
                                else R.drawable.ic_star,
                            ),
                        contentDescription =
                            stringResource(
                                if (entry.favorite) R.string.remove_from_favorites
                                else R.string.add_to_favorites,
                            ),
                        modifier = Modifier.size(20.dp),
                        tint =
                            if (entry.favorite) {
                                MaterialTheme.colorScheme.secondary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                    )
                }
            }
            Text(
                text = entry.sourceText,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = entry.translatedText,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
