package com.maxdgf.minirandomizer.appwidget.ui.screen


import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.Button
import androidx.glance.ColorFilter
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.action.actionParametersOf
import androidx.glance.action.clickable
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.components.CircleIconButton
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.lazy.GridCells
import androidx.glance.appwidget.lazy.LazyVerticalGrid
import androidx.glance.appwidget.lazy.items
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.height
import androidx.glance.layout.size
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle

import com.maxdgf.minirandomizer.R
import com.maxdgf.minirandomizer.appwidget.logic.action.CastLotsAction
import com.maxdgf.minirandomizer.appwidget.logic.action.ChangeLotsCountAction
import com.maxdgf.minirandomizer.appwidget.logic.action.ChangeMarkedLotsCountAction
import com.maxdgf.minirandomizer.appwidget.logic.action.CheckLotAction
import com.maxdgf.minirandomizer.appwidget.logic.action.ShowMarkedLotsAction
import com.maxdgf.minirandomizer.appwidget.state.event.NumberChangeType
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.state.model.Lot
import com.maxdgf.minirandomizer.appwidget.ui.component.VerticalNumberPicker
import com.maxdgf.minirandomizer.appwidget.ui.component.RandomizingView
import com.maxdgf.minirandomizer.appwidget.ui.layout.ScreenActionCascade


/** Creates cast lots screen.
 *
 * @param lotsCount count of lots
 * @param markedLotsCount count of marked lots
 * @param lotsList list of lots
 * @param randomizingState lots list randomization state */
@Composable
fun CastLotsScreen(
    lotsCount: Int,
    markedLotsCount: Int,
    lotsList: List<Lot>?,
    randomizingState: RandomizingState
) {
    ScreenActionCascade(
        titleText = "cast lots",
        leftContent = {
            VerticalNumberPicker(
                title = "count",
                currentNumber = lotsCount,
                onIncreaseNumber = actionRunCallback<ChangeLotsCountAction>(
                    actionParametersOf(ChangeLotsCountAction.numberChangeTypeKey to NumberChangeType.INCREASE.name)
                ),
                onDecreaseNumber = actionRunCallback<ChangeLotsCountAction>(
                    actionParametersOf(ChangeLotsCountAction.numberChangeTypeKey to NumberChangeType.DECREASE.name)
                )
            )
        },
        centerContent = {
            when (randomizingState) {
                RandomizingState.IDLE -> {
                    // check lots list
                    if (lotsList != null) {
                        // Lots list
                        LazyVerticalGrid(
                            modifier = GlanceModifier
                                .fillMaxHeight()
                                .semantics { testTag = "lots_list" },
                            gridCells = GridCells.Adaptive(50.dp)
                        ) {
                            items(
                                itemId = { lot -> lot.id.toLong() },
                                items = lotsList
                            ) { lot ->
                                Column {
                                    Box(
                                        modifier =
                                            (
                                                // when lot is not checked, set clickable modifier with action
                                                if (lot.isChecked) GlanceModifier
                                                else GlanceModifier
                                                    .clickable(
                                                        onClick = actionRunCallback<CheckLotAction>(
                                                            actionParametersOf(CheckLotAction.lotIdKey to lot.id)
                                                        )
                                                    )
                                            )
                                            .size(40.dp)
                                            .background(
                                                colorProvider =
                                                    if (!lot.isChecked) GlanceTheme.colors.primary
                                                    else GlanceTheme.colors.surface
                                            )
                                            .cornerRadius(radius = 10.dp)
                                            .semantics { testTag = "lot_${lot.id}" },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        // check is lot checked
                                        if (lot.isChecked) {
                                            // Lot icon
                                            Image(
                                                provider =
                                                    ImageProvider(
                                                        resId =
                                                            if (lot.isMarked) R.drawable.outline_check_24 // marked
                                                            else R.drawable.baseline_clear_24 // normal
                                                    ),
                                                contentDescription = "Checked lot icon.",
                                                colorFilter =
                                                    ColorFilter.tint(
                                                        colorProvider =
                                                            if (lot.isMarked) GlanceTheme.colors.primary // marked
                                                            else GlanceTheme.colors.onSurface // normal
                                                    ),
                                                modifier = GlanceModifier.semantics { testTag = "lot_icon_${lot.id}" }
                                            )
                                        }
                                    }

                                    Spacer(modifier = GlanceModifier.height(5.dp))
                                }
                            }
                        }
                    } else {
                        // 'No data' caption
                        Text(
                            text = "No lots casted.",
                            style = TextStyle(
                                color = GlanceTheme.colors.onSurface,
                                fontWeight = FontWeight.Medium
                            ),
                            modifier = GlanceModifier.semantics { testTag = "no_data_caption" }
                        )
                    }
                }
                RandomizingState.RUNNING -> RandomizingView(description = "casting lots...")
            }
        },
        rightContent = {
            VerticalNumberPicker(
                title = "marked",
                currentNumber = markedLotsCount,
                onIncreaseNumber = actionRunCallback<ChangeMarkedLotsCountAction>(
                    actionParametersOf(ChangeMarkedLotsCountAction.numberChangeTypeKey to NumberChangeType.INCREASE.name)
                ),
                onDecreaseNumber = actionRunCallback<ChangeMarkedLotsCountAction>(
                    actionParametersOf(ChangeMarkedLotsCountAction.numberChangeTypeKey to NumberChangeType.DECREASE.name)
                )
            )
        },
        bottomContent = {
            CircleIconButton(
                imageProvider = ImageProvider(resId = R.drawable.outline_check_24),
                contentDescription = "Show all marked lots icon button.",
                onClick = actionRunCallback<ShowMarkedLotsAction>(),
                backgroundColor = GlanceTheme.colors.primary,
                contentColor = GlanceTheme.colors.onPrimary,
                modifier = GlanceModifier
                    .size(40.dp)
                    .semantics { testTag = "show_all_marked_lots_button" }
            )

            Spacer(modifier = GlanceModifier.defaultWeight())

            Button(
                text = "Cast",
                style = TextStyle(fontSize = 13.sp),
                onClick = actionRunCallback<CastLotsAction>(),
                modifier = GlanceModifier.semantics { testTag = "cast_lots_button" }
            )
        }
    )
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 300, heightDp = 250)
@Composable
private fun CastLotsScreenPreview() {
    CastLotsScreen(
        lotsCount = 5,
        markedLotsCount = 2,
        lotsList = listOf(
            Lot(id = 0),
            Lot(id = 1),
            Lot(id = 2),
            Lot(id = 3),
            Lot(id = 4),
        ),
        randomizingState = RandomizingState.RUNNING
    )
}