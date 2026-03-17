package com.rezende.startApp.presentation.screen.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.rezende.startApp.util.core.Dimens
import com.rezende.startApp.domain.models.game.GameItem
import com.rezende.startApp.domain.models.platform.Platform
import com.rezende.startApp.domain.models.platform.Platforms
import com.rezende.startApp.domain.models.platform.PlatformsType
import com.rezende.startApp.presentation.base_components.DefaultErrorText
import com.rezende.startApp.presentation.base_components.LoadingAnimation
import com.rezende.startApp.presentation.screen.home.components.GamesList
import com.rezende.startApp.presentation.ui.StartAppTheme
import kotlinx.coroutines.flow.flowOf

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel(),
    onItemClick: (String) -> Unit = {}
) {
    val items = viewModel.getTopRatedGamesUseCase().collectAsLazyPagingItems()
    HomeContent(items = items) {
        onItemClick(it)
    }
}

@Composable
private fun HomeContent(
    items: LazyPagingItems<GameItem>,
    viewModel: HomeViewModel = hiltViewModel(),
    onItemClick: (String) -> Unit = {}
) {
    Box(
        modifier = Modifier
            .padding(Dimens.padding16Default)
    ) {
        when (items.loadState.refresh) {
            is LoadState.Error -> {
                DefaultErrorText {
                    viewModel.invalidateList()
                    items.retry()
                }
            }

            is LoadState.Loading -> {
                LoadingAnimation()
            }

            else -> {
                GamesList(
                    modifier = Modifier
                        .padding(horizontal = 6.dp)
                        .fillMaxSize(),
                    pagingItems = items
                ) { gameId ->
                    onItemClick(gameId.toString())
                }
            }
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    StartAppTheme {
        val platforms = listOf(
            Platforms(
                platform = Platform(
                    id = 1,
                    type = PlatformsType.PC,
                    slug = PlatformsType.PC.name
                )
            )
        )

        val list = listOf(
            GameItem(
                id = 1,
                name = "Red Dead Redemption 2",
                backgroundImage = "https://image.api.playstation.com/vulcan/img/rnd/202011/1215/WyHa1BM3ISDVqYSEUMB9VZJs.png?w=440",
                releasedDate = "01/01/2020",
                rating = 4.5,
                platforms = platforms
            ),
            GameItem(
                id = 2,
                name = "Red Dead Redemption 2",
                backgroundImage = "https://image.api.playstation.com/vulcan/img/rnd/202011/1215/WyHa1BM3ISDVqYSEUMB9VZJs.png?w=440",
                releasedDate = "01/01/2020",
                rating = 2.4,
                platforms = platforms
            )
        )
        val items = flowOf(PagingData.from(list)).collectAsLazyPagingItems()

        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            GamesList(
                pagingItems = items
            )
        }
    }
}
