package com.maxdgf.minirandomizer.appwidget.logic.action

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen
import com.maxdgf.minirandomizer.appwidget.state.model.Lot
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget
import kotlinx.serialization.json.Json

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
            val lotsString = preferences[CastLotsScreen.lotsResult] // get lots string from preferences

            // check is lots string exists
            if (lotsString == null) {
                isUpdated = false
                return@updateAppWidgetState
            }

            val json = Json // get Json instance
            val lotsList = json.decodeFromString<MutableList<Lot>>(lotsString) // decode lots string to list

            // check is this lot already checked
            if (lotsList[lotId].isChecked) {
                isUpdated = false
                return@updateAppWidgetState
            }

            lotsList[lotId] = lotsList[lotId].copy(isChecked = true) // check lot

            preferences[CastLotsScreen.lotsResult] = json.encodeToString(lotsList) // encode updated lots list to string and save
        }

        if (isUpdated)
            MiniRandomizerWidget().update(context, glanceId) // update Glance appwidget
    }
}