package com.maxdgf.minirandomizer.appwidget.ui.screens

import androidx.glance.action.actionParametersOf
import androidx.glance.appwidget.testing.unit.assertHasRunCallbackClickAction
import androidx.glance.appwidget.testing.unit.runGlanceAppWidgetUnitTest
import androidx.glance.testing.unit.assertHasText
import androidx.glance.testing.unit.hasTestTag
import com.maxdgf.minirandomizer.appwidget.logic.action.GenerateRandomNumberAction
import com.maxdgf.minirandomizer.appwidget.ui.screen.RandomNumberScreen
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
class RandomNumberScreenTest {
    @Test
    fun test_randomNumberScreen() = runGlanceAppWidgetUnitTest {
        provideComposable {
            RandomNumberScreen(
                lastGeneratedRandomNumber = 30,
                startNumber = 10,
                endNumber = 35
            )
        }

        onNode(hasTestTag("from_number_picker"))
            .assertExists()

        onNode(hasTestTag("last_generated_number"))
            .assertHasText("30")

        onNode(hasTestTag("to_number_picker"))
            .assertExists()

        onNode(hasTestTag("generate_random_number_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<GenerateRandomNumberAction>(
                actionParametersOf(
                    GenerateRandomNumberAction.startNumberKey to 10,
                    GenerateRandomNumberAction.endNumberKey to 35
                )
            )
    }
}