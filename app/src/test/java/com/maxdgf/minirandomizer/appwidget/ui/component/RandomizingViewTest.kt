package com.maxdgf.minirandomizer.appwidget.ui.component

import androidx.glance.appwidget.testing.unit.runGlanceAppWidgetUnitTest
import androidx.glance.testing.unit.assertHasText
import androidx.glance.testing.unit.hasTestTag
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

private const val DESCRIPTION_TEXT = "some description..."

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
class RandomizingViewTest {
    @Test
    fun testRandomizingView() = runGlanceAppWidgetUnitTest {
        provideComposable {
            RandomizingView(description = DESCRIPTION_TEXT)
        }

        onNode(hasTestTag("progressbar"))
            .assertExists()

        onNode(hasTestTag("description_text"))
            .assertHasText(DESCRIPTION_TEXT)
    }
}