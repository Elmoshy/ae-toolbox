package com.elmoshy.aetoolbox.feature.server

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.elmoshy.aetoolbox.R
import com.elmoshy.aetoolbox.core.shell.BindState
import com.elmoshy.aetoolbox.core.shell.ShellOutcome
import com.elmoshy.aetoolbox.core.shell.ShellRunner
import com.elmoshy.aetoolbox.core.shizuku.ShizukuGate
import com.elmoshy.aetoolbox.core.shizuku.ShizukuState
import com.elmoshy.aetoolbox.core.ui.ServerBanner
import com.elmoshy.aetoolbox.core.ui.component.AeCard
import com.elmoshy.aetoolbox.core.ui.component.AeCodeBlock
import com.elmoshy.aetoolbox.core.ui.component.AePrimaryButton
import com.elmoshy.aetoolbox.core.ui.theme.AeColors
import com.elmoshy.aetoolbox.core.ui.theme.AeDimens
import com.elmoshy.aetoolbox.core.ui.theme.AeType
import kotlinx.coroutines.launch

@Composable
fun ServerScreen(
    gate: ShizukuGate,
    runner: ShellRunner,
    serverState: ShizukuState,
    bindState: BindState
) {
    val scope = rememberCoroutineScope()
    var idOutput by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AeDimens.pagePadding),
        verticalArrangement = Arrangement.spacedBy(AeDimens.cardGap)
    ) {
        Text(
            text = stringResource(R.string.nav_server),
            style = AeType.display,
            color = AeColors.textPrimary
        )
        ServerBanner(
            state = serverState,
            onRequestPermission = { gate.requestPermission() }
        )
        AeCard {
            val statusText = when (serverState) {
                is ShizukuState.Ready -> stringResource(
                    R.string.server_ready_details,
                    serverState.apiVersion,
                    serverState.serverVersion,
                    serverState.uid
                )
                is ShizukuState.NotInstalled -> stringResource(R.string.banner_not_installed)
                is ShizukuState.NotRunning -> stringResource(R.string.banner_not_running)
                is ShizukuState.NoPermission -> stringResource(R.string.banner_no_permission)
                is ShizukuState.Unsupported -> stringResource(R.string.banner_unsupported)
            }
            Text(
                text = statusText,
                style = AeType.body,
                color = AeColors.textPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            val bindLabel = when (bindState) {
                is BindState.Idle -> stringResource(R.string.bind_idle)
                is BindState.Binding -> stringResource(R.string.bind_binding)
                is BindState.Ready -> stringResource(R.string.bind_ready)
                is BindState.Failed -> stringResource(R.string.bind_failed, bindState.reason)
            }
            Text(
                text = bindLabel,
                style = AeType.label,
                color = AeColors.textSecondary
            )
        }
        AePrimaryButton(
            text = stringResource(R.string.action_run_id),
            enabled = serverState.canRun,
            onClick = {
                scope.launch {
                    runner.bind()
                    idOutput = when (val outcome = runner.exec("server", "id")) {
                        is ShellOutcome.Ok -> outcome.out.trim()
                        is ShellOutcome.Truncated -> outcome.out.trim()
                        is ShellOutcome.Failed -> outcome.err.ifBlank { "code=${outcome.code}" }
                        is ShellOutcome.TimedOut -> "timeout"
                        is ShellOutcome.Unavailable -> "unavailable"
                        is ShellOutcome.Denied -> "denied"
                    }
                }
            }
        )
        if (idOutput.isNotEmpty()) {
            AeCodeBlock(text = idOutput)
        }
    }
}
