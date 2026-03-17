package com.rezende.startApp.presentation.screen.detail.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rezende.startApp.domain.models.platform.Platform
import com.rezende.startApp.domain.models.platform.Platforms
import com.rezende.startApp.domain.models.platform.PlatformsType
import com.rezende.startApp.presentation.screen.home.components.CardPlatforms
import com.rezende.startApp.presentation.ui.StartAppTheme

@Composable
fun TitleSection(
    modifier: Modifier = Modifier,
    platforms: List<Platforms>,
    title: String,
    rating: Double,
    added: Int,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        CardPlatforms(
            platforms = platforms,
            size = 16.dp
        )

        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.tertiary
        )

        RatingAndAddedRow(
            rating = rating,
            added = added
        )

        Spacer(modifier = Modifier.height(16.dp))

        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Preview
@Composable
private fun TitleSectionPreview() {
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

        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
        ) {
            TitleSection(
                modifier = Modifier
                    .padding(20.dp),
                platforms = platforms,
                title = "Title",
                rating = 4.5,
                added = 1250
            )
        }
    }
}