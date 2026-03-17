package com.rezende.startApp.presentation.screen.detail.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ScrollIndicatorRow(
    modifier: Modifier,
    pagerState: PagerState
) {
    val selectedTheme = MaterialTheme.colorScheme.primary
    val unselectedTheme = MaterialTheme.colorScheme.tertiaryContainer

    val indicatorScrollState = rememberLazyListState()

    LaunchedEffect(key1 = pagerState.currentPage, block = {
        val currentPage = pagerState.currentPage
        val size = indicatorScrollState.layoutInfo.visibleItemsInfo.size

        val lastVisibleIndex =
            indicatorScrollState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
        val firstVisibleItemIndex = indicatorScrollState.firstVisibleItemIndex

        if (currentPage > lastVisibleIndex - 1) {
            indicatorScrollState.animateScrollToItem(currentPage - size + 2)
        } else if (currentPage <= firstVisibleItemIndex + 1) {
            indicatorScrollState.animateScrollToItem((currentPage - 1).coerceAtLeast(0))
        }
    })

    LazyRow(
        state = indicatorScrollState,
        modifier = modifier,
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(pagerState.pageCount) { iteration ->
            val color = if (pagerState.currentPage == iteration) selectedTheme else unselectedTheme
            val itemWidth = if (pagerState.currentPage == iteration) 18.dp else 8.dp

            item(key = "item$iteration") {
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(width = itemWidth, height = 8.dp)
                        .background(color = color, shape = CircleShape)
                )
            }
        }
    }
}