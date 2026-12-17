package com.maxdgf.minirandomizer.appwidget.ui.screen


import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.Button
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.actionParametersOf
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.layout.width
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextAlign
import androidx.glance.text.TextStyle

import com.maxdgf.minirandomizer.appwidget.ui.component.VerticalNumberPicker
import com.maxdgf.minirandomizer.appwidget.logic.action.ChangeNumberAction
import com.maxdgf.minirandomizer.appwidget.logic.action.GenerateRandomNumberAction
import com.maxdgf.minirandomizer.appwidget.state.event.NumberChangeType
import com.maxdgf.minirandomizer.appwidget.state.data.RangeNumberType
import com.maxdgf.minirandomizer.appwidget.ui.layout.ScreenActionCascade


/** Creates random number generation screen.
 *
 * @param lastGeneratedRandomNumber last generated random number by user
 * @param startNumber start number in range
 * @param endNumber end number in range */
@Composable
fun RandomNumberScreen(
    lastGeneratedRandomNumber: Int,
    startNumber: Int,
    endNumber: Int
) {
    ScreenActionCascade(
        titleText = "random number",
        leftContent = {
            VerticalNumberPicker(
                // Number picker for start number of generation range
                title = "from",
                currentNumber = startNumber,
                onIncreaseNumber = actionRunCallback<ChangeNumberAction>(
                    actionParametersOf(
                        ChangeNumberAction.numberChangeTypeKey to NumberChangeType.INCREASE.name,
                        ChangeNumberAction.rangeNumberTypeKey to RangeNumberType.START.name
                    )
                ),
                onDecreaseNumber = actionRunCallback<ChangeNumberAction>(
                    actionParametersOf(
                        ChangeNumberAction.numberChangeTypeKey to NumberChangeType.DECREASE.name,
                        ChangeNumberAction.rangeNumberTypeKey to RangeNumberType.START.name
                    )
                )
            )
        },
        centerContent = {
            // Generated random number
            Text(
                text = lastGeneratedRandomNumber.toString(),
                modifier = GlanceModifier
                    .width(50.dp)
                    .semantics { testTag = "last_generated_number" },
                style = TextStyle(
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = GlanceTheme.colors.onSurface
                ),
                maxLines = 1
            )
        },
        rightContent = {
            // Number picker for end number of generation range
            VerticalNumberPicker(
                title = "to",
                currentNumber = endNumber,
                onIncreaseNumber = actionRunCallback<ChangeNumberAction>(
                    actionParametersOf(
                        ChangeNumberAction.numberChangeTypeKey to NumberChangeType.INCREASE.name,
                        ChangeNumberAction.rangeNumberTypeKey to RangeNumberType.END.name
                    )
                ),
                onDecreaseNumber = actionRunCallback<ChangeNumberAction>(
                    actionParametersOf(
                        ChangeNumberAction.numberChangeTypeKey to NumberChangeType.DECREASE.name,
                        ChangeNumberAction.rangeNumberTypeKey to RangeNumberType.END.name
                    )
                )
            )
        },
        bottomContent = {
            // Random number generation button
            Button(
                text = "Generate",
                style = TextStyle(fontSize = 13.sp),
                onClick = actionRunCallback<GenerateRandomNumberAction>(
                    actionParametersOf(
                        GenerateRandomNumberAction.startNumberKey to startNumber,
                        GenerateRandomNumberAction.endNumberKey to endNumber
                    )
                ),
                modifier = GlanceModifier.semantics { testTag = "generate_random_number_button" }
            )
        }
    )
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 300, heightDp = 250)
@Composable
private fun RandomNumberScreenPreview() {
    RandomNumberScreen(
        lastGeneratedRandomNumber = 1,
        startNumber = 0,
        endNumber = 15
    )
}