package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.action.ActionCallback
import androidx.work.WorkManager

import com.maxdgf.minirandomizer.appwidget.Work
import com.maxdgf.minirandomizer.appwidget.logic.InputData
import com.maxdgf.minirandomizer.appwidget.logic.work.DiceRollWorker


class DiceRollAction : ActionCallback {
    companion object {
        val diceModeKey = ActionParameters.Key<String>("dice_mode")
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val diceMode = parameters[diceModeKey] ?: return // current name of dice roll mode
        val widgetId = GlanceAppWidgetManager(context).getAppWidgetId(glanceId) // id int from Glance id

        // launch dice roll work
        WorkManager.getInstance(context)
            .enqueueUniqueOneTimeWork(
                Work.DICE_ROLL_WORK_NAME + widgetId, DiceRollWorker::class,
                Pair(InputData.DICE_ROLL_MODE_KEY, diceMode),
                Pair(InputData.APPWIDGET_ID_KEY, widgetId)
            )
    }
}