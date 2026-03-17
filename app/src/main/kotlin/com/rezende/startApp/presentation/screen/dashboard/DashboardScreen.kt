package com.rezende.startApp.presentation.screen.dashboard

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.rezende.startApp.R
import com.rezende.startApp.util.core.Dimens
import com.rezende.startApp.domain.models.navigation_icon.NavigationItem
import com.rezende.startApp.navigation.DashboardContentNavGraph
import com.rezende.startApp.navigation.Screen
import com.rezende.startApp.presentation.base_components.DefaultAppBar
import com.rezende.startApp.presentation.screen.dashboard.components.DashboardModalDrawer
import com.rezende.startApp.presentation.ui.StartAppTheme
import kotlinx.coroutines.launch

@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val titleResource = remember { mutableIntStateOf(R.string.new_and_trending) }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val drawerItems by viewModel.drawerState

    val contentNavController = rememberNavController()
    val contentNavBackStackEntry by contentNavController.currentBackStackEntryAsState()
    val currentContentRoute = contentNavBackStackEntry?.destination?.route

    BackHandler {
        (context as? Activity)?.moveTaskToBack(true)
    }

    DashboardModalDrawer(
        drawerState = drawerState,
        drawerContent = drawerItems,
        onItemSelected = { item ->
            viewModel.updateSelectedItem(item)

            if (currentContentRoute != item.screen.toString()) {
                contentNavController.navigate(route = item.screen)
                titleResource.intValue = getAppBarTitle(item.screen.toString())
            }
        }
    ) {
        Scaffold(
            topBar = {
                DefaultAppBar(
                    title = stringResource(titleResource.intValue),
                    onNavigationClick = {
                        scope.launch {
                            drawerState.open()
                        }
                    },
                    onFilterClick = {

                    }
                )
            },
            containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .padding(innerPadding)
            ) {
                DashboardContentNavGraph(contentNavController) {
                    navController.navigate(
                        Screen.DetailScreen(gameId = it)
                    )
                }
            }
        }
    }
}

private fun getAppBarTitle(currentRoute: String?) : Int {
    return when(currentRoute) {
        Screen.LastMonth.toString() -> R.string.last_30_days
        else -> R.string.new_and_trending
    }
}

@Composable
fun TestScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(Dimens.padding16Default),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("NewScreen", style = MaterialTheme.typography.headlineMedium)
    }
}

@Preview
@Composable
fun DashboardScreenPreview(
    defaultState: DrawerValue = DrawerValue.Closed
) {
    StartAppTheme {
        val items = listOf(
            NavigationItem(
                id = 1,
                title = R.string.new_and_trending,
                icon = R.drawable.ic_star_filled,
                screen = Screen.Home,
                isSelected = true
            ),
            NavigationItem(
                id = 2,
                title = R.string.last_30_days,
                icon = R.drawable.ic_star_filled,
                screen = Screen.LastMonth
            ),
        )

        val scope = rememberCoroutineScope()
        val drawerState = rememberDrawerState(initialValue = defaultState)

        DashboardModalDrawer(
            drawerState = drawerState,
            drawerContent = items,
            onItemSelected = {}
        ) {
            Scaffold(
                topBar = {
                    DefaultAppBar(
                        title = stringResource(R.string.new_and_trending),
                        onNavigationClick = {
                            scope.launch {
                                drawerState.open()
                            }
                        },
                        onFilterClick = {

                        }
                    )
                },
                containerColor = MaterialTheme.colorScheme.background
            ) { innerPadding ->
                TestScreen(
                    modifier = Modifier
                        .padding(innerPadding)
                )
            }
        }
    }
}