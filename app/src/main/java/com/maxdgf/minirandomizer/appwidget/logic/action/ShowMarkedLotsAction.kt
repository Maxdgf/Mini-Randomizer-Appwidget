package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState

import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.isMarkedLotsAlreadyShowed
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.lotsList
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.setIsMarkedLotsAlreadyShowed
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.setLotsList
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget


class ShowMarkedLotsAction : ActionCallback {
    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        // flag indicating whether appwidget can be updated
        var isUpdated = true

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            val lotsList = preferences.lotsList
            val isMarkedLotsAlreadyShowed = preferences.isMarkedLotsAlreadyShowed

            // check lots string or is marked lots already showed
            if (lotsList == null || isMarkedLotsAlreadyShowed) {
                isUpdated = false
                return@updateAppWidgetState
            }

            val checkedLotsList = lotsList.map { lot -> lot.copy(isChecked = true) } // check all lots in list

            preferences.run {
                setLotsList(checkedLotsList) // encode lots list to string and save
                setIsMarkedLotsAlreadyShowed(true) // set flag to true
            }
        }

        if (isUpdated)
            MiniRandomizerWidget().update(context, glanceId) // update appwidget
    }
}