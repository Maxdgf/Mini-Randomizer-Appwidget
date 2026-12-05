package com.maxdgf.minirandomizer.appwidget.ui.layout

import androidx.compose.runtime.Composable
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.testing.unit.runGlanceAppWidgetUnitTest
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import androidx.glance.testing.unit.assertHasText
import androidx.glance.testing.unit.hasTestTag
import androidx.glance.text.Text
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
class ScreenActionCascadeLayoutTest {
    @Test
    fun test_screenActionCascade_layout() = runGlanceAppWidgetUnitTest {
        provideComposable {
            ScreenActionCascade(
                titleText = "some screen",
                leftContent = { Text(text = "left content") },
                centerContent = { Text(text = "center content") },
                rightContent = { Text(text = "right content") },
                bottomContent = { Text(text = "bottom content") }
            )
        }

        onNode(hasTestTag("title_text"))
            .assertHasText("some screen")

        onNode(hasTestTag("left_content"))
            .assertExists()

        onNode(hasTestTag("center_content"))
            .assertExists()

        onNode(hasTestTag("right_content"))
            .assertExists()

        onNode(hasTestTag("bottom_content"))
            .assertExists()
    }

    @Test
    fun test_screenActionCascade_layout_without_left_bar_content() = runGlanceAppWidgetUnitTest {
        provideComposable {
            ScreenActionCascade(
                titleText = "some screen",
                leftContent = null,
                centerContent = { Text(text = "center content") },
                rightContent = { Text(text = "right content") },
                bottomContent = { Text(text = "bottom content") }
            )
        }

        onNode(hasTestTag("title_text"))
            .assertHasText("some screen")

        onNode(hasTestTag("left_content"))
            .assertDoesNotExist()

        onNode(hasTestTag("center_content"))
            .assertExists()

        onNode(hasTestTag("right_content"))
            .assertExists()

        onNode(hasTestTag("bottom_content"))
            .assertExists()
    }

    @Test
    fun test_screenActionCascade_layout_without_right_bar_content() = runGlanceAppWidgetUnitTest {
        provideComposable {
            ScreenActionCascade(
                titleText = "some screen",
                leftContent = { Text(text = "left content") },
                centerContent = { Text(text = "center content") },
                rightContent = null,
                bottomContent = { Text(text = "bottom content") }
            )
        }

        onNode(hasTestTag("title_text"))
            .assertHasText("some screen")

        onNode(hasTestTag("left_content"))
            .assertExists()

        onNode(hasTestTag("center_content"))
            .assertExists()

        onNode(hasTestTag("right_content"))
            .assertDoesNotExist()

        onNode(hasTestTag("bottom_content"))
            .assertExists()
    }

    @Test
    fun test_screenActionCascade_layout_without_left_and_right_bar_content() = runGlanceAppWidgetUnitTest {
        provideComposable {
            ScreenActionCascade(
                titleText = "some screen",
                leftContent = null,
                centerContent = { Text(text = "center content") },
                rightContent = null,
                bottomContent = { Text(text = "bottom content") }
            )
        }

        onNode(hasTestTag("title_text"))
            .assertHasText("some screen")

        onNode(hasTestTag("left_content"))
            .assertDoesNotExist()

        onNode(hasTestTag("center_content"))
            .assertExists()

        onNode(hasTestTag("right_content"))
            .assertDoesNotExist()

        onNode(hasTestTag("bottom_content"))
            .assertExists()
    }
}