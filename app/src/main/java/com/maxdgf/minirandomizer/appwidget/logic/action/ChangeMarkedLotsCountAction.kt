package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState

import com.maxdgf.minirandomizer.appwidget.parseEnumByNameOrNull
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen
import com.maxdgf.minirandomizer.appwidget.state.event.NumberChangeType
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget


class ChangeMarkedLotsCountAction : ActionCallback {
    companion object {
        private const val MIN_MARKED_LOTS_COUNT = 1
        private const val MAX_MARKED_LOTS_COUNT = 10

        val numberChangeTypeKey = ActionParameters.Key<String>("number_change_type")
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val numberChangeType = parseEnumByNameOrNull<NumberChangeType>(parameters[numberChangeTypeKey]) ?: return

        // flag indicating whether the widget can be updated
        var isUpdated = true

        updateAppWidgetState(context, glanceId) { preferences ->
            val lotsCount = preferences[CastLotsScreen.lotsCount] ?: 2 // lots count
            val markedLotsCount = preferences[CastLotsScreen.markedLots] ?: MIN_MARKED_LOTS_COUNT // marked lots count

            // increase or decrease marked lots count
            when (numberChangeType) {
                NumberChangeType.INCREASE ->
                    if (markedLotsCount < MAX_MARKED_LOTS_COUNT && markedLotsCount < lotsCount)
                        preferences[CastLotsScreen.markedLots] = markedLotsCount + 1
                    else isUpdated = false
                NumberChangeType.DECREASE ->
                    if (markedLotsCount > MIN_MARKED_LOTS_COUNT)
                        preferences[CastLotsScreen.markedLots] = markedLotsCount - 1
                    else isUpdated = false
            }
        }

        if (isUpdated)
            MiniRandomizerWidget().update(context, glanceId) // update Glance appwidget
    }
}