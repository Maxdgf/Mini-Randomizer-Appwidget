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
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.components.CircleIconButton
import androidx.glance.appwidget.lazy.GridCells
import androidx.glance.appwidget.lazy.LazyVerticalGrid
import androidx.glance.appwidget.lazy.itemsIndexed
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle

import com.maxdgf.minirandomizer.R
import com.maxdgf.minirandomizer.appwidget.ui.component.VerticalNumberPicker
import com.maxdgf.minirandomizer.appwidget.state.event.NumberChangeType
import com.maxdgf.minirandomizer.appwidget.logic.action.ChangeDiceCountAction
import com.maxdgf.minirandomizer.appwidget.logic.action.ChangeDiceModeAction
import com.maxdgf.minirandomizer.appwidget.logic.action.DiceRollAction
import com.maxdgf.minirandomizer.appwidget.state.data.DiceRollMode
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.ui.configuration.Orientation
import com.maxdgf.minirandomizer.appwidget.ui.component.DividerLine
import com.maxdgf.minirandomizer.appwidget.ui.component.RandomizingView
import com.maxdgf.minirandomizer.appwidget.ui.layout.ScreenActionCascade


/** Returns specific dice drawable resource id by points count.
 * @param points current points count
 * @return drawable resource id. */
private fun getDiceDrawableByPoints(points: Int): Int = when (points) {
    1 -> R.drawable.dice_first_face // 1st face
    2 -> R.drawable.dice_second_face // 2nd face
    3 -> R.drawable.dice_third_face // 3rd face
    4 -> R.drawable.dice_fourth_face // 4th face
    5 -> R.drawable.dice_fifth_face // 5th face
    6 -> R.drawable.dice_sixth_face // 6th face
    else -> R.drawable.dice_first_face // 1st face(default)
}

/** Creates dice roll screen.
 *
 * @param diceRollMode dice roll mode
 * @param dicePoints count of points on dice(in `SINGLE` dice roll mode)
 * @param diceCount count of dices(in `MULTIPLE` dice roll mode)
 * @param dicePointsSum sum of all points on dices(in `MULTIPLE` dice roll mode)
 * @param dicesPointsList list of all rolled dice points(in `MULTIPLE` dice roll mode)
 * @param randomizingState current state of randomization */
@Composable
fun DiceRollScreen(
    diceRollMode: DiceRollMode,
    dicePoints: Int,
    diceCount: Int,
    dicePointsSum: Int?,
    dicesPointsList: List<Int>?,
    randomizingState: RandomizingState
) {
    ScreenActionCascade(
        titleText = "dice roll",
        leftContent = null,
        centerContent = {
            when (diceRollMode) {
                DiceRollMode.MULTIPLE -> {
                    Row(modifier = GlanceModifier.fillMaxSize()) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            // Dices count picker
                            VerticalNumberPicker(
                                title = "count",
                                currentNumber = diceCount,
                                onIncreaseNumber = actionRunCallback<ChangeDiceCountAction>(
                                    actionParametersOf(ChangeDiceCountAction.numberChangeTypeKey to NumberChangeType.INCREASE.name)
                                ),
                                onDecreaseNumber = actionRunCallback<ChangeDiceCountAction>(
                                    actionParametersOf(ChangeDiceCountAction.numberChangeTypeKey to NumberChangeType.DECREASE.name)
                                )
                            )

                            // All dices points sum view
                            dicePointsSum?.let { sum ->
                                Text(
                                    text = "sum",
                                    maxLines = 1,
                                    style = TextStyle(
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 12.sp,
                                        color = GlanceTheme.colors.onSurface
                                    )
                                )

                                Text(
                                    text = sum.toString(),
                                    maxLines = 1,
                                    style = TextStyle(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        color = GlanceTheme.colors.onSurface
                                    ),
                                    modifier = GlanceModifier.semantics { testTag = "dices_points_sum" }
                                )
                            }
                        }

                        DividerLine(orientation = Orientation.VERTICAL)

                        Box(
                            modifier = GlanceModifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            when (randomizingState) {
                                RandomizingState.IDLE -> {
                                    // check rolled dices points list
                                    if (dicesPointsList != null) {
                                        // Rolled dices list
                                        LazyVerticalGrid(
                                            modifier = GlanceModifier
                                                .fillMaxSize()
                                                .semantics { testTag = "dices_list" },
                                            gridCells = GridCells.Adaptive(50.dp)
                                        ) {
                                            itemsIndexed(
                                                itemId = { index, points -> (index + points).toLong() },
                                                items = dicesPointsList
                                            ) { _, points ->
                                                Image(
                                                    provider = ImageProvider(
                                                        resId = getDiceDrawableByPoints(points)
                                                    ),
                                                    contentDescription = "Dice icon with $points points.",
                                                    modifier = GlanceModifier.size(30.dp),
                                                    colorFilter = ColorFilter.tint(GlanceTheme.colors.onSurface)
                                                )
                                            }
                                        }
                                    } else {
                                        // 'No data' caption
                                        Text(
                                            text = "No dice threw yet.",
                                            style = TextStyle(
                                                color = GlanceTheme.colors.onSurface,
                                                fontWeight = FontWeight.Medium
                                            ),
                                            modifier = GlanceModifier.semantics { testTag = "no_dice_threw_caption" }
                                        )
                                    }
                                }
                                RandomizingState.RUNNING -> RandomizingView(description = "rolling dices...")
                            }
                        }
                    }
                }

                DiceRollMode.SINGLE -> {
                    when (randomizingState) {
                        RandomizingState.IDLE -> {
                            // Rolled dice view
                            Image(
                                provider = ImageProvider(
                                    resId = getDiceDrawableByPoints(
                                        dicePoints
                                    )
                                ),
                                contentDescription = "Dice with $dicePoints points icon",
                                modifier = GlanceModifier
                                    .size(120.dp)
                                    .semantics { testTag = "dice_icon" },
                                colorFilter = ColorFilter.tint(GlanceTheme.colors.onSurface)
                            )
                        }

                        RandomizingState.RUNNING -> RandomizingView(description = "rolling dice...")
                    }
                }
            }
        },
        rightContent = null,
        bottomContent = {
            CircleIconButton(
                imageProvider = ImageProvider(resId = R.drawable.dice_fifth_face),
                contentDescription = "Single dice mode icon button",
                onClick = actionRunCallback<ChangeDiceModeAction>(
                    actionParametersOf(ChangeDiceModeAction.diceModeKey to DiceRollMode.SINGLE.name)
                ),
                contentColor = GlanceTheme.colors.onPrimary,
                backgroundColor =
                    if (diceRollMode == DiceRollMode.SINGLE) GlanceTheme.colors.primary
                    else GlanceTheme.colors.secondary,
                modifier = GlanceModifier
                    .size(40.dp)
                    .semantics { testTag = "single_dice_mode_button" }
            )

            Spacer(modifier = GlanceModifier.width(10.dp))

            // Switch to multiple dices roll mode button
            CircleIconButton(
                imageProvider = ImageProvider(resId = R.drawable.multiple_dices_mode),
                contentDescription = "Multiple dices mode icon button",
                onClick = actionRunCallback<ChangeDiceModeAction>(
                    actionParametersOf(ChangeDiceModeAction.diceModeKey to DiceRollMode.MULTIPLE.name)
                ),
                contentColor = GlanceTheme.colors.onPrimary,
                backgroundColor =
                    if (diceRollMode == DiceRollMode.MULTIPLE) GlanceTheme.colors.primary
                    else GlanceTheme.colors.secondary,
                modifier = GlanceModifier
                    .size(40.dp)
                    .semantics { testTag = "multiple_dices_mode_button" }
            )

            Spacer(modifier = GlanceModifier.defaultWeight())

            // Switch to single dice roll mode button
            Button(
                text = "Throw",
                style = TextStyle(fontSize = 13.sp),
                onClick = when (diceRollMode) {
                    DiceRollMode.MULTIPLE ->
                        actionRunCallback<DiceRollAction>(actionParametersOf(DiceRollAction.diceModeKey to DiceRollMode.MULTIPLE.name))
                    DiceRollMode.SINGLE ->
                        actionRunCallback<DiceRollAction>(actionParametersOf(DiceRollAction.diceModeKey to DiceRollMode.SINGLE.name))
                },
                modifier = GlanceModifier.semantics { testTag = "throw_dices_button" }
            )
        }
    )
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 300, heightDp = 250)
@Composable
private fun SingleDiceRollScreenIdlePreview() {
    DiceRollScreen(
        diceRollMode = DiceRollMode.SINGLE,
        dicePoints = 5,
        diceCount = 0,
        dicePointsSum = 0,
        dicesPointsList = null,
        randomizingState = RandomizingState.IDLE
    )
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 300, heightDp = 250)
@Composable
private fun SingleDiceRollScreenRunningPreview() {
    DiceRollScreen(
        diceRollMode = DiceRollMode.SINGLE,
        dicePoints = 5,
        diceCount = 0,
        dicePointsSum = 0,
        dicesPointsList = null,
        randomizingState = RandomizingState.RUNNING
    )
}