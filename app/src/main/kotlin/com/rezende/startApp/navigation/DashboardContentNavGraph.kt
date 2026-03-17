package com.rezende.startApp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.rezende.startApp.presentation.screen.dashboard.TestScreen
import com.rezende.startApp.presentation.screen.home.HomeScreen

@Composable
fun DashboardContentNavGraph(
    navController: NavHostController,
    onItemClick: (String) -> Unit = {}
) {

    NavHost(navController = navController, startDestination = Screen.Home) {
        composable<Screen.Home> {
            HomeScreen(navController) {
                onItemClick(it)
            }
        }

        composable<Screen.LastMonth> {
            TestScreen()
        }
    }
}