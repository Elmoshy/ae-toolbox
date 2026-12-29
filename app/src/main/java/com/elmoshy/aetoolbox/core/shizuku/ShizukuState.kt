package com.elmoshy.aetoolbox.core.shizuku

sealed interface ShizukuState {
    val canRun: Boolean
        get() = this is Ready

    data object NotInstalled : ShizukuState
    data object NotRunning : ShizukuState
    data class NoPermission(val permanentlyDenied: Boolean = false) : ShizukuState
    data object Unsupported : ShizukuState
    data class Ready(
        val apiVersion: Int,
        val serverVersion: Int,
        val patchVersion: Int,
        val uid: Int
    ) : ShizukuState
}
