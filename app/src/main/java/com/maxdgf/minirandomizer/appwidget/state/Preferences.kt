package com.maxdgf.minirandomizer.appwidget.state


import android.util.LruCache

import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

import com.maxdgf.minirandomizer.appwidget.parseEnumByNameOrDefault
import com.maxdgf.minirandomizer.appwidget.state.data.CoinSide
import com.maxdgf.minirandomizer.appwidget.state.data.DiceRollMode
import com.maxdgf.minirandomizer.appwidget.state.data.Screen
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.state.model.Lot
import com.maxdgf.minirandomizer.appwidget.Dices
import com.maxdgf.minirandomizer.appwidget.Lots


/** Common preferences. */
object Common {
    // Current active screen preference
    private val _currentScreen = stringPreferencesKey("current_screen")

    /** Current active screen.
     * Default value is `Screen.RandomNumberScreen`.
     * @see com.maxdgf.minirandomizer.appwidget.state.data.Screen */
    val Preferences.currentScreen: Screen
        get() = parseEnumByNameOrDefault<Screen>(this[_currentScreen], Screen.RandomNumberScreen)

    /** Sets new active screen to preference.
     * @param screen new active screen
     * @see com.maxdgf.minirandomizer.appwidget.state.data.Screen */
    fun MutablePreferences.setScreen(screen: Screen) {
        this[_currentScreen] = screen.name
    }
}

/** Random number generator screen's preferences. */
object RandomNumberScreen {
    // Last generated random number preference
    private val _lastGeneratedNumber = intPreferencesKey("last_generated_number")

    // Current start number in range preference
    private val _currentStartNumber = intPreferencesKey("current_start_number")

    // Current end number in range preference
    private val _currentEndNumber = intPreferencesKey("current_end_number")


    /** Last generated random number. */
    val Preferences.lastGeneratedNumber: Int
        get() = this[_lastGeneratedNumber] ?: 0

    /** Current start number in range. */
    val Preferences.currentStartNumber: Int
        get() = this[_currentStartNumber] ?: 0

    /** Current end number in range. */
    val Preferences.currentEndNumber: Int
        get() = this[_currentEndNumber] ?: 0

    /** Sets last generated number to preference.
     * @param number last generated number */
    fun MutablePreferences.setLastGeneratedNumber(number: Int) {
        this[_lastGeneratedNumber] = number
    }

    /** Sets start number in range to preference.
     * @param number start number in range */
    fun MutablePreferences.setStartNumber(number: Int) {
        this[_currentStartNumber] = number
    }

    /** Sets end number in range to preference.
     * @param number end number in range */
    fun MutablePreferences.setEndNumber(number: Int) {
        this[_currentEndNumber] = number
    }
}

/** Dice roll screen's preferences. */
object DiceScreen {
    // Current dices list/dice generation(randomization) state preference
    private val _diceRandomizingState = stringPreferencesKey("dice_randomizing_state")

    // Current count of dices preference
    private val _diceCount = intPreferencesKey("count_of_dice")

    // Last generated dices points list serialized in **JSON** string preference
    private val _diceResult = stringPreferencesKey("dice_result")

    // Current dice face by points preference
    private val _currentDice = intPreferencesKey("current_dice")

    // Current dice roll mode preference
    private val _diceRollMode = stringPreferencesKey("dice_mode")

    // Sum of dices points preference
    private val _pointsSum = intPreferencesKey("points_sum")


    /** Current dices list/dice generation(randomization) state. */
    val Preferences.diceRandomizingState: RandomizingState
        get() = parseEnumByNameOrDefault(this[_diceRandomizingState], RandomizingState.IDLE)

    /** Current count of dices. */
    val Preferences.diceCount: Int
        get() = this[_diceCount] ?: Dices.MIN_COUNT

    // cached dices points lists
    private val _cachedDicesPoints = LruCache<String, List<Int>>(10)

    /** Returns last generated dices points list serialized in **JSON** string.
     * @return dices points list. */
    val Preferences.dicesPointsList: List<Int>?
        get() = this[_diceResult]?.let { str ->
            return@let _cachedDicesPoints[str] ?: List(str.length) { index -> str[index].digitToInt() }
                .also { list -> _cachedDicesPoints.put(str, list) }
        }

    /** Current dice face by points. */
    val Preferences.currentDice: Int
        get() = this[_currentDice] ?: Dices.MIN_POINTS

    /** Current dice roll mode.
     * @see com.maxdgf.minirandomizer.appwidget.state.data.DiceRollMode */
    val Preferences.diceRollMode: DiceRollMode
        get() = parseEnumByNameOrDefault(this[_diceRollMode], DiceRollMode.MULTIPLE)

    /** Sum of dices points. */
    val Preferences.pointsSum: Int
        get() = this[_pointsSum] ?: 0

    /** Set dices generation(randomizing) state.
     * @param state randomizing state
     * @see com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState */
    fun MutablePreferences.setDiceRandomizingState(state: RandomizingState) {
        this[_diceRandomizingState] = state.name
    }

    /** Sets dices count.
     * @param count dices count */
    fun MutablePreferences.setDiceCount(count: Int) {
        this[_diceCount] = count
    }

    /** Sets dices points list, which serialized to string.
     * @param result dices points string */
    fun MutablePreferences.setDiceResult(result: String) {
        this[_diceResult] = result
    }

    /** Sets dice by points.
     * @param points count of points */
    fun MutablePreferences.setDice(points: Int) {
        this[_currentDice] = points
    }

    /** Sets dice roll mode.
     * @param mode dice roll mode
     * @see com.maxdgf.minirandomizer.appwidget.state.data.DiceRollMode */
    fun MutablePreferences.setDiceRollMode(mode: DiceRollMode) {
        this[_diceRollMode] = mode.name
    }

    /** Sets current sum of dices points.
     * @param sum sum of dices points */
    fun MutablePreferences.setPointsSum(sum: Int) {
        this[_pointsSum] = sum
    }
}

/** Coin flip screen's preferences. */
object CoinScreen {
    // Current coin state generation(randomization) state preference
    private val _coinRandomizingState = stringPreferencesKey("coin_randomizing_state")

    // Last generated coin side name preference
    private val _coinSide = stringPreferencesKey("current_coin_side")


    /** Current coin state generation(randomization) state. */
    val Preferences.coinRandomizingState: RandomizingState
        get() = parseEnumByNameOrDefault<RandomizingState>(this[_coinRandomizingState], RandomizingState.IDLE)

    /** Last generated coin side name.
     * @see com.maxdgf.minirandomizer.appwidget.state.data.CoinSide */
    val Preferences.coinSide: CoinSide
        get() = parseEnumByNameOrDefault<CoinSide>(this[_coinSide], CoinSide.FRONT)

    /** Sets coin generation(randomizing) state.
     * @param state randomizing state
     * @see com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState */
    fun MutablePreferences.setCoinRandomizingState(state: RandomizingState) {
        this[_coinRandomizingState] = state.name
    }

    /** Sets coin side.
     * @param side new side
     * @see com.maxdgf.minirandomizer.appwidget.state.data.CoinSide */
    fun MutablePreferences.setCoinSide(side: CoinSide) {
        this[_coinSide] = side.name
    }
}

/** Cast lots screen's preferences. */
object CastLotsScreen {
    // All lots count preference
    private val _lotsCount = intPreferencesKey("total_items")

    // All marked lots count preference
    private val _markedLotsCount = intPreferencesKey("marked_items")

    // Last generated lots list serialized in **JSON** string preference
    private val _lotsList = stringPreferencesKey("lots_string")

    // Is marked lots already showed preference
    private val _isMarkedLotsAlreadyShowed = booleanPreferencesKey("is_marked_lots_already_showed")

    // Current lots list generation(randomizing) state preference
    private val _lotsRandomizingState = stringPreferencesKey("lots_randomizing_state")


    // Json instance
    private val _json = Json


    /** All lots count. */
    val Preferences.lotsCount: Int
        get() = this[_lotsCount] ?: Lots.MIN_COUNT

    /** All marked lots count. */
    val Preferences.markedLotsCount: Int
        get() = this[_markedLotsCount] ?: Lots.MIN_MARKED_COUNT

    // cached lots lists
    private val _cachedLots = LruCache<String, MutableList<Lot>>(15)

    /** Returns decoded last generated lots list serialized in **JSON** string.
     * Where lot presented as serializable data class [com.maxdgf.minirandomizer.appwidget.state.model.Lot].
     * @return decoded lots list. */
    val Preferences.lotsList: List<Lot>?
        get() = this[_lotsList]?.let { json ->
            return@let _cachedLots[json] ?: _json.decodeFromString<MutableList<Lot>>(json).also { list ->
                _cachedLots.put(json, list)
            }
        }

    /** Is marked lots already showed. */
    val Preferences.isMarkedLotsAlreadyShowed: Boolean
        get() = this[_isMarkedLotsAlreadyShowed] ?: false

    /** Current lots list generation(randomizing) state. */
    val Preferences.lotsRandomizingState: RandomizingState
        get() = parseEnumByNameOrDefault<RandomizingState>(this[_lotsRandomizingState], RandomizingState.IDLE)

    /** Sets lots count.
     * @param count lots count */
    fun MutablePreferences.setLotsCount(count: Int) {
        this[_lotsCount] = count
    }

    /** Sets marked lots count.
     * @param count marked lots count */
    fun MutablePreferences.setMarkedLotsCount(count: Int) {
        this[_markedLotsCount] = count
    }

    /** Encodes to **JSON** string and sets list of lots.
     * @param list lots list */
    suspend fun MutablePreferences.setLotsList(list: List<Lot>) {
        this[_lotsList] = withContext(Dispatchers.Default) {
            return@withContext _json.encodeToString(list)
        }
    }

    /** Notes that marked lots have already been shown.
     * @param shown is marked lots already shown */
    fun MutablePreferences.setIsMarkedLotsAlreadyShowed(shown: Boolean) {
        this[_isMarkedLotsAlreadyShowed] = shown
    }

    /** Sets lots generation(randomizing) state.
     * @param state generation(randomizing) state
     * @see com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState */
    fun MutablePreferences.setLotsRandomizingState(state: RandomizingState) {
        this[_lotsRandomizingState] = state.name
    }
}