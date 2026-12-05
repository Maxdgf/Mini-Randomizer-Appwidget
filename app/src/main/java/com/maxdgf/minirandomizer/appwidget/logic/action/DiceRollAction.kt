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
        val diceMode = parameters[diceModeKey] ?: return
        val widgetId = GlanceAppWidgetManager(context).getAppWidgetId(glanceId)

        val workRequest = OneTimeWorkRequest.Builder(DiceRollWorker::class)
            .setInputData(
                Data.Builder()
                    .putString("dice_roll_mode", diceMode)
                    .putInt("glance_appwidget_id_int", widgetId)
                    .build()
            )
            .build()

        WorkManager.getInstance(context)
            .enqueueUniqueWork("dice_roll_work_$widgetId", ExistingWorkPolicy.KEEP, workRequest)
    }
}