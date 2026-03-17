package com.rezende.startApp.presentation.screen.dashboard.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rezende.startApp.domain.models.navigation_icon.NavigationItem
import com.rezende.startApp.presentation.screen.dashboard.DashboardScreenPreview
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun DashboardModalDrawer(
    drawerState: DrawerState,
    drawerContent: List<NavigationItem>,
    onItemSelected: (NavigationItem) -> Unit,
    content: @Composable () -> Unit
) {
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerContent = {
            DrawerSheet(drawerContent, drawerState, scope) {
                onItemSelected.invoke(it)
            }
        },
        drawerState = drawerState
    ) {
        content()
    }
}

@Composable
private fun DrawerSheet(
    drawerContent: List<NavigationItem>,
    drawerState: DrawerState,
    scope: CoroutineScope,
    onItemSelected: (NavigationItem) -> Unit
) {
    ModalDrawerSheet(
        modifier = Modifier
            .fillMaxWidth(0.70f)
            .fillMaxHeight(),
        drawerContainerColor = MaterialTheme.colorScheme.background
    ) {
        Spacer(modifier = Modifier.height(30.dp))

        drawerContent.forEachIndexed { index, navigationItem ->
            AnimatedDrawerItem(
                drawerState = drawerState,
                navigationItem = navigationItem,
                index = index,
                onItemClick = {
                    scope.launch {
                        drawerState.close()
                        onItemSelected.invoke(navigationItem)
                    }
                }
            )
        }
    }
}

@Preview
@Composable
fun DashboardModalDrawerPreview() {
    DashboardScreenPreview(defaultState = DrawerValue.Open)
}