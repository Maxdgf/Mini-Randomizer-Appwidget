package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState

import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget
import com.maxdgf.minirandomizer.appwidget.state.data.DiceRollMode
import com.maxdgf.minirandomizer.appwidget.parseEnumByNameOrNull
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.setDiceRollMode


class ChangeDiceModeAction : ActionCallback {
    companion object {
        val diceModeKey = ActionParameters.Key<String>("dice_mode")
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val diceRollMode = parseEnumByNameOrNull<DiceRollMode>(parameters[diceModeKey]) ?: return // current name of dice roll mode

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            preferences.setDiceRollMode(diceRollMode) // set name of dice roll mode
        }
        MiniRandomizerWidget().update(context, glanceId) // update Glance appwidget
    }
}