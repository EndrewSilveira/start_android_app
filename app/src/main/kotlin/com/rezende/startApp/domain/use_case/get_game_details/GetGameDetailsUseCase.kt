package com.rezende.startApp.domain.use_case.get_game_details

import com.rezende.startApp.domain.models.game.GameDetails
import com.rezende.startApp.domain.repository.details.GameDetailsRepository
import com.rezende.startApp.util.DateUtils
import javax.inject.Inject

class GetGameDetailsUseCase @Inject constructor(
    private val repository: GameDetailsRepository,
) {

    suspend operator fun invoke(gameId: String): GameDetails {
        val response = repository.getGameDetails(gameId)

        var releaseDate: String? = null
        var updatedDate: String? = null

        response.released?.let {
            releaseDate = DateUtils.formatDate(date = it)
        }

        response.updated?.let {
            updatedDate = DateUtils.formatDate(date = response.updated, apiFormat = DateUtils.FULL_DATE_API_FORMAT)
        }

        return response.copy(
            released = releaseDate,
            updated = updatedDate,
        )
    }
}