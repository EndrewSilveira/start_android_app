package com.rezende.startApp.base

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import com.rezende.startApp.presentation.ui.StartAppTheme

abstract class BaseActivity : ComponentActivity() {
    abstract val viewModel: BaseViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            StartAppTheme {
                ScreenContent()
            }
        }
    }

    @Composable
    abstract fun ScreenContent()
}