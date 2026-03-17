package com.rezende.startApp.presentation.screen.home.components

import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemKey
import com.rezende.startApp.domain.models.game.GameItem

@Composable
fun GamesList(
    modifier: Modifier = Modifier,
    spanCount: StaggeredGridCells = StaggeredGridCells.Fixed(2),
    pagingItems: LazyPagingItems<GameItem>,
    onItemClick: (Int) -> Unit = {}
) {
    LazyVerticalStaggeredGrid(
        modifier = modifier,
        columns = spanCount,
        state = rememberLazyStaggeredGridState()
    ) {
        items(
            key = { index -> "$index--${pagingItems.itemKey { gameItem -> gameItem.id}}" },
            count = pagingItems.itemCount,
        ) { index ->
            val game = pagingItems[index]

            game?.let {
                GameCard(
                    gameItem = it,
                    onItemClick = { gameItem ->
                        onItemClick(gameItem.id)
                    }
                )
            }
        }
    }
}