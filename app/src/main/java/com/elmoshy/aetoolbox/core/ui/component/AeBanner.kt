package com.elmoshy.aetoolbox.core.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.elmoshy.aetoolbox.core.ui.theme.AeColors
import com.elmoshy.aetoolbox.core.ui.theme.AeDimens
import com.elmoshy.aetoolbox.core.ui.theme.AeType

@Composable
fun AeBanner(
    message: String,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(AeDimens.radiusCard)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(AeColors.surfaceRaised, shape)
            .border(AeDimens.stroke, AeColors.outline, shape)
            .padding(AeDimens.cardPadding),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = message,
            style = AeType.body,
            color = AeColors.textPrimary,
            modifier = Modifier.weight(1f)
        )
        if (actionLabel != null && onAction != null) {
            AeTextButton(text = actionLabel, onClick = onAction)
        }
    }
}
