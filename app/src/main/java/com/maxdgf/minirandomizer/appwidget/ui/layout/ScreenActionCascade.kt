package com.maxdgf.minirandomizer.appwidget.ui.layout


import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.cornerRadius
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.ColumnScope
import androidx.glance.layout.Row
import androidx.glance.layout.RowScope
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextAlign
import androidx.glance.text.TextStyle

import com.maxdgf.minirandomizer.appwidget.ui.component.DividerLine
import com.maxdgf.minirandomizer.appwidget.ui.configuration.Orientation


/** Creates a base screen cascade with action bars.
 *
 * @param titleText text of screen title
 * @param leftContent composable content of left action bar(optional)
 * @param centerContent composable content of center frame
 * @param rightContent composable content of right action bar(optional)
 * @param bottomContent composable content of bottom action bar */
@Composable
fun ScreenActionCascade(
    titleText: String,
    leftContent: @Composable (ColumnScope.() -> Unit)?,
    centerContent: @Composable () -> Unit,
    rightContent: @Composable (ColumnScope.() -> Unit)?,
    bottomContent: @Composable RowScope.() -> Unit
) {
    Column(modifier = GlanceModifier.fillMaxSize()) {
        Row(
            modifier = GlanceModifier
                .fillMaxWidth()
                .defaultWeight()
        ) {
            // Left composable content
            if (leftContent != null) {
                Column(
                    modifier = GlanceModifier.semantics { testTag = "left_content" },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) { leftContent() }

                DividerLine(orientation = Orientation.VERTICAL)
            }

            // Center composable content
            Column(
                modifier = GlanceModifier
                    .defaultWeight()
                    .fillMaxHeight()
            ) {
                // Title with text
                Text(
                    text = titleText,
                    maxLines = 1,
                    style = TextStyle(
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center,
                        color = GlanceTheme.colors.onPrimary
                    ),
                    modifier = GlanceModifier
                        .fillMaxWidth()
                        .padding(all = 1.dp)
                        .cornerRadius(10.dp)
                        .background(GlanceTheme.colors.primary)
                        .semantics { testTag = "title_text" }
                )

                Spacer(modifier = GlanceModifier.height(2.dp))

                // Main center content
                Box(
                    modifier = GlanceModifier
                        .defaultWeight()
                        .fillMaxWidth()
                        .semantics { testTag = "center_content" },
                    contentAlignment = Alignment.Center
                ) { centerContent() }
            }

            // Right composable content
            if (rightContent != null) {
                DividerLine(orientation = Orientation.VERTICAL)

                Column(
                    modifier = GlanceModifier.semantics { testTag = "right_content" },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) { rightContent() }
            }
        }

        DividerLine(orientation = Orientation.HORIZONTAL)

        // Bottom composable content
        Row(
            modifier = GlanceModifier
                .fillMaxWidth()
                .semantics { testTag = "bottom_content" },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalAlignment = Alignment.CenterVertically
        ) { bottomContent() }
    }
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 250, heightDp = 250)
@Composable
private fun FullScreenActionCascadePreview() {
    ScreenActionCascade(
        titleText = "Some screen",
        leftContent = { Text(text = "left") },
        centerContent = { Text(text = "center") },
        rightContent = { Text(text = "right") },
        bottomContent = { Text(text = "bottom") }
    )
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 250, heightDp = 250)
@Composable
private fun ScreenActionCascadeWithoutLeftBarPreview() {
    ScreenActionCascade(
        titleText = "Some screen",
        leftContent = null,
        centerContent = { Text(text = "center") },
        rightContent = { Text(text = "right") },
        bottomContent = { Text(text = "bottom") }
    )
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 250, heightDp = 250)
@Composable
private fun ScreenActionCascadeWithoutRightBarPreview() {
    ScreenActionCascade(
        titleText = "Some screen",
        leftContent = { Text(text = "left") },
        centerContent = { Text(text = "center") },
        rightContent = null,
        bottomContent = { Text(text = "bottom") }
    )
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 250, heightDp = 250)
@Composable
private fun ScreenActionCascadeWithoutBothBarsPreview() {
    ScreenActionCascade(
        titleText = "Some screen",
        leftContent = null,
        centerContent = { Text(text = "center") },
        rightContent = null,
        bottomContent = { Text(text = "bottom") }
    )
}