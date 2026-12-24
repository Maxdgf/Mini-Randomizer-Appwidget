package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState

import com.maxdgf.minirandomizer.appwidget.parseEnumByNameOrNull
import com.maxdgf.minirandomizer.appwidget.state.Common.currentScreen
import com.maxdgf.minirandomizer.appwidget.state.Common.setScreen
import com.maxdgf.minirandomizer.appwidget.state.data.Screen
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget


class NavigateToScreenAction : ActionCallback {
    companion object {
        val destinationScreenKey = ActionParameters.Key<String>("destination_screen")
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val destinationScreen =
            parseEnumByNameOrNull<Screen>(parameters[destinationScreenKey]) ?: return // destination screen's name

        // flag indicating whether the widget can be updated
        var isUpdated = true

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            if (destinationScreen != preferences.currentScreen)
                preferences.setScreen(destinationScreen)
            else isUpdated = false
        }

        if (isUpdated)
            MiniRandomizerWidget().update(context, glanceId) // update Glance appwidget
    }
}