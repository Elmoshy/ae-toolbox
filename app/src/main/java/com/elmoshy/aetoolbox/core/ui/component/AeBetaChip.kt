package com.elmoshy.aetoolbox.core.ui.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elmoshy.aetoolbox.R
import com.elmoshy.aetoolbox.core.ui.theme.AeColors
import com.elmoshy.aetoolbox.core.ui.theme.AeDimens

@Composable
fun AeBetaChip() {
    Text(
        text = stringResource(R.string.state_beta),
        color = AeColors.warning,
        fontSize = 11.sp,
        modifier = Modifier
            .border(AeDimens.stroke, AeColors.warning, RoundedCornerShape(AeDimens.radiusChip))
            .padding(horizontal = 8.dp, vertical = 2.dp)
    )
}
