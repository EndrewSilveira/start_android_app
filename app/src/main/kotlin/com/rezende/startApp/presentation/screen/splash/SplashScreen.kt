package com.rezende.startApp.presentation.screen.splash

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.rezende.startApp.R
import com.rezende.startApp.navigation.Screen
import com.rezende.startApp.presentation.ui.StartAppTheme
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController, viewModel: SplashViewModel = hiltViewModel()) {

    LaunchedEffect(Unit) {
        delay(2000)
        navigateToHomeScreen(navController)
    }

    Logo()
}

@Composable
fun Logo() {
    val value by infiniteAnimation()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.black_600))
            .graphicsLayer {
                scaleX = value
                scaleY = value
            },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.ic_controller),
            contentDescription = stringResource(id = R.string.app_name),
            modifier = Modifier
                .size(width = 100.dp, height = 100.dp),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun infiniteAnimation(): State<Float> {
    return rememberInfiniteTransition().animateFloat(
        initialValue = 1f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 600,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Reverse
        )
    )
}

private fun navigateToHomeScreen(navController: NavController) {
    navController.navigate(Screen.Dashboard) {
        popUpTo(Screen.Splash) { inclusive = true }
    }
}

@Preview
@Composable
fun ScreenPreview() {
    StartAppTheme {
        Logo()
    }
}