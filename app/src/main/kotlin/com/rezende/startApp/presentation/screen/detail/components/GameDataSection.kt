package com.rezende.startApp.presentation.screen.detail.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rezende.startApp.R
import com.rezende.startApp.presentation.ui.StartAppTheme

@Composable
fun GameDataSection(
    modifier: Modifier = Modifier,
    data: List<List<Map.Entry<Int, String>>>
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(20.dp, Alignment.Start)
    ) {
        data.forEach { group ->
            Column(
                modifier = Modifier
                    .weight(1f),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.Top)
            ) {
                group.forEach { (title, value) ->
                    LabelDataSection(
                        title = stringResource(title),
                        text = value
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun GameDataSectionPreview() {
    StartAppTheme {
        val gameDataMap = mapOf(
            R.string.release_date to "2025-09-25",
            R.string.publisher to "Team Cherry",
            R.string.developer to "Team Cherry",
            R.string.age_rating to "Not rated"
        )

        GameDataSection(data = gameDataMap.entries.chunked(2))
    }
}