package com.rezende.startApp.presentation.screen.dashboard

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import com.rezende.startApp.base.BaseViewModel
import com.rezende.startApp.domain.models.navigation_icon.NavigationItem
import com.rezende.startApp.domain.use_case.get_navigation_items.GetNavigationItemsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    dispatcher: CoroutineDispatcher,
    private val getNavigationItemsUseCase: GetNavigationItemsUseCase
): BaseViewModel(savedStateHandle, dispatcher) {

    private val _drawerState = mutableStateOf<List<NavigationItem>>(emptyList())
    val drawerState: State<List<NavigationItem>> = _drawerState

    init {
        loadInitialNavigationItems()
    }

    private fun loadInitialNavigationItems() {
        _drawerState.value = getNavigationItemsUseCase.invoke()
    }

    fun updateSelectedItem(clickedItem: NavigationItem) {
        _drawerState.value = _drawerState.value.map {
            it.copy(isSelected = it.screen == clickedItem.screen)
        }
    }

    val navigationItems: List<NavigationItem> = getNavigationItemsUseCase.invoke()
}

