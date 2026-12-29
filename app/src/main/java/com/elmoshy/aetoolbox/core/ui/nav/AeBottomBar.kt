package com.elmoshy.aetoolbox.core.ui.nav

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
fun AeBottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {
    val items = listOf(
        Routes.HOME to stringResource(R.string.nav_tools),
        Routes.SERVER to stringResource(R.string.nav_server),
        Routes.SETTINGS to stringResource(R.string.nav_settings)
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(AeDimens.bottomBarHeight)
            .background(AeColors.bg)
            .border(AeDimens.stroke, AeColors.outline)
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        for ((route, label) in items) {
            val selected = route == currentRoute
            Column(
                modifier = Modifier
                    .weight(1f)
                    .height(AeDimens.touchTarget)
                    .clickable { onNavigate(route) },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = label,
                    style = AeType.label,
                    color = if (selected) AeColors.accent else AeColors.textSecondary
                )
            }
        }
    }
}
