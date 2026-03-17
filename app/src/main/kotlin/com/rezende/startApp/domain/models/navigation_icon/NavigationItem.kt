package com.rezende.startApp.domain.models.navigation_icon

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.rezende.startApp.navigation.Screen
import kotlinx.serialization.Serializable

@Serializable
data class NavigationItem(
    val id: Int,
    @StringRes val title: Int,
    @DrawableRes val icon: Int,
    val screen: Screen,
    val badgeCount: Int? = null,
    var isSelected: Boolean = false
)
