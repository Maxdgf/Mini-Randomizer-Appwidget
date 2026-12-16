package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState

import com.maxdgf.minirandomizer.appwidget.state.Common.setScreen
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget


class NavigateToScreenAction : ActionCallback {
    companion object {
        val destinationScreenKey = ActionParameters.Key<String>("destination_screen")
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val destinationScreen = parameters[destinationScreenKey] ?: return // destination screen's name

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            preferences.setScreen(destinationScreen)
        }
        MiniRandomizerWidget().update(context, glanceId) // update Glance appwidget
    }
}