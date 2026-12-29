package com.elmoshy.aetoolbox.core.shizuku

import android.content.Context
import android.content.pm.PackageManager
import com.elmoshy.aetoolbox.core.log.GrantHistory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import rikka.shizuku.Shizuku

class ShizukuGate(
    private val context: Context,
    private val history: GrantHistory
) {
    private val _state = MutableStateFlow<ShizukuState>(ShizukuState.NotInstalled)
    val state: StateFlow<ShizukuState> = _state.asStateFlow()

    private var registered = false

    private val binderReceived = Shizuku.OnBinderReceivedListener {
        val updated = evaluate()
        if (updated is ShizukuState.Ready) {
            history.record("server_started", updated.apiVersion, updated.uid)
        }
    }

    private val binderDead = Shizuku.OnBinderDeadListener {
        _state.value = ShizukuState.NotRunning
        history.record("server_stopped", -1, -1)
    }

    private val permissionResult = Shizuku.OnRequestPermissionResultListener { code, result ->
        if (code != REQUEST_CODE) return@OnRequestPermissionResultListener
        if (result == PackageManager.PERMISSION_GRANTED) {
            val updated = evaluate()
            val version = (updated as? ShizukuState.Ready)?.apiVersion ?: -1
            val uid = (updated as? ShizukuState.Ready)?.uid ?: -1
            history.record("granted", version, uid)
        } else {
            val permanentlyDenied = try {
                !Shizuku.shouldShowRequestPermissionRationale()
            } catch (_: Throwable) {
                false
            }
            _state.value = ShizukuState.NoPermission(permanentlyDenied)
            history.record("permission_denied", -1, -1)
        }
    }

    fun register() {
        if (registered) return
        registered = true
        Shizuku.addBinderReceivedListenerSticky(binderReceived)
        Shizuku.addBinderDeadListener(binderDead)
        Shizuku.addRequestPermissionResultListener(permissionResult)
    }

    fun evaluate(): ShizukuState {
        val installed = isServerInstalled()
        val next = if (!installed) {
            ShizukuState.NotInstalled
        } else if (!Shizuku.pingBinder()) {
            ShizukuState.NotRunning
        } else {
            try {
                val preV11 = Shizuku.isPreV11()
                val version = Shizuku.getVersion()
                if (preV11 || version < MIN_API_VERSION) {
                    ShizukuState.Unsupported
                } else if (Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
                    ShizukuState.NoPermission(false)
                } else {
                    ShizukuState.Ready(
                        apiVersion = version,
                        serverVersion = Shizuku.getLatestServiceVersion(),
                        patchVersion = Shizuku.getServerPatchVersion(),
                        uid = Shizuku.getUid()
                    )
                }
            } catch (_: Throwable) {
                ShizukuState.NotRunning
            }
        }
        val previous = _state.value
        _state.value = next
        if (previous is ShizukuState.Ready && next is ShizukuState.NoPermission) {
            history.record("revoked", -1, -1)
        }
        return next
    }

    fun requestPermission() {
        if (!Shizuku.pingBinder()) {
            _state.value = ShizukuState.NotRunning
            return
        }
        try {
            if (Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
                Shizuku.requestPermission(REQUEST_CODE)
            } else {
                evaluate()
            }
        } catch (_: Throwable) {
            _state.value = ShizukuState.NotRunning
        }
    }

    private fun isServerInstalled(): Boolean {
        return try {
            context.packageManager.getPackageInfo(ServerLauncher.SERVER_PACKAGE, 0)
            true
        } catch (_: PackageManager.NameNotFoundException) {
            false
        }
    }

    companion object {
        const val REQUEST_CODE = 4001
        const val MIN_API_VERSION = 10
    }
}
