package com.rezende.startApp.presentation.screen.detail.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun HeaderCarousel(
    modifier: Modifier = Modifier,
    images: List<String>,
    onBack: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
    ) {
        ThumbnailCarousel(images = images)

        RoundedIconButton(
            modifier = Modifier.align(Alignment.TopStart),
            onClick = onBack
        )
    }
}