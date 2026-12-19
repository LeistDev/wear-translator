package com.leistdev.weartranslator.tile

import androidx.wear.protolayout.ActionBuilders
import androidx.wear.protolayout.ColorBuilders
import androidx.wear.protolayout.DimensionBuilders
import androidx.wear.protolayout.LayoutElementBuilders
import androidx.wear.protolayout.ModifiersBuilders
import androidx.wear.protolayout.ResourceBuilders
import androidx.wear.protolayout.TimelineBuilders
import androidx.wear.tiles.RequestBuilders
import androidx.wear.tiles.TileBuilders
import androidx.wear.tiles.TileService
import com.google.common.util.concurrent.Futures
import com.google.common.util.concurrent.ListenableFuture
import com.leistdev.weartranslator.MainActivity
import com.leistdev.weartranslator.R

/** Quick-launch tile: opens the translator or goes straight to the dialogue screen. */
class TranslatorTileService : TileService() {
    override fun onTileRequest(
        requestParams: RequestBuilders.TileRequest,
    ): ListenableFuture<TileBuilders.Tile> {
        val tile =
            TileBuilders.Tile.Builder()
                .setResourcesVersion(RESOURCES_VERSION)
                .setTileTimeline(TimelineBuilders.Timeline.fromLayoutElement(buildLayout()))
                .build()
        return Futures.immediateFuture(tile)
    }

    override fun onTileResourcesRequest(
        requestParams: RequestBuilders.ResourcesRequest,
    ): ListenableFuture<ResourceBuilders.Resources> {
        return Futures.immediateFuture(
            ResourceBuilders.Resources.Builder().setVersion(RESOURCES_VERSION).build(),
        )
    }

    private fun buildLayout(): LayoutElementBuilders.LayoutElement {
        val expanded = DimensionBuilders.ExpandedDimensionProp.Builder().build()
        val rootModifiers =
            ModifiersBuilders.Modifiers.Builder()
                .setBackground(
                    ModifiersBuilders.Background.Builder()
                        .setColor(ColorBuilders.ColorProp.Builder(BACKGROUND).build())
                        .build(),
                )
                .setPadding(
                    ModifiersBuilders.Padding.Builder()
                        .setAll(DimensionBuilders.DpProp.Builder(8f).build())
                        .build(),
                )
                .build()
        val column =
            LayoutElementBuilders.Column.Builder()
                .setWidth(expanded)
                .setHeight(DimensionBuilders.WrappedDimensionProp.Builder().build())
                .setHorizontalAlignment(LayoutElementBuilders.HORIZONTAL_ALIGN_CENTER)
                .addContent(text(getString(R.string.app_name), SUBTLE_INK, 12f))
                .addContent(spacer(6f))
                .addContent(
                    button(
                        label = getString(R.string.translate_button),
                        background = INK,
                        textColor = BACKGROUND,
                        onClick = launchAction(openDialogue = false),
                    ),
                )
                .addContent(spacer(6f))
                .addContent(
                    button(
                        label = getString(R.string.dialogue_title),
                        background = SURFACE_HIGHLIGHT,
                        textColor = INK,
                        onClick = launchAction(openDialogue = true),
                    ),
                )
                .build()
        return LayoutElementBuilders.Box.Builder()
            .setWidth(expanded)
            .setHeight(expanded)
            .setHorizontalAlignment(LayoutElementBuilders.HORIZONTAL_ALIGN_CENTER)
            .setVerticalAlignment(LayoutElementBuilders.VERTICAL_ALIGN_CENTER)
            .setModifiers(rootModifiers)
            .addContent(column)
            .build()
    }

    private fun button(
        label: String,
        background: Int,
        textColor: Int,
        onClick: ActionBuilders.Action,
    ): LayoutElementBuilders.Box {
        val modifiers =
            ModifiersBuilders.Modifiers.Builder()
                .setBackground(
                    ModifiersBuilders.Background.Builder()
                        .setColor(ColorBuilders.ColorProp.Builder(background).build())
                        .setCorner(
                            ModifiersBuilders.Corner.Builder()
                                .setRadius(DimensionBuilders.DpProp.Builder(12f).build())
                                .build(),
                        )
                        .build(),
                )
                .setClickable(
                    ModifiersBuilders.Clickable.Builder()
                        .setId(if (background == INK) "translate" else "dialogue")
                        .setOnClick(onClick)
                        .build(),
                )
                .build()
        return LayoutElementBuilders.Box.Builder()
            .setWidth(DimensionBuilders.ExpandedDimensionProp.Builder().build())
            .setHeight(DimensionBuilders.DpProp.Builder(44f).build())
            .setHorizontalAlignment(LayoutElementBuilders.HORIZONTAL_ALIGN_CENTER)
            .setVerticalAlignment(LayoutElementBuilders.VERTICAL_ALIGN_CENTER)
            .setModifiers(modifiers)
            .addContent(text(label, textColor, 15f, bold = true))
            .build()
    }

    private fun text(
        value: String,
        color: Int,
        sizeSp: Float,
        bold: Boolean = false,
    ): LayoutElementBuilders.Text {
        val style =
            LayoutElementBuilders.FontStyle.Builder()
                .setSize(
                    DimensionBuilders.SpProp.Builder().setValue(sizeSp).build(),
                )
                .setColor(ColorBuilders.ColorProp.Builder(color).build())
                .setWeight(
                    if (bold) LayoutElementBuilders.FONT_WEIGHT_BOLD
                    else LayoutElementBuilders.FONT_WEIGHT_NORMAL,
                )
                .build()
        return LayoutElementBuilders.Text.Builder()
            .setText(value)
            .setMaxLines(1)
            .setOverflow(LayoutElementBuilders.TEXT_OVERFLOW_ELLIPSIZE_END)
            .setFontStyle(style)
            .build()
    }

    private fun spacer(heightDp: Float): LayoutElementBuilders.Spacer =
        LayoutElementBuilders.Spacer.Builder()
            .setHeight(DimensionBuilders.DpProp.Builder(heightDp).build())
            .build()

    private fun launchAction(openDialogue: Boolean): ActionBuilders.Action {
        val activity =
            ActionBuilders.AndroidActivity.Builder()
                .setPackageName(packageName)
                .setClassName(MainActivity::class.java.name)
        if (openDialogue) {
            activity.addKeyToExtraMapping(
                MainActivity.EXTRA_OPEN_DIALOGUE,
                ActionBuilders.AndroidBooleanExtra.Builder().setValue(true).build(),
            )
        }
        return ActionBuilders.LaunchAction.Builder()
            .setAndroidActivity(activity.build())
            .build()
    }

    private companion object {
        const val RESOURCES_VERSION = "1"
        const val BACKGROUND = 0xFF0C0C0C.toInt()
        const val INK = 0xFFFAFAFA.toInt()
        const val SURFACE_HIGHLIGHT = 0xFF242424.toInt()
        const val SUBTLE_INK = 0xFF8F8F8F.toInt()
    }
}
