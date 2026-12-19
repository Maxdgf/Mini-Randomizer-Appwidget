package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.action.ActionCallback
import androidx.work.WorkManager

import com.maxdgf.minirandomizer.appwidget.Work
import com.maxdgf.minirandomizer.appwidget.logic.InputData
import com.maxdgf.minirandomizer.appwidget.logic.work.CastLotsWorker


class CastLotsAction : ActionCallback {
    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val widgetId = GlanceAppWidgetManager(context).getAppWidgetId(glanceId) // id int from Glance id

        // launch cast lots work
        WorkManager.getInstance(context)
            .enqueueUniqueOneTimeWork(Work.CAST_LOTS_WORK_NAME + widgetId, CastLotsWorker::class, Pair(InputData.APPWIDGET_ID_KEY, widgetId))
    }
}