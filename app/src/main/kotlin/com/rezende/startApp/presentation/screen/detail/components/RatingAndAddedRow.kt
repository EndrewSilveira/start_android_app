package com.rezende.startApp.presentation.screen.detail.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rezende.startApp.presentation.base_components.IconText
import com.rezende.startApp.presentation.ui.Yellow400
import com.rezende.startApp.util.ExtensionFunctions.Companion.formatDoubleDecimal
import com.rezende.startApp.util.ExtensionFunctions.Companion.formatIntDecimal

@Composable
fun RatingAndAddedRow(
    modifier: Modifier = Modifier,
    rating: Double,
    added: Int
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        IconText(
            text = "${rating.formatDoubleDecimal()} /5",
            icon = Icons.Filled.Star,
            tint = Yellow400
        )

        IconText(
            text = added.formatIntDecimal(),
            icon = Icons.Outlined.Person,
            tint = MaterialTheme.colorScheme.tertiary
        )
    }
}