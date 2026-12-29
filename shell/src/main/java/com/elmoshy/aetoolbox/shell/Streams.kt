package com.elmoshy.aetoolbox.shell

import android.os.ParcelFileDescriptor
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.io.OutputStream
import java.nio.charset.StandardCharsets

internal data class DrainResult(
    val text: String,
    val truncated: Boolean
)

internal object Streams {
    const val MAX_STREAM_BYTES = 256 * 1024

    fun drainCapped(input: InputStream, limit: Int = MAX_STREAM_BYTES): DrainResult {
        val output = ByteArrayOutputStream()
        val buffer = ByteArray(8192)
        var total = 0
        var truncated = false
        while (true) {
            val read = input.read(buffer)
            if (read <= 0) break
            val remaining = limit - total
            if (remaining > 0) {
                val toWrite = minOf(read, remaining)
                output.write(buffer, 0, toWrite)
                total += toWrite
            }
            if (read > remaining) {
                truncated = true
            }
        }
        return DrainResult(String(output.toByteArray(), StandardCharsets.UTF_8), truncated)
    }

    fun copyDescriptorToStream(pfd: ParcelFileDescriptor, target: OutputStream) {
        ParcelFileDescriptor.AutoCloseInputStream(pfd).use { source ->
            target.use { destination ->
                val buffer = ByteArray(16384)
                while (true) {
                    val read = source.read(buffer)
                    if (read <= 0) break
                    destination.write(buffer, 0, read)
                }
                destination.flush()
            }
        }
    }
}
