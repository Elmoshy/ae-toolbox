package com.elmoshy.aetoolbox.core.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.elmoshy.aetoolbox.core.ui.theme.AeColors
import com.elmoshy.aetoolbox.core.ui.theme.AeDimens
import com.elmoshy.aetoolbox.core.ui.theme.AeType

@Composable
fun AePrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(AeDimens.primaryButtonHeight),
        shape = RoundedCornerShape(AeDimens.radiusButton),
        colors = ButtonDefaults.buttonColors(
            containerColor = AeColors.accent,
            contentColor = AeColors.onAccent,
            disabledContainerColor = AeColors.outline,
            disabledContentColor = AeColors.textDisabled
        )
    ) {
        Text(
            text = text,
            style = AeType.label.copy(fontWeight = FontWeight.SemiBold)
        )
    }
}

@Composable
fun AeTextButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    TextButton(
        onClick = onClick,
        modifier = modifier.height(AeDimens.touchTarget)
    ) {
        Text(
            text = text,
            style = AeType.label,
            color = AeColors.accent
        )
    }
}
