package com.rezende.startApp.presentation.screen.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.rezende.startApp.util.core.Dimens
import com.rezende.startApp.domain.models.game.GameItem
import com.rezende.startApp.presentation.base_components.IconText
import com.rezende.startApp.util.ExtensionFunctions.Companion.formatDoubleDecimal

@Composable
fun CardDataSection(gameItem: GameItem) {
    val platforms = gameItem.platforms?.mapNotNull { it }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = Dimens.padding8),
        contentAlignment = Alignment.TopStart,
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            platforms?.let {
                CardPlatforms(platforms = it)
            }

            GameTitle(gameItem.name)

            gameItem.rating?.let {
                RatingDivider(it)
            }
        }
    }
}

@Composable
private fun RatingDivider(rating: Double) {
    HorizontalDivider(thickness = 1.dp)
    IconText(
        text = rating.formatDoubleDecimal(),
        icon = Icons.Filled.Star,
        tint = MaterialTheme.colorScheme.tertiary
    )
}

@Composable
private fun GameTitle(name: String) {
    Text(
        text = name,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.tertiary
    )
}