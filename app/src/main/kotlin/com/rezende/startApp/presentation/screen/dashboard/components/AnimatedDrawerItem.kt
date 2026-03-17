package com.rezende.startApp.presentation.screen.dashboard.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.rezende.startApp.domain.models.navigation_icon.NavigationItem
import kotlinx.coroutines.launch

@Composable
fun AnimatedDrawerItem(
    drawerState: DrawerState,
    navigationItem: NavigationItem,
    index: Int,
    onItemClick: () -> Unit
) {
    val scope = rememberCoroutineScope()
    var itemsVisible by remember { mutableStateOf(false) }

    LaunchedEffect(drawerState.targetValue) {
        itemsVisible = drawerState.targetValue == DrawerValue.Open
    }

    AnimatedVisibility(
        visible = itemsVisible,
        enter = enterAnimation(index * 200),
        exit = exitAnimation()
    ) {
        DrawerItem(
            item = navigationItem,
            onItemClick = {
                scope.launch {
                    drawerState.close()
                    onItemClick.invoke()
                }
            }
        )
    }
}

private fun enterAnimation(delay: Int): EnterTransition {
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