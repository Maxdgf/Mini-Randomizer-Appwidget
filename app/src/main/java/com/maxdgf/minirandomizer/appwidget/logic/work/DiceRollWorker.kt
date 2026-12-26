package com.maxdgf.minirandomizer.appwidget.logic.work


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

import kotlinx.coroutines.delay

import kotlin.time.Duration.Companion.milliseconds

import com.maxdgf.minirandomizer.appwidget.Dices
import com.maxdgf.minirandomizer.appwidget.logic.InputData
import com.maxdgf.minirandomizer.appwidget.state.data.DiceRollMode
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.parseEnumByNameOrNull
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.diceCount
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.setDice
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.setDiceRandomizingState
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.setDiceResult
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.setPointsSum
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget


class DiceRollWorker(
    private val context: Context,
    private val params: WorkerParameters
) : CoroutineWorker(context, params) {
    private companion object {
        const val MAX_DICE_POINTS = 6
    }

    /** Throws multiple dices and saves sum of points count per dice to preferences.
     * @param glanceId Glance appwidget id */
    private suspend fun MiniRandomizerWidget.throwMultipleDices(glanceId: GlanceId) {
        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            val dicesCount = preferences.diceCount // dices count

            var pointsSum = 0 // sum of the all dices points

            // generate string with dices points
            val dicesPointsString = buildString {
                for (i in 1..dicesCount) {
                    val randomPoints = (Dices.MIN_POINTS..MAX_DICE_POINTS).random() // generate random points count of dice
                    append(randomPoints) // append points count

                    pointsSum += randomPoints // increase sum
                }
            }

            preferences.run {
                setPointsSum(pointsSum) // set sum of points
                setDiceResult(dicesPointsString) // set string of dices points
                setDiceRandomizingState(RandomizingState.IDLE) // set randomizing state to 'idle'
            }
        }
        this.update(context, glanceId) // update Glance appwidget
    }

    /** Throws single dice and saves points count to preferences.
     * @param glanceId Glance appwidget id */
    private suspend fun MiniRandomizerWidget.throwSingleDice(glanceId: GlanceId) {
        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            preferences.run {
                setDice((Dices.MIN_POINTS..MAX_DICE_POINTS).random())
                setDiceRandomizingState(RandomizingState.IDLE) // set randomizing state to 'idle'
            }
        }
        this.update(context, glanceId) // update Glance appwidget
    }

    override suspend fun doWork(): Result {
        val data = params.inputData // input data

        // parse dice roll mode
        val diceRollMode =
            parseEnumByNameOrNull<DiceRollMode>(data.getString(InputData.DICE_ROLL_MODE_KEY)) ?: return Result.failure()
        val widgetId = data.getInt(InputData.APPWIDGET_ID_KEY, -1) // appwidget id int from data

        // check is widget id int exists
        if (widgetId == -1)
            return Result.failure()

        val miniRandomizerWidget = MiniRandomizerWidget() // initialize Glance appwidget object
        val glanceId = GlanceAppWidgetManager(context).getGlanceIdBy(widgetId) // widget's Glance id by id int

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            preferences.setDiceRandomizingState(RandomizingState.RUNNING) // set randomizing state to 'running'
        }
        miniRandomizerWidget.update(context, glanceId) // update Glance appwidget

        delay((1_000..3_500).random().milliseconds) // random delay between 1 and 3,5 seconds

        when (diceRollMode) {
            DiceRollMode.MULTIPLE -> miniRandomizerWidget.throwMultipleDices(glanceId) // "throw" multiple dices
            DiceRollMode.SINGLE -> miniRandomizerWidget.throwSingleDice(glanceId) // "throw" dice
        }

        return Result.success()
    }
}