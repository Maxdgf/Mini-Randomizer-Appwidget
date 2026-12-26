package com.maxdgf.minirandomizer.appwidget.logic.work


import android.content.Context

import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

import kotlinx.coroutines.delay

import kotlin.time.Duration.Companion.milliseconds

import com.maxdgf.minirandomizer.appwidget.logic.InputData
import com.maxdgf.minirandomizer.appwidget.state.CoinScreen.setCoinRandomizingState
import com.maxdgf.minirandomizer.appwidget.state.CoinScreen.setCoinSide
import com.maxdgf.minirandomizer.appwidget.state.data.CoinSide
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget


class CoinFlipWorker(
    private val context: Context,
    private val params: WorkerParameters
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val widgetId = params.inputData.getInt(InputData.APPWIDGET_ID_KEY, -1) // glance appwidget id int from data

        // check is widget id int exists
        if (widgetId == -1)
            return Result.failure()

        val miniRandomizerWidget = MiniRandomizerWidget() // initialize appwidget object
        val glanceId = GlanceAppWidgetManager(context).getGlanceIdBy(widgetId) // get Glance id from Glance id int

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            preferences.setCoinRandomizingState(RandomizingState.RUNNING) // set randomizing state to running
        }
        miniRandomizerWidget.update(context, glanceId) // update Glance appwidget

        delay((1_000..4_500).random().milliseconds) // random delay between 1 and 4,5 seconds

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            preferences.run {
                setCoinSide(CoinSide.entries.random()) // set coin side
                setCoinRandomizingState(RandomizingState.IDLE) // set randomizing state to idle
            }
        }
        miniRandomizerWidget.update(context, glanceId) // update Glance appwidget

        return Result.success()
    }
}