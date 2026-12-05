package com.maxdgf.minirandomizer.appwidget.ui

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.glance.material3.ColorProviders

object MiniRandomizerTheme {
    val colors = ColorProviders(
        light = lightColorScheme(
            primary = Color(0xFF4C662B),
            onPrimary = Color(0xFFFFFFFF),
            secondary = Color(0xFF586249),
            onSecondary = Color(0xFFFFFFFF),
            surface = Color(0xFFF9FAEF),
            onSurface = Color(0xFF1A1C16)
        ),
        dark = darkColorScheme(
            primary = Color(0xFFB1D18A),
            onPrimary = Color(0xFF1F3701),
            secondary = Color(0xFFC0CBAD),
            onSecondary = Color(0xFF2A331E),
            surface = Color(0xFF12140E),
            onSurface = Color(0xFFE2E3D8)
        )
    )
}