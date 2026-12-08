package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState

import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget
import com.maxdgf.minirandomizer.appwidget.state.RandomNumberScreen


class GenerateRandomNumberAction : ActionCallback {
    companion object {
        val startNumberKey = ActionParameters.Key<Int>("start_number")
        val endNumberKey = ActionParameters.Key<Int>("end_number")
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val startNumber = parameters[startNumberKey] ?: return
        val endNumber = parameters[endNumberKey] ?: return

        // check start and end numbers of range
        if (startNumber == 0 && endNumber == 0)
            return

        // generate random number from range
        val randomNumber = when {
            startNumber > endNumber -> (endNumber..startNumber).random() // reverse range if end number more than start
            startNumber < endNumber -> (startNumber..endNumber).random()
            else -> startNumber
        }

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            preferences[RandomNumberScreen.lastGeneratedNumber] = randomNumber // set random number
        }
        MiniRandomizerWidget().update(context, glanceId) // update Glance appwidget
    }
}