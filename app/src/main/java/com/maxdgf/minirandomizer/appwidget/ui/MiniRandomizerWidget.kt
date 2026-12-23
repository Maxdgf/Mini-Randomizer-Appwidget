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

import com.maxdgf.minirandomizer.R
import com.maxdgf.minirandomizer.appwidget.Work
import com.maxdgf.minirandomizer.appwidget.logic.action.NavigateToScreenAction
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.lotsCount
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.lotsList
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.lotsRandomizingState
import com.maxdgf.minirandomizer.appwidget.state.CastLotsScreen.markedLotsCount
import com.maxdgf.minirandomizer.appwidget.state.CoinScreen.coinRandomizingState
import com.maxdgf.minirandomizer.appwidget.state.CoinScreen.coinSide
import com.maxdgf.minirandomizer.appwidget.state.Common.currentScreen
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.currentDice
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.diceCount
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.diceRandomizingState
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.diceRollMode
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.dicesPointsList
import com.maxdgf.minirandomizer.appwidget.state.DiceScreen.pointsSum
import com.maxdgf.minirandomizer.appwidget.state.RandomNumberScreen.currentEndNumber
import com.maxdgf.minirandomizer.appwidget.state.RandomNumberScreen.currentStartNumber
import com.maxdgf.minirandomizer.appwidget.state.RandomNumberScreen.lastGeneratedNumber
import com.maxdgf.minirandomizer.appwidget.state.data.Screen
import com.maxdgf.minirandomizer.appwidget.ui.component.DividerLine
import com.maxdgf.minirandomizer.appwidget.ui.configuration.Orientation
import com.maxdgf.minirandomizer.appwidget.ui.screen.CastLotsScreen
import com.maxdgf.minirandomizer.appwidget.ui.screen.CoinScreen
import com.maxdgf.minirandomizer.appwidget.ui.screen.DiceRollScreen
import com.maxdgf.minirandomizer.appwidget.ui.screen.RandomNumberScreen
import com.maxdgf.minirandomizer.appwidget.ui.theme.MiniRandomizerTheme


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
                    val currentScreen = preferences.currentScreen

                    Box(
                        modifier = GlanceModifier
                            .defaultWeight()
                            .fillMaxHeight(),
                        contentAlignment = Alignment.Center
                    ) {
                        when (currentScreen) {
                            Screen.RandomNumberScreen -> {
                                RandomNumberScreen(
                                    lastGeneratedRandomNumber = preferences.lastGeneratedNumber,
                                    startNumber = preferences.currentStartNumber,
                                    endNumber = preferences.currentEndNumber,
                                )
                            }

                            Screen.DiceScreen -> {
                                DiceRollScreen(
                                    diceCount = preferences.diceCount,
                                    dicesPointsList = preferences.dicesPointsList,
                                    diceRollMode = preferences.diceRollMode,
                                    dicePoints = preferences.currentDice,
                                    dicePointsSum = preferences.pointsSum,
                                    randomizingState = preferences.diceRandomizingState
                                )
                            }

                            Screen.CoinScreen -> {
                                CoinScreen(
                                    coinSide = preferences.coinSide,
                                    randomizingState = preferences.coinRandomizingState
                                )
                            }

                            Screen.CastLotsScreen -> {
                                CastLotsScreen(
                                    lotsCount = preferences.lotsCount,
                                    markedLotsCount = preferences.markedLotsCount,
                                    lotsList = preferences.lotsList,
                                    randomizingState = preferences.lotsRandomizingState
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
            cancelUniqueWork(Work.DICE_ROLL_WORK_NAME + widgetId) // dice roll
            cancelUniqueWork(Work.COIN_FLIP_WORK_NAME + widgetId) // coin flip
            cancelUniqueWork(Work.CAST_LOTS_WORK_NAME + widgetId) // cast lots
        }
    }
}