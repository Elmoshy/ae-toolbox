package com.elmoshy.aetoolbox.core.shell

import android.content.ComponentName
import android.content.ServiceConnection
import android.os.DeadObjectException
import android.os.IBinder
import android.os.ParcelFileDescriptor
import android.os.RemoteException
import com.elmoshy.aetoolbox.BuildConfig
import com.elmoshy.aetoolbox.core.log.ToolLog
import com.elmoshy.aetoolbox.core.shizuku.ShizukuGate
import com.elmoshy.aetoolbox.core.shizuku.ShizukuState
import com.elmoshy.aetoolbox.shell.IUserService
import com.elmoshy.aetoolbox.shell.UserService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import rikka.shizuku.Shizuku

sealed interface BindState {
    data object Idle : BindState
    data object Binding : BindState
    data object Ready : BindState
    data class Failed(val reason: String) : BindState
}

class ShellRunner(
    private val gate: ShizukuGate,
    private val log: ToolLog
) {
    private val mutex = Mutex()
    private val _bindState = MutableStateFlow<BindState>(BindState.Idle)
    val bindState: StateFlow<BindState> = _bindState.asStateFlow()

    @Volatile
    private var service: IUserService? = null

    private val args: Shizuku.UserServiceArgs = Shizuku.UserServiceArgs(
        ComponentName(BuildConfig.APPLICATION_ID, UserService::class.java.name)
    )
        .daemon(false)
        .processNameSuffix("shell")
        .version(BuildConfig.VERSION_CODE)
        .tag("aetoolbox")

    private val connection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, binder: IBinder?) {
            service = IUserService.Stub.asInterface(binder)
            _bindState.value = if (service != null) BindState.Ready else BindState.Failed("null binder")
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            service = null
            _bindState.value = BindState.Idle
        }

        override fun onBindingDied(name: ComponentName?) {
            service = null
            _bindState.value = BindState.Idle
        }

        override fun onNullBinding(name: ComponentName?) {
            service = null
            _bindState.value = BindState.Failed("the server returned no service")
        }
    }

    fun bind() {
        val current = gate.state.value
        if (!current.canRun) return
        if (service != null || _bindState.value == BindState.Binding) return
        _bindState.value = BindState.Binding
        try {
            Shizuku.bindUserService(args, connection)
        } catch (error: Throwable) {
            _bindState.value = BindState.Failed(error.message.orEmpty())
        }
    }

    fun unbind() {
        service = null
        _bindState.value = BindState.Idle
        try {
            Shizuku.unbindUserService(args, connection, true)
        } catch (_: Throwable) {
        }
    }

    suspend fun exec(
        toolId: String,
        command: String,
        timeoutMs: Int = 10_000
    ): ShellOutcome = withContext(Dispatchers.IO) {
        mutex.withLock {
            val state = gate.evaluate()
            if (!state.canRun) {
                return@withLock ShellOutcome.Unavailable(state)
            }
            val current = service ?: return@withLock ShellOutcome.Unavailable(ShizukuState.NotRunning)
            try {
                val result = current.exec(command, timeoutMs)
                log.record("I", toolId, command, result.code, result.durationMs)
                when {
                    result.timedOut -> ShellOutcome.TimedOut
                    result.code != 0 -> ShellOutcome.Failed(result.code, result.out, result.err)
                    result.truncated -> ShellOutcome.Truncated(result.out, result.durationMs)
                    else -> ShellOutcome.Ok(result.out, result.durationMs)
                }
            } catch (_: DeadObjectException) {
                service = null
                _bindState.value = BindState.Idle
                log.record("E", toolId, command, -2, 0L)
                ShellOutcome.Unavailable(ShizukuState.NotRunning)
            } catch (_: RemoteException) {
                service = null
                _bindState.value = BindState.Idle
                log.record("E", toolId, command, -2, 0L)
                ShellOutcome.Unavailable(ShizukuState.NotRunning)
            }
        }
    }

    suspend fun openRead(path: String): ParcelFileDescriptor? = withContext(Dispatchers.IO) {
        val current = service ?: return@withContext null
        try {
            current.openRead(path)
        } catch (_: RemoteException) {
            null
        }
    }

    suspend fun openWrite(path: String, append: Boolean): ParcelFileDescriptor? = withContext(Dispatchers.IO) {
        val current = service ?: return@withContext null
        try {
            current.openWrite(path, append)
        } catch (_: RemoteException) {
            null
        }
    }
}
