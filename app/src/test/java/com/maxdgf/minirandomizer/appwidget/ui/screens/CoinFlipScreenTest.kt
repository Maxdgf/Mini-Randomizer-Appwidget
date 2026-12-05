package com.maxdgf.minirandomizer.appwidget.ui.screens

import androidx.glance.appwidget.testing.unit.assertHasRunCallbackClickAction
import androidx.glance.appwidget.testing.unit.runGlanceAppWidgetUnitTest
import androidx.glance.testing.unit.assertHasContentDescription
import androidx.glance.testing.unit.hasTestTag
import com.maxdgf.minirandomizer.appwidget.logic.action.CoinFlipAction
import com.maxdgf.minirandomizer.appwidget.state.data.CoinSide
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.ui.screen.CoinScreen
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
class CoinFlipScreenTest {
    @Test
    fun test_coinFlipScreen_in_RUNNING_state() = runGlanceAppWidgetUnitTest {
        provideComposable {
            CoinScreen(
                coinSide = CoinSide.FRONT,
                randomizingState = RandomizingState.RUNNING
            )
        }

        onNode(hasTestTag("(flipping coin...)_randomizing_view"))
            .assertExists()

        onNode(hasTestTag("coin_flip_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<CoinFlipAction>()
    }

    @Test
    fun test_coinFlipScreen_in_IDLE_state() = runGlanceAppWidgetUnitTest {
        provideComposable {
            CoinScreen(
                coinSide = CoinSide.BACK,
                randomizingState = RandomizingState.IDLE
            )
        }

        onNode(hasTestTag("coin_icon"))
            .assertExists()
            .assertHasContentDescription("Coin icon.")

        onNode(hasTestTag("coin_flip_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<CoinFlipAction>()
    }
}