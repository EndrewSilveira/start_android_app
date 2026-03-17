package com.rezende.startApp.presentation.screen.detail.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.rezende.startApp.R
import com.rezende.startApp.domain.models.rating.Rating
import com.rezende.startApp.presentation.base_components.CustomLinearFixedProgressBar
import com.rezende.startApp.presentation.ui.StartAppTheme
import java.util.Locale

@Composable
fun RatingsBarSection(
    modifier: Modifier = Modifier,
    ratings: List<Rating>
) {
    SectionTitled(
        modifier = modifier,
        title = stringResource(R.string.reviews),
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onTertiaryContainer
    ) {
        ratings.forEach { rating ->
            SectionTitled(
                title = rating.title?.replaceFirstChar {
                    if (it.isLowerCase()) it.titlecase(
                        Locale.getDefault()
                    ) else it.toString()
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onTertiary
            ) {
                CustomLinearFixedProgressBar(
                    value = (rating.percent ?: 0.0).toInt()
                )
            }
        }
    }
}

@Preview
@Composable
private fun RatingsBarSectionPreview() {
    StartAppTheme {
        RatingsBarSection(
            ratings = listOf(
                Rating(
                    id = 1,
                    title = "Recommended"
                ),
                Rating(
                    id = 2,
                    title = "Not Recommended"
                )
            )
        )
    }
}