package com.elmoshy.aetoolbox.core.log

data class ToolLogEntry(
    val timestampMs: Long,
    val level: String,
    val toolId: String,
    val command: String,
    val exitCode: Int,
    val durationMs: Long
)
