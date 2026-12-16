package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState

import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget
import com.maxdgf.minirandomizer.appwidget.state.data.RangeNumberType
import com.maxdgf.minirandomizer.appwidget.state.event.NumberChangeType
import com.maxdgf.minirandomizer.appwidget.parseEnumByNameOrNull
import com.maxdgf.minirandomizer.appwidget.state.RandomNumberScreen.currentEndNumber
import com.maxdgf.minirandomizer.appwidget.state.RandomNumberScreen.currentStartNumber
import com.maxdgf.minirandomizer.appwidget.state.RandomNumberScreen.setEndNumber
import com.maxdgf.minirandomizer.appwidget.state.RandomNumberScreen.setStartNumber


class ChangeNumberAction : ActionCallback {
    companion object {
        private const val MAX_NUMBER = 1_000_000

        val numberChangeTypeKey = ActionParameters.Key<String>("number_change_type")
        val rangeNumberTypeKey = ActionParameters.Key<String>("range_number_type")
    }

    /** Returns number from preference by type.
     * @param type number type
     * @see com.maxdgf.minirandomizer.appwidget.state.data.RangeNumberType */
    private fun Preferences.getNumberByType(type: RangeNumberType): Int = when (type) {
        RangeNumberType.START -> this.currentStartNumber
        RangeNumberType.END -> this.currentEndNumber
    }

    /** Sets number to preference by type.
     * @param type number type
     * @param number number value */
    private fun MutablePreferences.setNumberByType(type: RangeNumberType, number: Int) = when (type) {
        RangeNumberType.START -> this.setStartNumber(number)
        RangeNumberType.END -> this.setEndNumber(number)
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val numberChangeState = parseEnumByNameOrNull<NumberChangeType>(parameters[numberChangeTypeKey]) ?: return
        val rangeNumberType = parseEnumByNameOrNull<RangeNumberType>(parameters[rangeNumberTypeKey]) ?: return

        // flag indicating whether the widget can be updated
        var isUpdated = true

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            // get current number from preference
            val number = preferences.getNumberByType(rangeNumberType)

            // increase or decrease number in preference
            when (numberChangeState) {
                NumberChangeType.INCREASE ->
                    if (number < MAX_NUMBER)
                        preferences.setNumberByType(rangeNumberType, number + 1)
                    else isUpdated = false
                NumberChangeType.DECREASE ->
                    if (number > 0)
                        preferences.setNumberByType(rangeNumberType, number - 1)
                    else isUpdated = false
            }
        }

        if (isUpdated)
            MiniRandomizerWidget().update(context, glanceId) // update Glance appwidget
    }
}