package com.leistdev.weartranslator.ui.languages

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.TransformingLazyColumn
import androidx.wear.compose.foundation.lazy.TransformingLazyColumnDefaults
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.foundation.lazy.rememberTransformingLazyColumnState
import androidx.wear.compose.foundation.rotary.RotaryScrollableDefaults
import androidx.wear.compose.material3.Card
import androidx.wear.compose.material3.CardDefaults
import androidx.wear.compose.material3.Icon
import androidx.wear.compose.material3.IconButton
import androidx.wear.compose.material3.ListHeader
import androidx.wear.compose.material3.ListHeaderDefaults
import androidx.wear.compose.material3.ListSubHeader
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.ScreenScaffold
import androidx.wear.compose.material3.SurfaceTransformation
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.lazy.rememberTransformationSpec
import androidx.wear.compose.material3.lazy.transformedHeight
import com.leistdev.weartranslator.R
import com.leistdev.weartranslator.data.LanguageCatalog
import com.leistdev.weartranslator.model.Language

@Composable
fun LanguagePickerScreen(
    forSource: Boolean,
    selectedLanguage: Language,
    recentLanguages: List<Language>,
    favoriteLanguages: List<Language>,
    onLanguageSelected: (Language) -> Unit,
    onToggleFavorite: (Language) -> Unit,
    modifier: Modifier = Modifier,
) {
    val columnState = rememberTransformingLazyColumnState()
    val transformationSpec = rememberTransformationSpec()
    val favoriteCodes = favoriteLanguages.map { it.code }.toSet()
    val recentToShow = recentLanguages.filterNot { it.code in favoriteCodes }
    val hasQuickSections = favoriteLanguages.isNotEmpty() || recentToShow.isNotEmpty()

    ScreenScaffold(scrollState = columnState, modifier = modifier) { contentPadding ->
        TransformingLazyColumn(
            state = columnState,
            contentPadding = contentPadding,
            flingBehavior = TransformingLazyColumnDefaults.snapFlingBehavior(columnState),
            rotaryScrollableBehavior = RotaryScrollableDefaults.snapBehavior(columnState),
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
                    Text(
                        text =
                            stringResource(
                                if (forSource) R.string.pick_source_title
                                else R.string.pick_target_title,
                            ),
                    )
                }
            }
            if (forSource) {
                item(key = "auto_detect") {
                    val autoSelected =
                        selectedLanguage.code == LanguageCatalog.AUTO_DETECT_CODE
                    Card(
                        onClick = {
                            onLanguageSelected(LanguageCatalog.autoDetectLanguage)
                        },
                        modifier =
                            Modifier.fillMaxWidth()
                                .transformedHeight(this, transformationSpec)
                                .minimumVerticalContentPadding(
                                    CardDefaults.minimumVerticalListContentPadding,
                                ),
                        transformation = SurfaceTransformation(transformationSpec),
                        colors =
                            CardDefaults.cardColors(
                                containerColor =
                                    if (autoSelected) {
                                        MaterialTheme.colorScheme.surfaceContainerHigh
                                    } else {
                                        MaterialTheme.colorScheme.surfaceContainer
                                    },
                            ),
                        contentPadding =
                            PaddingValues(start = 12.dp, end = 12.dp, top = 4.dp, bottom = 4.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = stringResource(R.string.detect_language_title),
                                modifier = Modifier.weight(1f),
                                style = MaterialTheme.typography.bodyLarge,
                                color =
                                    if (autoSelected) {
                                        MaterialTheme.colorScheme.secondary
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    },
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            if (autoSelected) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_check),
                                    contentDescription = stringResource(R.string.selected_language),
                                    modifier = Modifier.size(20.dp),
                                    tint = MaterialTheme.colorScheme.secondary,
                                )
                            }
                        }
                    }
                }
            }
            if (favoriteLanguages.isNotEmpty()) {
                item(key = "favorites_header") {
                    SectionHeader(
                        title = stringResource(R.string.favorite_languages),
                        modifier =
                            Modifier.fillMaxWidth()
                                .transformedHeight(this, transformationSpec)
                                .minimumVerticalContentPadding(
                                    ListHeaderDefaults.minimumTopListContentPadding,
                                    ListHeaderDefaults.minimumBottomListContentPadding,
                                ),
                        transformation = SurfaceTransformation(transformationSpec),
                    )
                }
                items(favoriteLanguages, key = { "favorite_${it.code}" }) { language ->
                    LanguageCard(
                        language = language,
                        selected = language.code == selectedLanguage.code,
                        favorite = true,
                        onClick = { onLanguageSelected(language) },
                        onToggleFavorite = { onToggleFavorite(language) },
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
            if (recentToShow.isNotEmpty()) {
                item(key = "recent_header") {
                    SectionHeader(
                        title = stringResource(R.string.recent_languages),
                        modifier =
                            Modifier.fillMaxWidth()
                                .transformedHeight(this, transformationSpec)
                                .minimumVerticalContentPadding(
                                    ListHeaderDefaults.minimumTopListContentPadding,
                                    ListHeaderDefaults.minimumBottomListContentPadding,
                                ),
                        transformation = SurfaceTransformation(transformationSpec),
                    )
                }
                items(recentToShow, key = { "recent_${it.code}" }) { language ->
                    LanguageCard(
                        language = language,
                        selected = language.code == selectedLanguage.code,
                        favorite = language.code in favoriteCodes,
                        onClick = { onLanguageSelected(language) },
                        onToggleFavorite = { onToggleFavorite(language) },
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
            if (hasQuickSections) {
                item(key = "all_header") {
                    SectionHeader(
                        title = stringResource(R.string.all_languages),
                        modifier =
                            Modifier.fillMaxWidth()
                                .transformedHeight(this, transformationSpec)
                                .minimumVerticalContentPadding(
                                    ListHeaderDefaults.minimumTopListContentPadding,
                                    ListHeaderDefaults.minimumBottomListContentPadding,
                                ),
                        transformation = SurfaceTransformation(transformationSpec),
                    )
                }
            }
            items(LanguageCatalog.languages, key = { "all_${it.code}" }) { language ->
                LanguageCard(
                    language = language,
                    selected = language.code == selectedLanguage.code,
                    favorite = language.code in favoriteCodes,
                    onClick = { onLanguageSelected(language) },
                    onToggleFavorite = { onToggleFavorite(language) },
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
    }
}

@Composable
private fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    transformation: SurfaceTransformation? = null,
) {
    ListSubHeader(
        modifier = modifier,
        transformation = transformation,
        label = {
            Text(text = title, maxLines = 1, overflow = TextOverflow.Ellipsis)
        },
    )
}

@Composable
private fun LanguageCard(
    language: Language,
    selected: Boolean,
    favorite: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier,
    transformation: SurfaceTransformation? = null,
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        transformation = transformation,
        colors =
            CardDefaults.cardColors(
                containerColor =
                    if (selected) {
                        MaterialTheme.colorScheme.surfaceContainerHigh
                    } else {
                        MaterialTheme.colorScheme.surfaceContainer
                    },
            ),
        contentPadding = PaddingValues(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
    ) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = language.nativeName,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyLarge,
                color =
                    if (selected) {
                        MaterialTheme.colorScheme.secondary
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (selected) {
                Icon(
                    painter = painterResource(R.drawable.ic_check),
                    contentDescription = stringResource(R.string.selected_language),
                    modifier = Modifier.size(20.dp),
                    tint = MaterialTheme.colorScheme.secondary,
                )
            }
            IconButton(onClick = onToggleFavorite) {
                Icon(
                    painter =
                        painterResource(
                            if (favorite) R.drawable.ic_star_filled else R.drawable.ic_star,
                        ),
                    contentDescription =
                        stringResource(
                            if (favorite) R.string.remove_from_favorites
                            else R.string.add_to_favorites,
                        ),
                    tint =
                        if (favorite) {
                            MaterialTheme.colorScheme.secondary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                )
            }
        }
    }
}
