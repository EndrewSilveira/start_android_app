package com.rezende.startApp.presentation.base_components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.rezende.startApp.R
import com.rezende.startApp.presentation.ui.StartAppTheme
import com.rezende.startApp.util.core.Dimens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DefaultAppBar(
    modifier: Modifier = Modifier,
    title: String = "",
    contentDescription: String = stringResource(R.string.menu),
    @DrawableRes navigationIcon: Int = R.drawable.ic_menu,
    onNavigationClick: () -> Unit,
    onFilterClick: () -> Unit
) {
    CenterAlignedTopAppBar(
        modifier = modifier
            .padding(horizontal = Dimens.padding8)
            .fillMaxWidth(),
        navigationIcon = {
            IconButton(
                onClick = { onNavigationClick.invoke() },
            ) {
                Icon(
                    painter = painterResource(navigationIcon),
                    contentDescription = contentDescription,
                )
            }
        },
        actions = {
            IconButton(
                onClick = { onFilterClick.invoke() },
            ) {
                Icon(
                    imageVector = Icons.Filled.FilterList,
                    contentDescription = contentDescription,
                )
            }
        },
        title = {
            Text(
                title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.tertiary
            )
        },
        colors = appBarColors()
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun appBarColors(): TopAppBarColors {
    return TopAppBarColors(
        containerColor = colorResource(R.color.transparent),
        scrolledContainerColor = colorResource(R.color.transparent),
        titleContentColor = colorResource(R.color.white),
        navigationIconContentColor = colorResource(R.color.white),
        actionIconContentColor = colorResource(R.color.white)
    )
}

@Preview
@Composable
fun DefaultAppBarPreview() {
    StartAppTheme {
        DefaultAppBar(
            title = stringResource(R.string.new_and_trending),
            contentDescription = stringResource(R.string.menu),
            navigationIcon = R.drawable.ic_menu,
            onNavigationClick = {},
            onFilterClick = {}
        )
    }
}