package com.maxdgf.minirandomizer.appwidget.logic.work

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen
import com.maxdgf.minirandomizer.appwidget.state.data.DiceRollMode
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.parseEnumByNameOrNull
import com.maxdgf.minirandomizer.appwidget.ui.MiniRandomizerWidget
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class DiceRollWorker(
    private val context: Context,
    private val params: WorkerParameters
) : CoroutineWorker(context, params) {
    private companion object {
        const val MIN_DICE_POINTS = 1
        const val MAX_DICE_POINTS = 6
    }

    /** Throws multiple dices and saves sum of points count per dice to preferences.
     * @param glanceId Glance appwidget id */
    private suspend fun MiniRandomizerWidget.throwMultipleDices(glanceId: GlanceId) {
        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            // get dices count from preferences
            val dicesCount = preferences[DiceScreen.diceCount] ?: 2

            var pointsSum = 0
            val dicesPointsString = buildString {
                for (i in 1..dicesCount) {
                    val randomPoints = (MIN_DICE_POINTS..MAX_DICE_POINTS).random()
                    append(randomPoints)
                    pointsSum += randomPoints
                }
            }

            preferences[DiceScreen.pointsSum] = pointsSum
            preferences[DiceScreen.diceResult] = dicesPointsString
            preferences[DiceScreen.diceRandomizingState] = RandomizingState.IDLE.name
        }
        this.update(context, glanceId) // update Glance appwidget
    }

    /** Throws single dice and saves points count to preferences.
     * @param glanceId Glance appwidget id */
    private suspend fun MiniRandomizerWidget.throwSingleDice(glanceId: GlanceId) {
        updateAppWidgetState(context, glanceId) { preferences ->
            val randomPoints = (MIN_DICE_POINTS..MAX_DICE_POINTS).random()
            preferences[DiceScreen.currentDice] = randomPoints
            preferences[DiceScreen.diceRandomizingState] = RandomizingState.IDLE.name
        }
        this.update(context, glanceId)
    }

    override suspend fun doWork(): Result {
        val diceRollMode = parseEnumByNameOrNull<DiceRollMode>(params.inputData.getString("dice_roll_mode")) ?: return Result.failure()
        val widgetId = params.inputData.getInt("glance_appwidget_id_int", -1)

        if (widgetId == -1)
            return Result.failure()

        val miniRandomizerWidget = MiniRandomizerWidget()
        val glanceId = GlanceAppWidgetManager(context).getGlanceIdBy(widgetId)

        // update randomizing state to 'RUNNING'
        updateAppWidgetState(context, glanceId) { preferences ->
            preferences[DiceScreen.diceRandomizingState] = RandomizingState.RUNNING.name
        }
        miniRandomizerWidget.update(context, glanceId)

        delay((1_000..3_500).random().milliseconds)

        when (diceRollMode) {
            DiceRollMode.MULTIPLE -> miniRandomizerWidget.throwMultipleDices(glanceId)
            DiceRollMode.SINGLE -> miniRandomizerWidget.throwSingleDice(glanceId)
        }

        return Result.success()
    }
}