package com.rezende.startApp.presentation.screen.detail.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.rezende.startApp.R

@Composable
fun DescriptionSection(
    modifier: Modifier = Modifier,
    gameDescription: String
) {
    SectionTitled(
        modifier = modifier,
        title = stringResource(R.string.description),
        style = MaterialTheme.typography.headlineSmall
    ) {
        ExpandableText(
            text = gameDescription,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onTertiaryContainer
        )
    }
}