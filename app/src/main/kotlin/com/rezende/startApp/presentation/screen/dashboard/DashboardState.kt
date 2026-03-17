package com.rezende.startApp.presentation.screen.dashboard

import com.rezende.startApp.domain.models.navigation_icon.NavigationItem

data class DashboardState (
    val isLoading: Boolean = false,
    val navigationItems: List<NavigationItem> = emptyList()
)