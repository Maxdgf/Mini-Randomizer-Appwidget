package com.maxdgf.minirandomizer.appwidget

import com.maxdgf.minirandomizer.appwidget.state.data.CoinSide
import com.maxdgf.minirandomizer.appwidget.ui.configuration.Orientation
import org.junit.Test

class UtilsTest {
    @Test
    fun test_parseEnumByNameOrDefault_function() {
        val input = "HORIZONTAL"
        val output = parseEnumByNameOrDefault<Orientation>(input, Orientation.HORIZONTAL)

        val input1 = "askisudhsa"
        val output1 = parseEnumByNameOrDefault<Orientation>(input1, Orientation.HORIZONTAL)

        val input2 = null
        val output2 = parseEnumByNameOrDefault<Orientation>(input2, Orientation.HORIZONTAL)

        assert(output == Orientation.HORIZONTAL)
        assert(output1 == Orientation.HORIZONTAL)
        assert(output2 == Orientation.HORIZONTAL)
    }

    @Test
    fun test_parseEnumByNameOrNull_function() {
        val input = "FRONT"
        val output = parseEnumByNameOrNull<CoinSide>(input)

        val input1 = "siiuluuhfsi"
        val output1 = parseEnumByNameOrNull<CoinSide>(input1)

        val input2 = null
        val output2 = parseEnumByNameOrNull<CoinSide>(input2)

        assert(output == CoinSide.FRONT)
        assert(output1 == null)
        assert(output2 == null)
    }
}