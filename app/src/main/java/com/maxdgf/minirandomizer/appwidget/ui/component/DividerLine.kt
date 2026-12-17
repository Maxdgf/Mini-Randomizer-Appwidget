package com.maxdgf.minirandomizer.appwidget.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.cornerRadius
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.width
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import com.maxdgf.minirandomizer.appwidget.ui.configuration.Orientation

/** Creates colored divider line(vertical or horizontal).
 * @param orientation divider line's orientation
 * @see com.maxdgf.minirandomizer.appwidget.ui.configuration.Orientation */
@Composable
fun DividerLine(orientation: Orientation) {
    // Spacers modifier by orientation
    val spacerGlanceModifier = when (orientation) {
        Orientation.HORIZONTAL -> GlanceModifier.height(2.dp) // for horizontal
        Orientation.VERTICAL -> GlanceModifier.width(2.dp) // for vertical
    }

    // Left/Top spacer
    Spacer(modifier = spacerGlanceModifier)

    // Divider line with primary color
    Box(
        modifier =
            (
                when (orientation) {
                    Orientation.HORIZONTAL ->
                        GlanceModifier
                            .fillMaxWidth()
                            .height(1.dp)
                    Orientation.VERTICAL ->
                        GlanceModifier
                            .fillMaxHeight()
                            .width(1.dp)
                }
            )
            .semantics { testTag = "divider_line_${orientation.name}" }
            .background(colorProvider = GlanceTheme.colors.primary)
            .cornerRadius(1.dp)
    ) {}

    // Right/Bottom spacer
    Spacer(modifier = spacerGlanceModifier)
}


@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 200, heightDp = 200)
@Composable
private fun HorizontalDividerPreview() {
    Box(
        modifier = GlanceModifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) { DividerLine(orientation = Orientation.HORIZONTAL) }
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 200, heightDp = 200)
@Composable
private fun VerticalDividerPreview() {
    Box(
        modifier = GlanceModifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) { DividerLine(orientation = Orientation.VERTICAL) }
}