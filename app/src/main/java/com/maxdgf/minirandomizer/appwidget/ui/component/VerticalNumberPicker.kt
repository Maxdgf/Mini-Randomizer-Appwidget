package com.maxdgf.minirandomizer.appwidget.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.ImageProvider
import androidx.glance.action.Action
import androidx.glance.appwidget.components.CircleIconButton
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.size
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import com.maxdgf.minirandomizer.R

/** Creates a vertical number picker.
 *
 * @param title text of picker's title
 * @param currentNumber current picked number
 * @param onIncreaseNumber increase number action
 * @param onDecreaseNumber decrease number action */
@Composable
fun VerticalNumberPicker(
    title: String,
    currentNumber: Int,
    onIncreaseNumber: Action,
    onDecreaseNumber: Action
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        // Title
        Text(
            text = title,
            maxLines = 1,
            style = TextStyle(
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = GlanceTheme.colors.onSurface
            ),
            modifier = GlanceModifier.semantics { testTag = "${title}_number_picker" }
        )

        // Increase button
        CircleIconButton(
            imageProvider = ImageProvider(resId = R.drawable.baseline_keyboard_arrow_up_24),
            contentDescription = "Increase number icon button",
            onClick = onIncreaseNumber,
            modifier = GlanceModifier
                .size(35.dp)
                .semantics { testTag = "increase_number_button" },
            backgroundColor = GlanceTheme.colors.surface
        )

        // Current number view
        Text(
            text = currentNumber.toString(),
            style = TextStyle(
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = GlanceTheme.colors.onSurface
            ),
            maxLines = 1,
            modifier = GlanceModifier.semantics { testTag = "current_number" }
        )

        // Decrease button
        CircleIconButton(
            imageProvider = ImageProvider(resId = R.drawable.outline_keyboard_arrow_down_24),
            contentDescription = "Decrease number icon button",
            onClick = onDecreaseNumber,
            modifier = GlanceModifier
                .size(35.dp)
                .semantics { testTag = "decrease_number_button" },
            backgroundColor = GlanceTheme.colors.surface
        )
    }
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 45, heightDp = 100)
@Composable
private fun VerticalNumberPickerPreview() {
    val stubAction = object : Action {}
    VerticalNumberPicker(
        title = "Number",
        currentNumber = 18,
        onIncreaseNumber = stubAction,
        onDecreaseNumber = stubAction
    )
}