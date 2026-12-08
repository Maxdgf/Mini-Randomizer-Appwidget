package com.maxdgf.minirandomizer.appwidget.logic.work

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.state.model.Lot
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json
import kotlin.time.Duration.Companion.milliseconds


class CastLotsWorker(
    private val context: Context,
    private val params: WorkerParameters
) : CoroutineWorker(context, params) {
    /** Generates lots list with marked lots.
     *
     * @param count all lots count
     * @param markedCount marked lots count
     *
     * @return lots list. */
    private fun generateLotsList(count: Int, markedCount: Int): List<Lot> {
        // generate a random list of marked lots indices
        val markedLotsIndices =
            (0..<count)
                .shuffled()
                .take(markedCount)
                .sorted()

        val list = mutableListOf<Lot>()
        var pointer = 0 // index pointer of the random list of marked lots indices

        for (i in 0..<count) {
            if (i == markedLotsIndices[pointer]) {
                if (pointer < markedLotsIndices.size - 1)
                    pointer++ // move index pointer

                // add marked lot
                list.add(
                    Lot(
                        id = i,
                        isMarked = true
                    )
                )
            } else list.add(Lot(id = i)) // add lot
        }

        return list
    }

    /** Generates lots list with marked lots, saves to appwidget preferences and updates appwidget.
     * @param glanceId Glance appwidget id */
    private suspend fun MiniRandomizerWidget.castLots(glanceId: GlanceId) {
        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            preferences[CastLotsScreen.isMarkedLotsAlreadyShowed] = false // reset flag

            val lotsCount = preferences[CastLotsScreen.lotsCount] ?: 2 // lots count
            val markedLotsCount = preferences[CastLotsScreen.markedLots] ?: 1 // marked lots count

            // generate lots list
            val lotsList = if (lotsCount == markedLotsCount) {
                List(lotsCount) { index ->
                    Lot(
                        id = index,
                        isMarked = true
                    )
                }
            } else generateLotsList(lotsCount, markedLotsCount)

            preferences[CastLotsScreen.lotsResult] = Json.encodeToString(lotsList) // encode lots list to string
            preferences[CastLotsScreen.lotsRandomizingState] = RandomizingState.IDLE.name // set randomizing state to idle
        }
        this.update(context, glanceId) // update Glance appwidget
    }

    override suspend fun doWork(): Result {
        val widgetId = params.inputData.getInt("glance_appwidget_id_int", -1) // appwidget id int from data

        // check is widget id int exists
        if (widgetId == -1)
            return Result.failure()

        val miniRandomizerWidget = MiniRandomizerWidget() // initialize appwidget object
        val glanceId = GlanceAppWidgetManager(context).getGlanceIdBy(widgetId) // widget's Glance id by id int

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            preferences[CastLotsScreen.lotsRandomizingState] = RandomizingState.RUNNING.name // set randomizing state to running
        }
        miniRandomizerWidget.update(context, glanceId) // update Glance appwidget

        delay((1_000..2_500).random().milliseconds) // random delay between 1 and 2,5 seconds

        miniRandomizerWidget.castLots(glanceId) // cast lots

        return Result.success()
    }
}