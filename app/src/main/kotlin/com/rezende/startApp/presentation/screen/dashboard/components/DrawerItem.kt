package com.rezende.startApp.presentation.screen.dashboard.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rezende.startApp.R
import com.rezende.startApp.domain.models.navigation_icon.NavigationItem
import com.rezende.startApp.navigation.Screen
import com.rezende.startApp.presentation.ui.StartAppTheme
import com.rezende.startApp.util.core.Dimens

@Composable
fun DrawerItem(
    item: NavigationItem,
    onItemClick: () -> Unit
) {
    NavigationDrawerItem(
        modifier = Modifier
            .padding(NavigationDrawerItemDefaults.ItemPadding),
        label = {
            Text(text = stringResource(item.title), style = MaterialTheme.typography.headlineSmall)
        },
        icon = {
            ItemIconCard(
                item = item
            )
        },
        shape = RoundedCornerShape(Dimens.radius10),
        selected = item.isSelected,
        colors = NavigationDrawerItemDefaults.colors(
            selectedContainerColor = Color.Transparent
        ),
        onClick = {
            onItemClick.invoke()
        },
    )
}

@Composable
private fun ItemIconCard(
    modifier: Modifier = Modifier,
    item: NavigationItem
) {
    val iconTint = if (item.isSelected) {
        MaterialTheme.colorScheme.onBackground
    } else {
        MaterialTheme.colorScheme.tertiary
    }

    val containerColor = if (item.isSelected) {
        MaterialTheme.colorScheme.onTertiaryContainer
    } else {
        MaterialTheme.colorScheme.tertiaryContainer
    }

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(Dimens.radius4),
        colors = CardDefaults.cardColors(containerColor = containerColor),
    ) {
        Icon(
            modifier = Modifier
                .padding(Dimens.padding4)
                .size(24.dp),
            imageVector = ImageVector.vectorResource(id = item.icon),
            tint = iconTint,
            contentDescription = stringResource(item.title)
        )
    }
}

@Preview
@Composable
fun DrawerItemPreview() {
    StartAppTheme {
        DrawerItem(
            item = NavigationItem(
                id = 1,
                title = R.string.new_and_trending,
                icon = R.drawable.ic_fire,
                screen = Screen.Home,
                isSelected = true
            )
        ) { }
    }
}