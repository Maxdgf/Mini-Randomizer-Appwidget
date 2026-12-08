package com.maxdgf.minirandomizer.appwidget.state

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

/** Common preferences. */
object Common {
    /** Current screen.
     * @see com.maxdgf.minirandomizer.appwidget.state.data.Screen */
    val currentScreen = stringPreferencesKey("current_screen")
}

/** Random number generator screen's preferences. */
object RandomNumberScreen {
    /** Last generated random number. */
    val lastGeneratedNumber = intPreferencesKey("last_generated_number")

    /** Current start number in range. */
    val currentStartNumber = intPreferencesKey("current_start_number")

    /** Current end number in range. */
    val currentEndNumber = intPreferencesKey("current_end_number")
}

/** Dice roll screen's preferences. */
object DiceScreen {
    /** Current dices list/dice generation(randomization) state. */
    val diceRandomizingState = stringPreferencesKey("dice_randomizing_state")

    /** Current count of dices. */
    val diceCount = intPreferencesKey("count_of_dice")

    /** Last generated dices points list serialized in **JSON** string. */
    val diceResult = stringPreferencesKey("dice_result")

    /** Current dice face by points. */
    val currentDice = intPreferencesKey("current_dice")

    /** Current dice roll mode.
     * @see com.maxdgf.minirandomizer.appwidget.state.data.DiceRollMode */
    val diceRollMode = stringPreferencesKey("dice_mode")

    /** Sum of dices points. */
    val pointsSum = intPreferencesKey("points_sum")
}

/** Coin flip screen's preferences. */
object CoinScreen {
    /** Current coin state generation(randomization) state. */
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

    /** Last generated lots list serialized in **JSON** string.
     * Where lot presented as serializable data class [com.maxdgf.minirandomizer.appwidget.state.model.Lot]. */
    val lotsResult = stringPreferencesKey("lots_string")

    /** Is marked lots already showed. */
    val isMarkedLotsAlreadyShowed = booleanPreferencesKey("is_marked_lots_already_showed")

    /** Current lots list generation(randomizing) state. */
    val lotsRandomizingState = stringPreferencesKey("lots_randomizing_state")
}