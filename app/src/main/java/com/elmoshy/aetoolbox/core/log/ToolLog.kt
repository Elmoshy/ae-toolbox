package com.elmoshy.aetoolbox.core.log

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.ArrayDeque

class ToolLog(private val context: Context) {
    private val lock = Any()
    private val buffer = ArrayDeque<ToolLogEntry>()
    private val _entries = MutableStateFlow<List<ToolLogEntry>>(emptyList())
    val entries: StateFlow<List<ToolLogEntry>> = _entries.asStateFlow()

    fun record(level: String, toolId: String, command: String, exitCode: Int, durationMs: Long) {
        val entry = ToolLogEntry(
            timestampMs = System.currentTimeMillis(),
            level = level,
            toolId = toolId,
            command = Redaction.redact(command),
            exitCode = exitCode,
            durationMs = durationMs
        )
        synchronized(lock) {
            buffer.addFirst(entry)
            while (buffer.size > MAX_ENTRIES) {
                buffer.removeLast()
            }
            _entries.value = buffer.toList()
        }
    }

    companion object {
        const val MAX_ENTRIES = 2000
    }
}
