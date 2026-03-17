package com.rezende.startApp.domain.models.games

import com.google.gson.annotations.SerializedName
import com.rezende.startApp.domain.models.game.GameItem
import kotlinx.serialization.Serializable

@Serializable
data class GamesResponseBody (
    @SerializedName("results")
    val results: List<GameItem>
)