package com.rezende.startApp.presentation.screen.dashboard.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rezende.startApp.domain.models.filter.FilterItem
import com.rezende.startApp.presentation.base_components.TagChip
import com.rezende.startApp.presentation.ui.StartAppTheme

@Composable
fun AnimatedFilterContent(
    modifier: Modifier = Modifier,
    filters: List<FilterItem>,
    isExpanded: Boolean = false,
) {
    AnimatedVisibility(
        visible = isExpanded,
        modifier = modifier,
        enter = enterAnimation(),
        exit = exitAnimation(),
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            filters.forEach {
                TagChip(
                    text = stringResource(it.title),
                )
            }
        }
    }
}

private fun enterAnimation(delay: Int = 500): EnterTransition {
    val fadeInTransition = fadeIn(
        animationSpec = tween(
            durationMillis = 300,
            delayMillis = delay
        )
    )

    val slideInTransition = slideInHorizontally(
        initialOffsetX = { -it / 3 },
        animationSpec = tween(
            durationMillis = 400,
            delayMillis = delay
        )
    )

    return fadeInTransition + slideInTransition
}

private fun exitAnimation(): ExitTransition {
    val fadeOutTransition = fadeOut(
        animationSpec = tween(durationMillis = 200)
    )

    val slideOutTransition = slideOutHorizontally(
        targetOffsetX = { -it / 3 },
        animationSpec = tween(durationMillis = 200)
    )

    return fadeOutTransition + slideOutTransition
}

@Preview
@Composable
private fun AnimatedFilterPreview() {
    StartAppTheme {
        AnimatedFilterContent(
            filters = listOf(
                FilterItem.BEST_OF_THE_YEAR,
                FilterItem.POPULAR_LAST_YEAR,
                FilterItem.ALL_TIME,
            ),
            isExpanded = true
        )
    }
}