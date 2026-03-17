package com.rezende.startApp.data.repository.games

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.rezende.startApp.data.remote.Service
import com.rezende.startApp.domain.models.game.GameItem
import com.rezende.startApp.domain.repository.games.GamesRepository
import com.rezende.startApp.util.Constants
import com.rezende.startApp.util.paging.InvalidatingPagingSourceFactory
import com.rezende.startApp.util.paging.PagingSourceFactory
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GamesRepositoryImpl @Inject constructor(private val service: Service) : GamesRepository {

    private val invalidatingTrendingGamesPagingSource = InvalidatingPagingSourceFactory {
        PagingSourceFactory<GameItem>().Builder()
            .setFirstPage(1)
            .setPageSize(Constants.PAGING_PAGE_SIZE)
            .onLoad { page, pageSize ->
                service.fetchTrendingGames(
                    page = page,
                    pageSize = pageSize,
                ).results
            }
            .build()
    }

    override fun fetchTrendingGames(): Flow<PagingData<GameItem>> {
        return Pager(
            config = PagingConfig(
                pageSize = Constants.PAGING_PAGE_SIZE,
            ),
            pagingSourceFactory = invalidatingTrendingGamesPagingSource,
        ).flow
    }

    override fun invalidatePagingData() {
        invalidatingTrendingGamesPagingSource.invalidate()
    }
}