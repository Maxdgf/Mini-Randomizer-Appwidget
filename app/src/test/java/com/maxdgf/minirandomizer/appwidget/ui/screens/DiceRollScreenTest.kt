package com.maxdgf.minirandomizer.appwidget.ui.screens

import androidx.glance.action.actionParametersOf
import androidx.glance.appwidget.testing.unit.assertHasRunCallbackClickAction
import androidx.glance.appwidget.testing.unit.runGlanceAppWidgetUnitTest
import androidx.glance.testing.unit.assertHasContentDescription
import androidx.glance.testing.unit.hasTestTag
import com.maxdgf.minirandomizer.appwidget.logic.action.ChangeDiceModeAction
import com.maxdgf.minirandomizer.appwidget.logic.action.DiceRollAction
import com.maxdgf.minirandomizer.appwidget.state.data.DiceRollMode
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.ui.screen.DiceRollScreen
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
class DiceRollScreenTest {
    @Test
    fun test_diceRollScreen_with_multipleDices_mode_with_null_dices_data_in_IDLE_state() = runGlanceAppWidgetUnitTest {
        provideComposable {
            DiceRollScreen(
                diceRollMode = DiceRollMode.MULTIPLE,
                dicePoints = 1,
                diceCount = 0,
                dicePointsSum = null,
                dicesPointsList = null,
                randomizingState = RandomizingState.IDLE
            )
        }

        onNode(hasTestTag("dices_points_sum"))
            .assertDoesNotExist()

        onNode(hasTestTag("dices_list"))
            .assertDoesNotExist()

        onNode(hasTestTag("no_dice_threw_caption"))
            .assertExists()

        // check action buttons
        onNode(hasTestTag("single_dice_mode_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ChangeDiceModeAction>(
                actionParametersOf(ChangeDiceModeAction.diceModeKey to DiceRollMode.SINGLE.name)
            )

        onNode(hasTestTag("multiple_dices_mode_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ChangeDiceModeAction>(
                actionParametersOf(ChangeDiceModeAction.diceModeKey to DiceRollMode.MULTIPLE.name)
            )

        onNode(hasTestTag("throw_dices_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<DiceRollAction>(
                actionParametersOf(DiceRollAction.diceModeKey to DiceRollMode.MULTIPLE.name)
            )
    }

    @Test
    fun test_diceRollScreen_with_multipleDices_mode_with_dices_data_in_IDLE_state() = runGlanceAppWidgetUnitTest {
        provideComposable {
            DiceRollScreen(
                diceRollMode = DiceRollMode.MULTIPLE,
                dicePoints = 1,
                diceCount = 20,
                dicePointsSum = 54,
                dicesPointsList = emptyList(),
                randomizingState = RandomizingState.IDLE
            )
        }

        onNode(hasTestTag("dices_points_sum"))
            .assertExists()

        onNode(hasTestTag("dices_list"))
            .assertExists()

        onNode(hasTestTag("no_dice_threw_caption"))
            .assertDoesNotExist()

        // check action buttons
        onNode(hasTestTag("single_dice_mode_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ChangeDiceModeAction>(
                actionParametersOf(ChangeDiceModeAction.diceModeKey to DiceRollMode.SINGLE.name)
            )

        onNode(hasTestTag("multiple_dices_mode_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ChangeDiceModeAction>(
                actionParametersOf(ChangeDiceModeAction.diceModeKey to DiceRollMode.MULTIPLE.name)
            )

        onNode(hasTestTag("throw_dices_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<DiceRollAction>(
                actionParametersOf(DiceRollAction.diceModeKey to DiceRollMode.MULTIPLE.name)
            )
    }

    @Test
    fun test_diceRollScreen_with_multipleDices_mode_with_dices_data_in_RUNNING_state() = runGlanceAppWidgetUnitTest {
        provideComposable {
            DiceRollScreen(
                diceRollMode = DiceRollMode.MULTIPLE,
                dicePoints = 1,
                diceCount = 20,
                dicePointsSum = null,
                dicesPointsList = null,
                randomizingState = RandomizingState.RUNNING
            )
        }

        onNode(hasTestTag("(rolling dices...)_randomizing_view"))
            .assertExists()

        // check action buttons
        onNode(hasTestTag("single_dice_mode_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ChangeDiceModeAction>(
                actionParametersOf(ChangeDiceModeAction.diceModeKey to DiceRollMode.SINGLE.name)
            )

        onNode(hasTestTag("multiple_dices_mode_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ChangeDiceModeAction>(
                actionParametersOf(ChangeDiceModeAction.diceModeKey to DiceRollMode.MULTIPLE.name)
            )

        onNode(hasTestTag("throw_dices_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<DiceRollAction>(
                actionParametersOf(DiceRollAction.diceModeKey to DiceRollMode.MULTIPLE.name)
            )
    }

    @Test
    fun test_diceRollScreen_with_singleDice_mode_in_IDLE_state() = runGlanceAppWidgetUnitTest {
        provideComposable {
            DiceRollScreen(
                diceRollMode = DiceRollMode.SINGLE,
                dicePoints = 3,
                diceCount = 20,
                dicePointsSum = null,
                dicesPointsList = null,
                randomizingState = RandomizingState.IDLE
            )
        }

        onNode(hasTestTag("dice_icon"))
            .assertExists()
            .assertHasContentDescription("Dice with 3 points icon")

        // check action buttons
        onNode(hasTestTag("single_dice_mode_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ChangeDiceModeAction>(
                actionParametersOf(ChangeDiceModeAction.diceModeKey to DiceRollMode.SINGLE.name)
            )

        onNode(hasTestTag("multiple_dices_mode_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ChangeDiceModeAction>(
                actionParametersOf(ChangeDiceModeAction.diceModeKey to DiceRollMode.MULTIPLE.name)
            )

        onNode(hasTestTag("throw_dices_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<DiceRollAction>(
                actionParametersOf(DiceRollAction.diceModeKey to DiceRollMode.SINGLE.name)
            )
    }

    @Test
    fun test_diceRollScreen_with_singleDice_mode_in_RUNNING_state() = runGlanceAppWidgetUnitTest {
        provideComposable {
            DiceRollScreen(
                diceRollMode = DiceRollMode.SINGLE,
                dicePoints = 1,
                diceCount = 20,
                dicePointsSum = null,
                dicesPointsList = null,
                randomizingState = RandomizingState.RUNNING
            )
        }

        onNode(hasTestTag("(rolling dice...)_randomizing_view"))
            .assertExists()

        // check action buttons
        onNode(hasTestTag("single_dice_mode_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ChangeDiceModeAction>(
                actionParametersOf(ChangeDiceModeAction.diceModeKey to DiceRollMode.SINGLE.name)
            )

        onNode(hasTestTag("multiple_dices_mode_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ChangeDiceModeAction>(
                actionParametersOf(ChangeDiceModeAction.diceModeKey to DiceRollMode.MULTIPLE.name)
            )

        onNode(hasTestTag("throw_dices_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<DiceRollAction>(
                actionParametersOf(DiceRollAction.diceModeKey to DiceRollMode.SINGLE.name)
            )
    }
}