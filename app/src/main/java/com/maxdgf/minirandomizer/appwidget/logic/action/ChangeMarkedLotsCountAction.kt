package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState
import com.maxdgf.minirandomizer.appwidget.Lots

import com.maxdgf.minirandomizer.appwidget.parseEnumByNameOrNull
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.lotsCount
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.markedLotsCount
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.setMarkedLotsCount
import com.maxdgf.minirandomizer.appwidget.state.event.NumberChangeType
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget


class ChangeMarkedLotsCountAction : ActionCallback {
    companion object {
        private const val MAX_MARKED_LOTS_COUNT = 10
        val numberChangeTypeKey = ActionParameters.Key<String>("number_change_type")
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val numberChangeType = parseEnumByNameOrNull<NumberChangeType>(parameters[numberChangeTypeKey]) ?: return

        // flag indicating whether the widget can be updated
        var isUpdated = true

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            val lotsCount = preferences.lotsCount // lots count
            val markedLotsCount = preferences.markedLotsCount // marked lots count

            // increase or decrease marked lots count
            when (numberChangeType) {
                NumberChangeType.INCREASE ->
                    if (markedLotsCount < MAX_MARKED_LOTS_COUNT && markedLotsCount < lotsCount)
                        preferences.setMarkedLotsCount(markedLotsCount + 1)
                    else isUpdated = false
                NumberChangeType.DECREASE ->
                    if (markedLotsCount > Lots.MIN_MARKED_COUNT)
                        preferences.setMarkedLotsCount(markedLotsCount - 1)
                    else isUpdated = false
            }
        }

        if (isUpdated)
            MiniRandomizerWidget().update(context, glanceId) // update Glance appwidget
    }
}