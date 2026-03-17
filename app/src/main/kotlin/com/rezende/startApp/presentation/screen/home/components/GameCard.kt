@file:OptIn(ExperimentalGlideComposeApi::class, ExperimentalGlideComposeApi::class)

package com.rezende.startApp.presentation.screen.home.components

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.rezende.startApp.util.core.Dimens
import com.rezende.startApp.domain.models.game.GameItem
import com.rezende.startApp.domain.models.platform.Platform
import com.rezende.startApp.domain.models.platform.Platforms
import com.rezende.startApp.domain.models.platform.PlatformsType
import com.rezende.startApp.presentation.ui.StartAppTheme

@Composable
fun GameCard(
    modifier: Modifier = Modifier,
    gameItem: GameItem,
    onItemClick: (GameItem) -> Unit
) {
    CardLayout(modifier, gameItem, onItemClick)
}

@Composable
fun CardLayout(
    modifier: Modifier,
    gameItem: GameItem,
    onItemClick: (GameItem) -> Unit
) {
    Card(
        modifier = modifier
            .wrapContentHeight()
            .padding(6.dp)
            .clickable { onItemClick(gameItem) },
        shape = RoundedCornerShape(Dimens.padding16Default),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.onBackground),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            GameImage(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.tertiaryContainer)
                    .height(150.dp),
                url = gameItem.backgroundImage,
            )

            CardDataSection(gameItem)
        }
    }
}

@SuppressLint("CheckResult")
@Composable
private fun GameImage(
    modifier: Modifier,
    url: String
) {
    Box(
        modifier = modifier
    ){
        GlideImage(
            modifier = Modifier
                .fillMaxSize(),
            model = url,
            contentDescription = "Game image"
        ) {
            it.diskCacheStrategy(DiskCacheStrategy.RESOURCE)
            it.optionalCenterCrop()
        }
    }
}

@Preview
@Composable
fun GameCardPreview() {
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

        GameCard(
            gameItem = GameItem(
                id = 1,
                name = "Red Dead Redemption 2",
                backgroundImage = "https://image.api.playstation.com/vulcan/img/rnd/202011/1215/WyHa1BM3ISDVqYSEUMB9VZJs.png?w=440",
                releasedDate = "01/01/2020",
                rating = 4.5,
                platforms = platforms
            ),
            onItemClick = {}
        )
    }
}