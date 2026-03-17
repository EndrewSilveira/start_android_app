package com.rezende.startApp.domain.use_case.get_navigation_items

import com.rezende.startApp.R
import com.rezende.startApp.domain.models.navigation_icon.NavigationItem
import com.rezende.startApp.navigation.Screen
import javax.inject.Inject

class GetNavigationItemsUseCase @Inject constructor() {

    operator fun invoke(): List<NavigationItem> {
        val items = listOf(
            NavigationItem(
                id = 1,
                title = R.string.new_and_trending,
                icon = R.drawable.ic_fire,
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

        return items
    }
}