package com.maxdgf.minirandomizer.appwidget.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.cornerRadius
import androidx.glance.background
import androidx.glance.layout.Box
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.width
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import com.maxdgf.minirandomizer.appwidget.ui.configuration.Orientation

@Composable
fun DividerLine(orientation: Orientation) {
    val spacerGlanceModifier = when (orientation) {
        Orientation.HORIZONTAL -> GlanceModifier.height(2.dp)
        Orientation.VERTICAL -> GlanceModifier.width(2.dp)
    }

    Spacer(modifier = spacerGlanceModifier)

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

    Spacer(modifier = spacerGlanceModifier)
}