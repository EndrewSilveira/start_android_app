package com.rezende.startApp.presentation.ui

import android.app.Activity
import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Purple500,
    secondary = Purple900,
    tertiary = Color.White,
    background = Black700,
    onBackground = Black600,
    tertiaryContainer = Black400,
    onTertiaryContainer = Gray200,
    onTertiary = Gray400
)

private val LightColorScheme = lightColorScheme(
    primary = Orange600,
    secondary = Orange900,
    tertiary = Black700,
    background = Gray100,
    onBackground = Gray200,
    tertiaryContainer = Gray400,
    onTertiaryContainer = Gray300,
    onTertiary = Black400
)

@Composable
fun StartAppTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) DarkColorScheme else LightColorScheme
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = if (darkTheme) Black700.toArgb() else Gray100.toArgb()
            window.navigationBarColor = if (darkTheme) Black700.toArgb() else Gray100.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}