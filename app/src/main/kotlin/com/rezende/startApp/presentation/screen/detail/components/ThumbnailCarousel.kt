package com.rezende.startApp.presentation.screen.detail.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.rezende.startApp.presentation.ui.StartAppTheme

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun ThumbnailCarousel(
    modifier: Modifier = Modifier,
    images: List<String>
) {

    val pagerState = rememberPagerState { images.size }

    Column(
        modifier = modifier
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .height(250.dp),
        ) { page ->
            val item = images[page]

            GlideImage(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.tertiaryContainer)
                    .fillMaxSize(),
                model = item,
                contentScale = ContentScale.Crop,
                contentDescription = "Game image ${images.indexOf(item)}"
            )
        }

        ScrollIndicatorRow(
            modifier = Modifier
                .padding(vertical = 8.dp)
                .fillMaxWidth(),
            pagerState = pagerState
        )
    }
}

@Preview
@Composable
private fun ThumbnailCarouselPreview() {
    StartAppTheme {
        ThumbnailCarousel(
            modifier = Modifier,
            images = listOf("")
        )
    }
}