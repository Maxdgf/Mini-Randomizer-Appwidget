package com.maxdgf.minirandomizer.appwidget.ui.screen


import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.Button
import androidx.glance.ColorFilter
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Spacer
import androidx.glance.layout.size
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import androidx.glance.text.TextStyle

import com.maxdgf.minirandomizer.R
import com.maxdgf.minirandomizer.appwidget.logic.action.CoinFlipAction
import com.maxdgf.minirandomizer.appwidget.state.data.CoinSide
import com.maxdgf.minirandomizer.appwidget.state.event.RandomizingState
import com.maxdgf.minirandomizer.appwidget.ui.component.RandomizingView
import com.maxdgf.minirandomizer.appwidget.ui.layout.ScreenActionCascade


/** Creates coin flip screen.
 * @param coinSide current coin side
 * @param randomizingState coin randomization state */
@Composable
fun CoinScreen(
    coinSide: CoinSide,
    randomizingState: RandomizingState
) {
    ScreenActionCascade(
        titleText = "flip coin",
        leftContent = null,
        centerContent = {
            Box (
                modifier = GlanceModifier.size(150.dp),
                contentAlignment = Alignment.Center
            ) {
                when (randomizingState) {
                    RandomizingState.RUNNING -> RandomizingView(description = "flipping coin...")
                    RandomizingState.IDLE -> {
                        // Coin view
                        Image(
                            provider =
                                ImageProvider(
                                    resId =
                                        when (coinSide) {
                                            CoinSide.FRONT -> R.drawable.coin_front_side
                                            CoinSide.BACK -> R.drawable.coin_back_side
                                        }
                                ),
                            contentDescription = "Coin icon.",
                            modifier = GlanceModifier
                                .size(150.dp)
                                .semantics { testTag = "coin_icon" },
                            colorFilter = ColorFilter.tint(GlanceTheme.colors.onSurface)
                        )
                    }
                }
            }
        },
        rightContent = null,
        bottomContent = {
            Image(
                provider = ImageProvider(resId = R.drawable.coin_front_side),
                contentDescription = "Coin front side icon.",
                modifier = GlanceModifier.size(30.dp),
                colorFilter = ColorFilter.tint(
                    colorProvider = if (coinSide == CoinSide.FRONT) GlanceTheme.colors.primary else GlanceTheme.colors.onSurface
                )
            )

            Image(
                provider = ImageProvider(resId = R.drawable.coin_back_side),
                contentDescription = "Coin back side icon.",
                modifier = GlanceModifier.size(30.dp),
                colorFilter = ColorFilter.tint(
                    colorProvider = if (coinSide == CoinSide.BACK) GlanceTheme.colors.primary else GlanceTheme.colors.onSurface
                )
            )

            Spacer(modifier = GlanceModifier.defaultWeight())

            // Flip coin button
            Button(
                text = "Flip",
                style = TextStyle(fontSize = 13.sp),
                onClick = actionRunCallback<CoinFlipAction>(),
                modifier = GlanceModifier.semantics { testTag = "coin_flip_button" }
            )
        }
    )
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 300, heightDp = 250)
@Composable
private fun CoinScreenPreview() {
    CoinScreen(
        coinSide = CoinSide.FRONT,
        randomizingState = RandomizingState.IDLE
    )
}