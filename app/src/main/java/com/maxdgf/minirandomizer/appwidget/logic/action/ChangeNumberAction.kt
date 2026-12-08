package com.maxdgf.minirandomizer.appwidget.logic.action

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget
import com.maxdgf.minirandomizer.appwidget.state.RandomNumberScreen
import com.maxdgf.minirandomizer.appwidget.state.data.RangeNumberType
import com.maxdgf.minirandomizer.appwidget.state.event.NumberChangeType
import com.maxdgf.minirandomizer.appwidget.parseEnumByNameOrNull

class ChangeNumberAction : ActionCallback {
    companion object {
        private const val MAX_NUMBER = 1_000_000

        val numberChangeTypeKey = ActionParameters.Key<String>("number_change_type")
        val rangeNumberTypeKey = ActionParameters.Key<String>("range_number_type")
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val numberChangeState = parseEnumByNameOrNull<NumberChangeType>(parameters[numberChangeTypeKey]) ?: return
        val rangeNumberType = parseEnumByNameOrNull<RangeNumberType>(parameters[rangeNumberTypeKey]) ?: return

        // destination preference to store value
        val numberPreferenceKey = when (rangeNumberType) {
            RangeNumberType.START -> RandomNumberScreen.currentStartNumber
            RangeNumberType.END -> RandomNumberScreen.currentEndNumber
        }

        // flag indicating whether the widget can be updated
        var isUpdated = true

        updateAppWidgetState(context, glanceId) { preferences ->
            // get current number from preference
            val number = preferences[numberPreferenceKey] ?: 0

            // increase or decrease number in preference
            when (numberChangeState) {
                NumberChangeType.INCREASE ->
                    if (number < MAX_NUMBER) preferences[numberPreferenceKey] = number + 1 else isUpdated = false
                NumberChangeType.DECREASE ->
                    if (number > 0) preferences[numberPreferenceKey] = number - 1 else isUpdated = false
            }
        }

        if (isUpdated)
            MiniRandomizerWidget().update(context, glanceId) // update Glance appwidget
    }
}