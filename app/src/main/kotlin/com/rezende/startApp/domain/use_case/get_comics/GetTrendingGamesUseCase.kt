package com.rezende.startApp.domain.use_case.get_comics

import androidx.paging.PagingData
import com.rezende.startApp.domain.models.game.GameItem
import com.rezende.startApp.domain.repository.games.GamesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTrendingGamesUseCase @Inject constructor(
    private val repository: GamesRepository,
) {

    operator fun invoke(): Flow<PagingData<GameItem>> {
        return repository.fetchTrendingGames()
    }

    fun invalidate() {
        repository.invalidatePagingData()
    }
}