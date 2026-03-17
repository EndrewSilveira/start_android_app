package com.rezende.startApp.domain.use_case.get_screenshots

import com.rezende.startApp.domain.models.screenshots.Screenshots
import com.rezende.startApp.domain.repository.details.GameDetailsRepository
import javax.inject.Inject

class GetScreenshotsUseCase @Inject constructor(
    private val repository: GameDetailsRepository
) {

    suspend operator fun invoke(gamePk: String?): List<String> {
        if (gamePk.isNullOrBlank()) {
//            Log.e("ERROR LOG - Location: GetScreenshotsUseCase", "gamePk is null or blank")
            return emptyList()
        }

        val screenshots = repository.getScreenshots(gamePk).results

        return getUrlList(screenshots) ?: emptyList()
    }

    private fun getUrlList(screenshots: List<Screenshots>?): List<String>? {
        return screenshots?.mapNotNull { it.image }
    }
}