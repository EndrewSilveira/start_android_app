package com.rezende.startApp.presentation.screen.detail.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.rezende.startApp.presentation.ui.StartAppTheme

@Composable
fun SectionTitled(
    modifier: Modifier = Modifier,
    style: TextStyle,
    title: String? =  null,
    size: TextUnit? = null,
    color: Color? = null,
    content: @Composable () -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp, Alignment.Top)
    ) {
        val fontSize = size ?: style.fontSize
        val textColor = color ?: MaterialTheme.colorScheme.onTertiaryContainer

        title?.let {
            Text(
                modifier = Modifier,
                text = it,
                style = style.copy(fontSize = fontSize, color = textColor),
            )
        }

        content()
    }
}

@Preview
@Composable
private fun SectionTitledPreview() {
    StartAppTheme {
        SectionTitled(
            title = "Title",
            style = MaterialTheme.typography.headlineSmall
        ) {
            Box(
                modifier = Modifier
                    .width(50.dp)
                    .height(30.dp)
                    .background(MaterialTheme.colorScheme.background)
            )
        }
    }
}