package com.rezende.startApp.presentation.base_components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rezende.startApp.presentation.ui.StartAppTheme

@Composable
fun TagChip(
    modifier: Modifier = Modifier,
    text: String
) {
    SuggestionChip(
        modifier = modifier,
        shape = CircleShape,
        border = BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.primary
        ),
        onClick = {},
        enabled = false,
        label = {
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.tertiary
            )
        }
    )
}

@Preview
@Composable
private fun DefaultChipPreview() {
    StartAppTheme {
        TagChip(
            text = "Chip"
        )
    }
}