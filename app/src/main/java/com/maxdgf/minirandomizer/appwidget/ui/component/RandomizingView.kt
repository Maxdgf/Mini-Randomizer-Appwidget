package com.maxdgf.minirandomizer.appwidget.ui.component

import androidx.compose.runtime.Composable
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.CircularProgressIndicator
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle

@Composable
fun RandomizingView(description: String) {
    Column(
        modifier = GlanceModifier.semantics { testTag = "($description)_randomizing_view" },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator(
            modifier = GlanceModifier.semantics { testTag = "progressbar" },
            color = GlanceTheme.colors.primary
        )

        Text(
            text = description,
            style = TextStyle(
                color = GlanceTheme.colors.onSurface,
                fontWeight = FontWeight.Medium
            ),
            modifier = GlanceModifier.semantics { testTag = "description_text" }
        )
    }
}