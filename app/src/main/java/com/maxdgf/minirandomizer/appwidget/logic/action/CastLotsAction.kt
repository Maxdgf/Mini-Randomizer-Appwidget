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

import com.maxdgf.minirandomizer.appwidget.logic.work.CastLotsWorker


class CastLotsAction : ActionCallback {
    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val widgetId = GlanceAppWidgetManager(context).getAppWidgetId(glanceId) // id int from Glance id

        // build one time work request
        val workRequest = OneTimeWorkRequest.Builder(CastLotsWorker::class)
            .setInputData(
                Data.Builder()
                    .putInt("glance_appwidget_id_int", widgetId) // put appwidget id int
                    .build()
            )
            .build()

        // enqueue work with unique name
        WorkManager.getInstance(context)
            .enqueueUniqueWork("cast_lots_work_$widgetId", ExistingWorkPolicy.KEEP, workRequest)
    }
}