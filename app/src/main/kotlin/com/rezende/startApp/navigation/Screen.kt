package com.rezende.startApp.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    data object Splash : Screen()
    @Serializable
    data object Dashboard : Screen()
    @Serializable
    data object Home : Screen()
    @Serializable
    data object LastMonth : Screen()
    @Serializable
    data class DetailScreen(
        val gameId: String
    ) : Screen()
}