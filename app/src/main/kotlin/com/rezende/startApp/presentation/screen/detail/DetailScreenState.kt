package com.rezende.startApp.presentation.screen.detail

import com.rezende.startApp.domain.models.game.GameDetails
import kotlinx.serialization.Serializable

@Serializable
data class DetailScreenState(
    val isLoading: Boolean = false,
    val isListEmpty: Boolean = false,
    val gameDetails: GameDetails = GameDetails(),
    val gameDataMap: List<List<Map. Entry<Int, String>>> = emptyList(),
    val error: String = ""

)