package com.maxdgf.minirandomizer.appwidget.state

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object Common {
    val currentScreen = stringPreferencesKey("current_screen")
}

object RandomNumberScreen {
    val lastGeneratedNumber = intPreferencesKey("last_generated_number")
    val currentStartNumber = intPreferencesKey("current_start_number")
    val currentEndNumber = intPreferencesKey("current_end_number")
}

object DiceScreen {
    val diceRandomizingState = stringPreferencesKey("dice_randomizing_state")
    val diceCount = intPreferencesKey("count_of_dice")
    val diceResult = stringPreferencesKey("dice_result")
    val currentDice = intPreferencesKey("current_dice")
    val diceRollMode = stringPreferencesKey("dice_mode")
    val pointsSum = intPreferencesKey("points_sum")
}

/** Coin screen's preferences. */
object CoinScreen {
    /** Current coin state generation(randomizing) state. */
    val coinRandomizingState = stringPreferencesKey("coin_randomizing_state")

    /** Last generated coin side name.
     * @see com.maxdgf.minirandomizer.appwidget.state.data.CoinSide */
    val coinSide = stringPreferencesKey("current_coin_side")
}

/** Cast lots screen's preferences. */
object CastLotsScreen {
    /** All lots count. */
    val lotsCount = intPreferencesKey("total_items")

    /** All marked lots count. */
    val markedLots = intPreferencesKey("marked_items")

    /** Last generated lots list serialized in **JSON** string. */
    val lotsResult = stringPreferencesKey("lots_string")

    /** Is marked lots already showed. */
    val isMarkedLotsAlreadyShowed = booleanPreferencesKey("is_marked_lots_already_showed")

    /** Current lots list generation(randomizing) state. */
    val lotsRandomizingState = stringPreferencesKey("lots_randomizing_state")
}