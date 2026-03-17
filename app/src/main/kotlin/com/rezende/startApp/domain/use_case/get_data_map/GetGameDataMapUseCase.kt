package com.rezende.startApp.domain.use_case.get_data_map

import com.rezende.startApp.R
import com.rezende.startApp.domain.models.game.GameDetails
import javax.inject.Inject

class GetGameDataMapUseCase @Inject constructor() {

    operator fun invoke(
        gameDetails: GameDetails,
        datePlaceholder: String,
        publisherPlaceholder: String,
        developerPlaceholder: String,
        ageRatingPlaceholder: String
    ): Map<Int, String> {
        return mapOf(
            R.string.release_date to (gameDetails.released ?: datePlaceholder),
            R.string.publisher to (gameDetails.defaultItems?.firstOrNull()?.name ?: publisherPlaceholder),
            R.string.developer to (gameDetails.developers?.firstOrNull()?.name ?: developerPlaceholder),
            R.string.age_rating to (gameDetails.esrbRating?.name ?: ageRatingPlaceholder)
        )
    }
}