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

class ShowMarkedLotsAction : ActionCallback {
    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        // flag indicating whether appwidget can be updated
        var isUpdated = true

        // update appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            val lotsString = preferences[CastLotsScreen.lotsResult]
            val isMarkedLotsAlreadyShowed = preferences[CastLotsScreen.isMarkedLotsAlreadyShowed] ?: false

            // check lots string or is marked lots already showed
            if (lotsString == null || isMarkedLotsAlreadyShowed) {
                isUpdated = false
                return@updateAppWidgetState
            }

            val json = Json // get Json instance

            val lotsList = json.decodeFromString<List<Lot>>(lotsString) // decode string to lots list
            val checkedLotsList = lotsList.map { lot -> lot.copy(isChecked = true) } // check all lots in list

            preferences[CastLotsScreen.lotsResult] = json.encodeToString(checkedLotsList) // encode lots list to string and save
            preferences[CastLotsScreen.isMarkedLotsAlreadyShowed] = true // set flag to true
        }

        if (isUpdated)
            MiniRandomizerWidget().update(context, glanceId) // update appwidget
    }
}