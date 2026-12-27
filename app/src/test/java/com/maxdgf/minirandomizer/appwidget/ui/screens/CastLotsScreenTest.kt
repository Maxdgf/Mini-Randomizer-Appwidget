package com.maxdgf.minirandomizer.appwidget.ui.screens

import androidx.glance.action.actionParametersOf
import androidx.glance.appwidget.testing.unit.assertHasRunCallbackClickAction
import androidx.glance.appwidget.testing.unit.runGlanceAppWidgetUnitTest
import androidx.glance.testing.unit.assertHasContentDescription
import androidx.glance.testing.unit.assertHasNoClickAction
import androidx.glance.testing.unit.assertHasText
import androidx.glance.testing.unit.hasTestTag
import com.maxdgf.minirandomizer.appwidget.logic.action.CastLotsAction
import com.maxdgf.minirandomizer.appwidget.logic.action.CheckLotAction
import com.maxdgf.minirandomizer.appwidget.logic.action.ShowMarkedLotsAction
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.state.model.Lot
import com.maxdgf.minirandomizer.appwidget.ui.screen.CastLotsScreen
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

private const val LOTS_COUNT = 15

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
class CastLotsScreenTest {
    @Test
    fun test_castLotsScreen_in_IDLE_state_with_checked_lot() = runGlanceAppWidgetUnitTest {
        // create lots list
        // check and mark lot by 0 index
        val lotsList = List(LOTS_COUNT) { index ->
            Lot(id = index, isChecked = index == 0, isMarked = index == 0)
        }

        provideComposable {
            CastLotsScreen(
                lotsCount = LOTS_COUNT,
                markedLotsCount = 3,
                lotsList = lotsList,
                randomizingState = RandomizingState.IDLE
            )
        }

        onNode(hasTestTag("lots_list"))
            .assertExists()


        // check lot item
        onNode(hasTestTag("lot_0"))
            .assertExists()
            .assertHasNoClickAction()

        onNode(hasTestTag("lot_icon_0"))
            .assertExists()
            .assertHasContentDescription("Checked lot icon.")


        onNode(hasTestTag("show_all_marked_lots_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ShowMarkedLotsAction>()

        onNode(hasTestTag("cast_lots_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<CastLotsAction>()
    }

    @Test
    fun test_castLotsScreen_in_IDLE_state_with_unchecked_lot() = runGlanceAppWidgetUnitTest {
        // create lots list
        // check and mark lot by 0 index
        val lotsList = List(LOTS_COUNT) { index ->
            Lot(id = index, isChecked = false, isMarked = index == 0)
        }

        provideComposable {
            CastLotsScreen(
                lotsCount = LOTS_COUNT,
                markedLotsCount = 3,
                lotsList = lotsList,
                randomizingState = RandomizingState.IDLE
            )
        }

        onNode(hasTestTag("lots_list"))
            .assertExists()


        // check lot item
        onNode(hasTestTag("lot_0"))
            .assertExists()
            .assertHasRunCallbackClickAction<CheckLotAction>(actionParametersOf(CheckLotAction.lotIdKey to 0))

        onNode(hasTestTag("lot_icon_0"))
            .assertDoesNotExist()


        onNode(hasTestTag("show_all_marked_lots_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ShowMarkedLotsAction>()

        onNode(hasTestTag("cast_lots_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<CastLotsAction>()
    }

    @Test
    fun test_castLotsScreen_in_IDLE_state_with_null_list() = runGlanceAppWidgetUnitTest {
        provideComposable {
            CastLotsScreen(
                lotsCount = LOTS_COUNT,
                markedLotsCount = 3,
                lotsList = null,
                randomizingState = RandomizingState.IDLE
            )
        }

        onNode(hasTestTag("lots_list"))
            .assertDoesNotExist()

        onNode(hasTestTag("no_data_caption"))
            .assertExists()
            .assertHasText("No lots casted.")

        onNode(hasTestTag("show_all_marked_lots_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ShowMarkedLotsAction>()

        onNode(hasTestTag("cast_lots_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<CastLotsAction>()
    }

    @Test
    fun test_castLotsScreen_in_RUNNING_state() = runGlanceAppWidgetUnitTest {
        // create lots list
        // check and mark lot by 0 index
        val lotsList = List(LOTS_COUNT) { index -> Lot(id = index) }

        provideComposable {
            CastLotsScreen(
                lotsCount = LOTS_COUNT,
                markedLotsCount = 3,
                lotsList = lotsList,
                randomizingState = RandomizingState.RUNNING
            )
        }

        onNode(hasTestTag("(casting lots...)_randomizing_view"))
            .assertExists()

        onNode(hasTestTag("show_all_marked_lots_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ShowMarkedLotsAction>()

        onNode(hasTestTag("cast_lots_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<CastLotsAction>()
    }
}