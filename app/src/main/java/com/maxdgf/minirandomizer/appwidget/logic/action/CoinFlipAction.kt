package com.maxdgf.minirandomizer.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.action.ActionCallback
import androidx.work.WorkManager

import com.maxdgf.minirandomizer.appwidget.Work
import com.maxdgf.minirandomizer.appwidget.logic.InputData
import com.maxdgf.minirandomizer.appwidget.logic.work.CoinFlipWorker


class CoinFlipAction : ActionCallback {
    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val widgetId = GlanceAppWidgetManager(context).getAppWidgetId(glanceId) // get id int from Glance id

        // launch coin flip work
        WorkManager.getInstance(context)
            .enqueueUniqueOneTimeWork(Work.COIN_FLIP_WORK_NAME + widgetId, CoinFlipWorker::class, Pair(InputData.APPWIDGET_ID_KEY, widgetId))
    }
}