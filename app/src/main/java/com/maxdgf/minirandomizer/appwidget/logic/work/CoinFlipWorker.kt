package com.maxdgf.minirandomizer.appwidget.logic.work

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.maxdgf.minirandomizer.appwidget.state.CoinScreen
import com.maxdgf.minirandomizer.appwidget.state.data.CoinSide
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class CoinFlipWorker(
    private val context: Context,
    private val params: WorkerParameters
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        // get glance appwidget id int from input data
        val widgetId = params.inputData.getInt("glance_appwidget_id_int", -1)

        // check is widget id int exists
        if (widgetId == -1)
            return Result.failure()

        val miniRandomizerWidget = MiniRandomizerWidget()
        val glanceId = GlanceAppWidgetManager(context).getGlanceIdBy(widgetId)

        updateAppWidgetState(context, glanceId) { preferences ->
            preferences[CoinScreen.coinRandomizingState] = RandomizingState.RUNNING.name
        }
        miniRandomizerWidget.update(context, glanceId)

        delay((1_000..4_500).random().milliseconds)

        updateAppWidgetState(context, glanceId) { preferences ->
            val coinSide = CoinSide.entries.random()
            preferences[CoinScreen.coinSide] = coinSide.name
            preferences[CoinScreen.coinRandomizingState] = RandomizingState.IDLE.name
        }
        miniRandomizerWidget.update(context, glanceId)

        return Result.success()
    }
}