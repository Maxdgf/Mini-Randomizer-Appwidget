package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState

import com.maxdgf.minirandomizer.appwidget.Dices
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget
import com.maxdgf.minirandomizer.appwidget.state.event.NumberChangeType
import com.maxdgf.minirandomizer.appwidget.parseEnumByNameOrNull
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.diceCount
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.setDiceCount


class ChangeDiceCountAction : ActionCallback {
    companion object {
        private const val MAX_COUNT = 40
        val numberChangeTypeKey = ActionParameters.Key<String>("number_change_type")
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val numberChangeType = parseEnumByNameOrNull<NumberChangeType>(parameters[numberChangeTypeKey]) ?: return

        // flag indicating whether the widget can be updated
        var isUpdated = true

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            val count = preferences.diceCount // dices count

            // increase or decrease dices count
            when (numberChangeType) {
                NumberChangeType.INCREASE ->
                    if (count < MAX_COUNT) preferences.setDiceCount(count + 1) else isUpdated = false
                NumberChangeType.DECREASE ->
                    if (count > Dices.MIN_COUNT) preferences.setDiceCount(count - 1) else isUpdated = false
            }
        }

        if (isUpdated)
            MiniRandomizerWidget().update(context, glanceId) // update Glance appwidget
    }
}