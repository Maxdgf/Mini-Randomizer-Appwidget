package com.maxdgf.minirandomizer.appwidget.ui


import android.content.Context

import androidx.compose.ui.unit.dp
import androidx.datastore.preferences.core.Preferences
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.ImageProvider
import androidx.glance.action.actionParametersOf
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.components.CircleIconButton
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.currentState
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.work.WorkManager

import kotlinx.serialization.json.Json

import com.maxdgf.minirandomizer.R
import com.maxdgf.minirandomizer.appwidget.state.CoinScreen
import com.maxdgf.minirandomizer.appwidget.state.Common
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen
import com.maxdgf.minirandomizer.appwidget.state.RandomNumberScreen
import com.maxdgf.minirandomizer.appwidget.logic.action.NavigateToScreenAction
import com.maxdgf.minirandomizer.appwidget.parseEnumByNameOrDefault
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen
import com.maxdgf.minirandomizer.appwidget.state.data.CoinSide
import com.maxdgf.minirandomizer.appwidget.state.data.DiceRollMode
import com.maxdgf.minirandomizer.appwidget.state.data.Screen
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.state.model.Lot
import com.maxdgf.minirandomizer.appwidget.ui.component.DividerLine
import com.maxdgf.minirandomizer.appwidget.ui.configuration.Orientation
import com.maxdgf.minirandomizer.appwidget.ui.screen.CastLotsScreen
import com.maxdgf.minirandomizer.appwidget.ui.screen.DiceRollScreen
import com.maxdgf.minirandomizer.appwidget.ui.screen.RandomNumberScreen


class MiniRandomizerWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            GlanceTheme(colors = MiniRandomizerTheme.colors) {
                Row(
                    modifier = GlanceModifier
                        .fillMaxSize()
                        .background(colorProvider = GlanceTheme.colors.surface)
                        .padding(all = 5.dp)
                ) {
                    val preferences = currentState<Preferences>()
                    val currentScreen = parseEnumByNameOrDefault<Screen>(preferences[Common.currentScreen], Screen.RandomNumberScreen)

                    Box(
                        modifier = GlanceModifier
                            .defaultWeight()
                            .fillMaxHeight(),
                        contentAlignment = Alignment.Center
                    ) {
                        when (currentScreen) {
                            Screen.RandomNumberScreen -> {
                                RandomNumberScreen(
                                    lastGeneratedRandomNumber = preferences[RandomNumberScreen.lastGeneratedNumber] ?: 0,
                                    startNumber = preferences[RandomNumberScreen.currentStartNumber] ?: 0,
                                    endNumber = preferences[RandomNumberScreen.currentEndNumber] ?: 0,
                                )
                            }

                            Screen.DiceScreen -> {
                                val currentDiceRollMode = parseEnumByNameOrDefault<DiceRollMode>(preferences[DiceScreen.diceRollMode], DiceRollMode.MULTIPLE)
                                val randomizingState = parseEnumByNameOrDefault<RandomizingState>(preferences[DiceScreen.diceRandomizingState], RandomizingState.IDLE)

                                val dicesPointsList =
                                    preferences[DiceScreen.diceResult]?.let { resultString ->
                                        List(resultString.length) { index ->
                                            resultString[index].digitToInt()
                                        }
                                    }

                                DiceRollScreen(
                                    diceCount = preferences[DiceScreen.diceCount] ?: 2,
                                    dicesPointsList = dicesPointsList,
                                    diceRollMode = currentDiceRollMode,
                                    dicePoints = preferences[DiceScreen.currentDice] ?: 1,
                                    dicePointsSum = preferences[DiceScreen.pointsSum],
                                    randomizingState = randomizingState
                                )
                            }

                            Screen.CoinScreen -> {
                                val currentCoinSide = parseEnumByNameOrDefault<CoinSide>(preferences[CoinScreen.coinSide], CoinSide.FRONT)
                                val currentRandomizingState = parseEnumByNameOrDefault<RandomizingState>(preferences[CoinScreen.coinRandomizingState], RandomizingState.IDLE)

                                com.maxdgf.minirandomizer.appwidget.ui.screen.CoinScreen(
                                    coinSide = currentCoinSide,
                                    randomizingState = currentRandomizingState
                                )
                            }

                            Screen.CastLotsScreen -> {
                                val lotsString = preferences[CastLotsScreen.lotsResult]
                                val lotsList = lotsString?.let { Json.decodeFromString<List<Lot>>(lotsString) }
                                val randomizingState = parseEnumByNameOrDefault<RandomizingState>(preferences[CastLotsScreen.lotsRandomizingState], RandomizingState.IDLE)

                                CastLotsScreen(
                                    lotsCount = preferences[CastLotsScreen.lotsCount] ?: 2,
                                    markedLotsCount = preferences[CastLotsScreen.markedLots] ?: 1,
                                    lotsList = lotsList,
                                    randomizingState = randomizingState
                                )
                            }
                        }
                    }

                    DividerLine(orientation = Orientation.VERTICAL)

                    Column(
                        modifier = GlanceModifier
                            .width(65.dp)
                            .fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Screen.entries.forEachIndexed { index, screen ->
                            CircleIconButton(
                                imageProvider = ImageProvider(
                                    when (screen) {
                                        Screen.RandomNumberScreen -> R.drawable.random_number
                                        Screen.DiceScreen -> R.drawable.dice_fifth_face
                                        Screen.CoinScreen -> R.drawable.coin_front_side
                                        Screen.CastLotsScreen -> R.drawable.cast_lots
                                    }
                                ),
                                contentDescription = "${screen.name} screen navigation icon button",
                                modifier = GlanceModifier.size(45.dp),
                                onClick = actionRunCallback<NavigateToScreenAction>(actionParametersOf(NavigateToScreenAction.destinationScreenKey to screen.name)),
                                backgroundColor = GlanceTheme.colors.surface,
                                contentColor =
                                    if (screen == currentScreen) GlanceTheme.colors.primary
                                    else GlanceTheme.colors.secondary
                            )

                            if (index < Screen.entries.lastIndex)
                                Spacer(modifier = GlanceModifier.height(5.dp))
                        }
                    }
                }
            }
        }
    }

    override suspend fun onDelete(context: Context, glanceId: GlanceId) {
        val widgetId = GlanceAppWidgetManager(context).getAppWidgetId(glanceId) // widget's id int by Glance id
        val workManager = WorkManager.getInstance(context) // work manager instance

        // cancel widget's launched works
        workManager.run {
            cancelUniqueWork("dice_roll_work_$widgetId") // dice roll
            cancelUniqueWork("coin_flip_work_$widgetId") // coin flip
            cancelUniqueWork("cast_lots_work_$widgetId") // cast lots
        }
    }
}