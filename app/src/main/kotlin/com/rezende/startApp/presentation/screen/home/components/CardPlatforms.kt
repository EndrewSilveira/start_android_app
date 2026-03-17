package com.rezende.startApp.presentation.screen.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.rezende.startApp.domain.models.platform.Platforms

@Composable
fun CardPlatforms(
    modifier : Modifier = Modifier,
    size: Dp = 14.dp,
    platforms: List<Platforms>
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        platforms.forEach { platformItem ->
            platformItem.platform.type?.let { platformType ->
                val platformIconPainter = painterResource(platformType.icon)

                Image(
                    modifier = Modifier
                        .size(size),
                    painter = platformIconPainter,
                    contentDescription = "Game Platform: ${platformItem.platform.slug}"
                )
            }
        }
    }
}