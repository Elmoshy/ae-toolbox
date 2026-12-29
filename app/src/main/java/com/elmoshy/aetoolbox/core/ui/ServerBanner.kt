package com.elmoshy.aetoolbox.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.elmoshy.aetoolbox.R
import com.elmoshy.aetoolbox.core.shizuku.ServerLauncher
import com.elmoshy.aetoolbox.core.shizuku.ShizukuState
import com.elmoshy.aetoolbox.core.ui.component.AeBanner

@Composable
fun ServerBanner(
    state: ShizukuState,
    onRequestPermission: () -> Unit
) {
    val context = LocalContext.current
    when (state) {
        is ShizukuState.Ready -> Unit
        is ShizukuState.NotInstalled -> AeBanner(
            message = stringResource(R.string.banner_not_installed),
            actionLabel = stringResource(R.string.action_get_server),
            onAction = { ServerLauncher.openReleases(context) }
        )
        is ShizukuState.NotRunning -> AeBanner(
            message = stringResource(R.string.banner_not_running),
            actionLabel = stringResource(R.string.action_open_server),
            onAction = { ServerLauncher.openServer(context) }
        )
        is ShizukuState.NoPermission -> AeBanner(
            message = stringResource(R.string.banner_no_permission),
            actionLabel = stringResource(
                if (state.permanentlyDenied) R.string.action_open_server else R.string.action_grant
            ),
            onAction = {
                if (state.permanentlyDenied) {
                    ServerLauncher.openServer(context)
                } else {
                    onRequestPermission()
                }
            }
        )
        is ShizukuState.Unsupported -> AeBanner(
            message = stringResource(R.string.banner_unsupported)
        )
    }
}
