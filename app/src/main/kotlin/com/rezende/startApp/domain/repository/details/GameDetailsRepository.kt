package com.rezende.startApp.domain.repository.details

import com.rezende.startApp.domain.models.game.GameDetails
import com.rezende.startApp.domain.models.screenshots.ScreenshotsResponseBody

interface GameDetailsRepository {
    suspend fun getGameDetails(gameId: String): GameDetails
    suspend fun getScreenshots(gamePk: String): ScreenshotsResponseBody
}