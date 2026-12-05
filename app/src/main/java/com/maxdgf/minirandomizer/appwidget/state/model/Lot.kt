package com.maxdgf.minirandomizer.appwidget.state.model

import kotlinx.serialization.Serializable

@Serializable
data class Lot(
    val id: Int,
    val isChecked: Boolean = false,
    val isMarked: Boolean = false
)
