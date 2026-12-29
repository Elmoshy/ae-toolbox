package com.elmoshy.aetoolbox.core.log

import android.content.Context
import org.json.JSONObject
import java.io.File

class GrantHistory(private val context: Context) {
    private val lock = Any()
    private val file: File
        get() = File(context.filesDir, "grants.jsonl")
    private val backupFile: File
        get() = File(context.filesDir, "grants.1.jsonl")

    fun record(event: String, serverVersion: Int, uid: Int) {
        val obj = JSONObject()
            .put("ts", System.currentTimeMillis())
            .put("event", event)
            .put("serverVersion", serverVersion)
            .put("uid", uid)
        synchronized(lock) {
            try {
                if (file.exists() && file.length() > MAX_BYTES) {
                    if (backupFile.exists()) backupFile.delete()
                    file.renameTo(backupFile)
                }
                file.appendText(obj.toString() + "\n")
            } catch (_: Throwable) {
            }
        }
    }

    companion object {
        const val MAX_BYTES = 500L * 1024L
    }
}
