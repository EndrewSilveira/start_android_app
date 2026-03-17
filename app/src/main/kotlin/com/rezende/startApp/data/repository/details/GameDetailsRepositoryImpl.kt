package com.rezende.startApp.data.repository.details

import com.rezende.startApp.data.remote.Service
import com.rezende.startApp.domain.models.game.GameDetails
import com.rezende.startApp.domain.models.screenshots.ScreenshotsResponseBody
import com.rezende.startApp.domain.repository.details.GameDetailsRepository
import javax.inject.Inject

class GameDetailsRepositoryImpl @Inject constructor(private val service: Service) : GameDetailsRepository {

    override suspend fun getGameDetails(gameId: String): GameDetails {
        return service.getGameDetails(gameId = gameId)
    }

    override suspend fun getScreenshots(gamePk: String): ScreenshotsResponseBody {
        return service.getScreenshots(gamePk = gamePk)
    }
}