package com.elmoshy.aetoolbox.core.shell

import com.elmoshy.aetoolbox.core.shizuku.ShizukuState

sealed interface ShellOutcome {
    data class Ok(val out: String, val durationMs: Long) : ShellOutcome
    data class Truncated(val out: String, val durationMs: Long) : ShellOutcome
    data class Failed(val code: Int, val out: String, val err: String) : ShellOutcome
    data object TimedOut : ShellOutcome
    data class Unavailable(val state: ShizukuState) : ShellOutcome
    data class Denied(val command: String) : ShellOutcome
}
