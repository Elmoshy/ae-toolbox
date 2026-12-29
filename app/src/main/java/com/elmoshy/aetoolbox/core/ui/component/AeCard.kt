package com.elmoshy.aetoolbox.core.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.elmoshy.aetoolbox.core.ui.theme.AeColors
import com.elmoshy.aetoolbox.core.ui.theme.AeDimens

@Composable
fun AeCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(AeDimens.radiusCard)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(AeColors.surface, shape)
            .border(AeDimens.stroke, AeColors.outline, shape)
            .padding(AeDimens.cardPadding),
        content = content
    )
}
