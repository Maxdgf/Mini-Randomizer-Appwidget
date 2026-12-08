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

class ChangeLotsCountAction : ActionCallback {
    companion object {
        private const val MIN_LOTS_COUNT = 2
        private const val MAX_LOTS_COUNT = 100

        val numberChangeTypeKey = ActionParameters.Key<String>("number_change_type")
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val numberChangeType = parseEnumByNameOrNull<NumberChangeType>(parameters[numberChangeTypeKey]) ?: return

        // flag indicating whether the widget can be updated
        var isUpdated = true

        updateAppWidgetState(context, glanceId) { preferences ->
            val lotsCount = preferences[CastLotsScreen.lotsCount] ?: MIN_LOTS_COUNT // lots count
            val markedLotsCount = preferences[CastLotsScreen.markedLots] ?: 1 // marked lots count

           when (numberChangeType) {
                NumberChangeType.INCREASE ->
                    if (lotsCount < MAX_LOTS_COUNT)
                        preferences[CastLotsScreen.lotsCount] = lotsCount + 1
                    else isUpdated = false
                NumberChangeType.DECREASE ->
                    if (lotsCount > MIN_LOTS_COUNT && lotsCount > markedLotsCount)
                        preferences[CastLotsScreen.lotsCount] = lotsCount - 1
                    else isUpdated = false
            }
        }

        if (isUpdated)
            MiniRandomizerWidget().update(context, glanceId) // update Glance appwidget
    }
}