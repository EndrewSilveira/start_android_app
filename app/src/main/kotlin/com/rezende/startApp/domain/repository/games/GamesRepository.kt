package com.rezende.startApp.domain.repository.games

import androidx.paging.PagingData
import com.rezende.startApp.domain.models.game.GameItem
import kotlinx.coroutines.flow.Flow


interface GamesRepository {
    fun fetchTrendingGames(): Flow<PagingData<GameItem>>
    fun invalidatePagingData()
}