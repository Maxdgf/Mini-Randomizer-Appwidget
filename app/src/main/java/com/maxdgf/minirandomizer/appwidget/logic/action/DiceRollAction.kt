package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.action.ActionCallback
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager

import com.maxdgf.minirandomizer.appwidget.logic.work.DiceRollWorker


class DiceRollAction : ActionCallback {
    companion object {
        val diceModeKey = ActionParameters.Key<String>("dice_mode")
    }

    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val diceMode = parameters[diceModeKey] ?: return // current name of dice roll mode
        val widgetId = GlanceAppWidgetManager(context).getAppWidgetId(glanceId) // id int from Glance id

        // build one time work request
        val workRequest = OneTimeWorkRequest.Builder(DiceRollWorker::class)
            .setInputData(
                Data.Builder()
                    .putString("dice_roll_mode", diceMode) // put dice roll mode
                    .putInt("glance_appwidget_id_int", widgetId) // put appwidget id int
                    .build()
            )
            .build()

        // enqueue work with unique name
        WorkManager.getInstance(context)
            .enqueueUniqueWork("dice_roll_work_$widgetId", ExistingWorkPolicy.KEEP, workRequest)
    }
}