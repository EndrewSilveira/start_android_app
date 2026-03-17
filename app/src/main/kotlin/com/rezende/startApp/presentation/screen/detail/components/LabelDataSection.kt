package com.rezende.startApp.presentation.screen.detail.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.rezende.startApp.presentation.ui.StartAppTheme

@Composable
fun LabelDataSection(
    modifier: Modifier = Modifier,
    title: String,
    text: String,
) {
    SectionTitled(
        modifier = modifier,
        title = title,
        style = MaterialTheme.typography.headlineSmall
    ) {
        Text(
            text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onTertiary
        )
    }
}

@Preview
@Composable
private fun LabelDataSectionPreview() {
    StartAppTheme {
        LabelDataSection(
            title = "Title",
            text = "Text"
        )
    }
}