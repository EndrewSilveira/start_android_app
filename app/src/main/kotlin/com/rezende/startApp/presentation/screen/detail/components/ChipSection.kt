package com.rezende.startApp.presentation.screen.detail.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rezende.startApp.presentation.base_components.TagChip

@Composable
fun ChipSection(
    modifier: Modifier = Modifier,
    sectionTitle: String,
    list: List<String>
) {
    SectionTitled(
        modifier = modifier,
        title = sectionTitle,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onTertiaryContainer
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            list.forEach {
                TagChip(
                    text = it,
                )
            }
        }
    }
}