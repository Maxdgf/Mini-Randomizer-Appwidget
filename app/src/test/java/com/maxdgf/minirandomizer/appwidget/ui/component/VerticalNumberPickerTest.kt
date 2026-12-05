package com.maxdgf.minirandomizer.appwidget.ui.component

import androidx.glance.action.actionParametersOf
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.testing.unit.assertHasRunCallbackClickAction
import androidx.glance.appwidget.testing.unit.runGlanceAppWidgetUnitTest
import androidx.glance.testing.unit.assertHasText
import androidx.glance.testing.unit.hasTestTag
import com.maxdgf.minirandomizer.appwidget.logic.action.ChangeNumberAction
import com.maxdgf.minirandomizer.appwidget.state.data.RangeNumberType
import com.maxdgf.minirandomizer.appwidget.state.event.NumberChangeType
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

private const val PICKER_TITLE = "start number"

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
class VerticalNumberPickerTest {
    @Test
    fun testVerticalNumberPicker() = runGlanceAppWidgetUnitTest {
        val increaseButtonActionParameters = actionParametersOf(
            ChangeNumberAction.numberChangeTypeKey to NumberChangeType.INCREASE.name,
            ChangeNumberAction.rangeNumberTypeKey to RangeNumberType.START.name
        )
        val decreaseButtonActionParameters = actionParametersOf(
            ChangeNumberAction.numberChangeTypeKey to NumberChangeType.DECREASE.name,
            ChangeNumberAction.rangeNumberTypeKey to RangeNumberType.START.name
        )

        provideComposable {
            VerticalNumberPicker(
                title = PICKER_TITLE,
                currentNumber = 10,
                onIncreaseNumber = actionRunCallback<ChangeNumberAction>(increaseButtonActionParameters),
                onDecreaseNumber = actionRunCallback<ChangeNumberAction>(decreaseButtonActionParameters)
            )
        }

        onNode(hasTestTag("${PICKER_TITLE}_number_picker"))
            .assertHasText(PICKER_TITLE)

        onNode(hasTestTag("increase_number_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ChangeNumberAction>(increaseButtonActionParameters)

        onNode(hasTestTag("current_number"))
            .assertHasText("10")

        onNode(hasTestTag("decrease_number_button"))
            .assertExists()
            .assertHasRunCallbackClickAction<ChangeNumberAction>(decreaseButtonActionParameters)
    }
}