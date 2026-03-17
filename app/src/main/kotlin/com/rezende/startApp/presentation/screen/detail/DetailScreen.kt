package com.rezende.startApp.presentation.screen.detail

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.rezende.startApp.R
import com.rezende.startApp.domain.models.game.GameDetails
import com.rezende.startApp.domain.models.platform.Platform
import com.rezende.startApp.domain.models.platform.Platforms
import com.rezende.startApp.domain.models.platform.PlatformsType
import com.rezende.startApp.domain.models.publishers.DefaultItem
import com.rezende.startApp.domain.models.rating.Rating
import com.rezende.startApp.presentation.base_components.LoadingAnimation
import com.rezende.startApp.presentation.screen.detail.components.ChipSection
import com.rezende.startApp.presentation.screen.detail.components.DescriptionSection
import com.rezende.startApp.presentation.screen.detail.components.GameDataSection
import com.rezende.startApp.presentation.screen.detail.components.HeaderCarousel
import com.rezende.startApp.presentation.screen.detail.components.RatingsBarSection
import com.rezende.startApp.presentation.screen.detail.components.TitleSection
import com.rezende.startApp.presentation.ui.StartAppTheme

@Composable
fun DetailScreen(
    navController: NavController,
    viewModel: DetailViewModel = hiltViewModel(),
    gameId: String
) {
    val datePlaceholder = stringResource(R.string.release_date_placeholder)
    val publisherPlaceholder = stringResource(R.string.publisher_placeholder)
    val developerPlaceholder = stringResource(R.string.developer_placeholder)
    val ageRatingPlaceholder = stringResource(R.string.age_rating_placeholder)

    LaunchedEffect(key1 = gameId) {
        viewModel.getGameDetails(
            gameId,
            datePlaceholder = datePlaceholder,
            publisherPlaceholder = publisherPlaceholder,
            developerPlaceholder = developerPlaceholder,
            ageRatingPlaceholder = ageRatingPlaceholder
        )
    }

    DetailScreenContent(
        viewModel = viewModel,
        onBack = navController::popBackStack
    )
}

@Composable
fun DetailScreenContent(
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        when {
            state.isLoading -> LoadingAnimation()
            else -> ScreenBody(
                modifier = modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                gameDetails = state.gameDetails,
                gameDataMap = state.gameDataMap,
                onBack = onBack
            )
            //TODO - error flow
        }
    }
}

@Composable
fun ScreenBody(
    modifier: Modifier = Modifier,
    gameDetails: GameDetails,
    gameDataMap: List<List<Map.Entry<Int, String>>>,
    onBack: () -> Unit
) {
    LazyColumn(
        modifier = modifier,
        state = rememberLazyListState()
    ) {
        item {
            HeaderCarousel(
                images = gameDetails.gameImages,
                onBack = onBack
            )
        }

        item {
            TitleSection(
                modifier = Modifier
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                platforms = gameDetails.platforms,
                title = gameDetails.name ?: "",
                rating = gameDetails.rating?.toDouble() ?: 0.0,
                added = gameDetails.added?.toInt() ?: 0
            )
        }

        item {
            DescriptionSection(
                modifier = Modifier
                    .padding(20.dp),
                gameDescription = gameDetails.description ?: ""
            )
        }

        item {
            RatingsBarSection(
                modifier = Modifier
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                ratings = gameDetails.ratings
            )
        }

        item {
            GameDataSection(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                data = gameDataMap
            )
        }

        item {
            ChipSection(
                modifier = Modifier
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                sectionTitle = stringResource(R.string.genres),
                list = gameDetails.genres.map { it.name }
            )
        }
    }
}

@Preview
@Composable
private fun DetailScreenPreview() {
    StartAppTheme {
        val gameDetails = GameDetails(
            gameImages = listOf(""),
            name = "Hollow Knight: Silksong",
            platforms = listOf(
                Platforms(
                    platform = Platform(
                        id = 1,
                        type = PlatformsType.PC,
                        slug = PlatformsType.PC.name
                    )
                )
            ),
            ratings = listOf(
                Rating(
                    id = 1,
                    title = "Recommended",
                    percent = 90.0
                )
            ),
            genres = listOf(
                DefaultItem(
                    id = 1,
                    name = "Action"
                ),
                DefaultItem(
                    id = 2,
                    name = "Adventure"
                )
            ),
            released = "2025-09-25",
            description = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Nullam eu convallis nisi. Pellentesque nisl mi, fringilla fermentum lacinia eu, blandit id nulla. Duis viverra sed ex nec fermentum."
        )

        val gameDataMap = mapOf(
            R.string.release_date to "2025-09-25",
            R.string.publisher to "Team Cherry",
            R.string.developer to "Team Cherry",
            R.string.age_rating to "Not rated"
        )

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
            ScreenBody(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                gameDetails = gameDetails,
                gameDataMap = gameDataMap.entries.chunked(2),
                onBack = {}
            )
        }
    }
}