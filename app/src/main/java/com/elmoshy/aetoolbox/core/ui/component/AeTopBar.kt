package com.elmoshy.aetoolbox.core.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.elmoshy.aetoolbox.R
import com.elmoshy.aetoolbox.core.ui.theme.AeColors
import com.elmoshy.aetoolbox.core.ui.theme.AeDimens
import com.elmoshy.aetoolbox.core.ui.theme.AeType

@Composable
fun AeTopBar(
    title: String,
    onBack: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(AeDimens.topBarHeight)
            .background(AeColors.bg)
            .padding(horizontal = AeDimens.pagePadding),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            AeTextButton(
                text = stringResource(R.string.action_back),
                onClick = onBack
            )
        }
        Text(
            text = title,
            style = AeType.title,
            color = AeColors.textPrimary
        )
    }
}
