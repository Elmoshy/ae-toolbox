package com.elmoshy.aetoolbox.feature.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.elmoshy.aetoolbox.catalog.AvailabilityReason
import com.elmoshy.aetoolbox.catalog.ToolCapability
import com.elmoshy.aetoolbox.core.ui.component.AeBetaChip
import com.elmoshy.aetoolbox.core.ui.component.AeCard
import com.elmoshy.aetoolbox.core.ui.theme.AeColors
import com.elmoshy.aetoolbox.core.ui.theme.AeType

@Composable
fun ToolTile(
    capability: ToolCapability,
    reason: AvailabilityReason,
    onClick: () -> Unit
) {
    val enabled = reason == AvailabilityReason.AVAILABLE
    AeCard(
        modifier = Modifier
            .alpha(if (enabled) 1f else 0.45f)
            .clickable(enabled = enabled, onClick = onClick)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(capability.nameRes),
                style = AeType.title,
                color = AeColors.textPrimary
            )
            if (capability.beta) {
                AeBetaChip()
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = stringResource(capability.descriptionRes),
            style = AeType.label,
            color = AeColors.textSecondary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}
