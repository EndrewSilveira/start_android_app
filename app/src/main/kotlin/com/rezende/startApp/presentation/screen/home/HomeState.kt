package com.rezende.startApp.presentation.screen.home

import com.rezende.startApp.domain.models.game.GameItem
import kotlinx.serialization.Serializable

@Serializable
data class HomeState(
    val isLoading: Boolean = false,
    val gamesList: List<GameItem> = emptyList(),
    val error: String = ""
)
