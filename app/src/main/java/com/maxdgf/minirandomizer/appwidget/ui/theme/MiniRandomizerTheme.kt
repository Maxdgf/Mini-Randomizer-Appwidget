package com.maxdgf.minirandomizer.appwidget.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.glance.material3.ColorProviders

object MiniRandomizerTheme {
    val colors = ColorProviders(
        light = lightColorScheme(
            primary = primaryLight,
            onPrimary = onPrimaryLight,
            secondary = secondaryLight,
            onSecondary = onSecondaryLight,
            surface = surfaceLight,
            onSurface = onSurfaceLight
        ),
        dark = darkColorScheme(
            primary = primaryDark,
            onPrimary = onPrimaryDark,
            secondary = secondaryDark,
            onSecondary = onSecondaryDark,
            surface = surfaceDark,
            onSurface = onSurfaceDark
        )
    )
}