package com.rezende.startApp.presentation.base_components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.rezende.startApp.R
import com.rezende.startApp.util.core.Dimens

@Composable
fun RetryButton(
    onRetry: () -> Unit
) {
    Button(
        modifier = Modifier
            .padding(Dimens.padding8),
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary// Text color
        ),
        contentPadding = PaddingValues(horizontal = Dimens.padding16Default),
        onClick = {
            onRetry.invoke()
        },
    ) {
        Text(
            text = stringResource(R.string.reload),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.tertiary
        )
        Spacer(modifier = Modifier.width(Dimens.padding8))
        Icon(
            modifier = Modifier.size(20.dp),
            imageVector = Icons.Default.Refresh,
            contentDescription = "Refresh",
            tint = MaterialTheme.colorScheme.tertiary
        )
    }
}