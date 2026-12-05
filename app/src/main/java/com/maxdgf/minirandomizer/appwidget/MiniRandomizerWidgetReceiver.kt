package com.maxdgf.minirandomizer.appwidget

import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget

class MiniRandomizerWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget
        get() = MiniRandomizerWidget() // provide mini randomizer appwidget
}