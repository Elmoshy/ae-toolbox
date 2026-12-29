package com.elmoshy.aetoolbox.feature.home

import android.os.Build
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.elmoshy.aetoolbox.R
import com.elmoshy.aetoolbox.catalog.ToolCatalog
import com.elmoshy.aetoolbox.catalog.ToolId
import com.elmoshy.aetoolbox.core.shizuku.ShizukuState
import com.elmoshy.aetoolbox.core.ui.ServerBanner
import com.elmoshy.aetoolbox.core.ui.theme.AeColors
import com.elmoshy.aetoolbox.core.ui.theme.AeDimens
import com.elmoshy.aetoolbox.core.ui.theme.AeType

@Composable
fun HomeScreen(
    catalog: ToolCatalog,
    serverState: ShizukuState,
    onOpenServer: () -> Unit,
    onRequestPermission: () -> Unit,
    onToolClick: (ToolId) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(AeDimens.pagePadding),
        verticalArrangement = Arrangement.spacedBy(AeDimens.cardGap)
    ) {
        item {
            Text(
                text = stringResource(R.string.app_name),
                style = AeType.display,
                color = AeColors.textPrimary
            )
        }
        if (!serverState.canRun) {
            item {
                ServerBanner(
                    state = serverState,
                    onRequestPermission = onRequestPermission
                )
            }
        }
        items(catalog.all, key = { it.id.name }) { capability ->
            ToolTile(
                capability = capability,
                reason = capability.availability(Build.VERSION.SDK_INT, serverState),
                onClick = { onToolClick(capability.id) }
            )
        }
    }
}
