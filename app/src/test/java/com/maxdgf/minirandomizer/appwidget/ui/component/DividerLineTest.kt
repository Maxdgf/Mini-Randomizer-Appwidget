package com.maxdgf.minirandomizer.appwidget.ui.component

import androidx.glance.appwidget.testing.unit.runGlanceAppWidgetUnitTest
import androidx.glance.testing.unit.hasTestTag
import com.maxdgf.minirandomizer.appwidget.ui.configuration.Orientation
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.intArrayOf

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
class DividerLineTest {
    @Test
    fun test_is_dividerLine_vertical() = runGlanceAppWidgetUnitTest {
        provideComposable {
            DividerLine(orientation = Orientation.VERTICAL)
        }

        onNode(hasTestTag("divider_line_VERTICAL"))
            .assertExists()
    }

    @Test
    fun test_is_dividerLine_horizontal() = runGlanceAppWidgetUnitTest {
        provideComposable {
            DividerLine(orientation = Orientation.HORIZONTAL)
        }

        onNode(hasTestTag("divider_line_HORIZONTAL"))
            .assertExists()
    }
}