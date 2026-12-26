package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState

import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.lotsList
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.setLotsList
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget


class CheckLotAction : ActionCallback {
    companion object {
        val lotIdKey = ActionParameters.Key<Int>("lot_id")
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val lotId = parameters[lotIdKey] ?: return

        // flag indicating whether the widget can be updated
        var isUpdated = true

        // update appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            val lotsList = preferences.lotsList?.toMutableList() // get lots string from preferences

            // check is lots string exists or is this lot already checked
            if (lotsList == null || lotsList[lotId].isChecked) {
                isUpdated = false
                return@updateAppWidgetState
            }

            lotsList[lotId] = lotsList[lotId].copy(isChecked = true) // check lot

            preferences.setLotsList(lotsList) // encode updated lots list to string and save
        }

        if (isUpdated)
            MiniRandomizerWidget().update(context, glanceId) // update Glance appwidget
    }
}