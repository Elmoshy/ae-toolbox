package com.elmoshy.aetoolbox.shell

import android.content.Context
import android.os.ParcelFileDescriptor
import android.os.Process
import androidx.annotation.Keep
import java.io.File
import java.util.concurrent.TimeUnit
import kotlin.system.exitProcess

class UserService : IUserService.Stub {

    constructor()

    @Keep
    constructor(context: Context)

    override fun destroy() {
        exitProcess(0)
    }

    override fun exit() {
        destroy()
    }

    override fun exec(command: String, timeoutMs: Int): ShellResult {
        return runCommand(command, null, timeoutMs)
    }

    override fun execWithInput(
        command: String,
        input: ParcelFileDescriptor,
        timeoutMs: Int
    ): ShellResult {
        return runCommand(command, input, timeoutMs)
    }

    override fun openRead(path: String): ParcelFileDescriptor? {
        return try {
            ParcelFileDescriptor.open(File(path), ParcelFileDescriptor.MODE_READ_ONLY)
        } catch (_: Throwable) {
            null
        }
    }

    override fun openWrite(path: String, append: Boolean): ParcelFileDescriptor? {
        return try {
            val mode = ParcelFileDescriptor.MODE_WRITE_ONLY or
                ParcelFileDescriptor.MODE_CREATE or
                if (append) ParcelFileDescriptor.MODE_APPEND else ParcelFileDescriptor.MODE_TRUNCATE
            ParcelFileDescriptor.open(File(path), mode)
        } catch (_: Throwable) {
            null
        }
    }

    override fun uid(): Int = Process.myUid()

    override fun isRoot(): Boolean = Process.myUid() == 0

    private fun runCommand(
        command: String,
        input: ParcelFileDescriptor?,
        timeoutMs: Int
    ): ShellResult {
        val started = System.nanoTime()
        return try {
            val process = ProcessBuilder("/system/bin/sh", "-c", command).start()
            var outResult = DrainResult("", false)
            var errResult = DrainResult("", false)
            val outThread = Thread {
                outResult = Streams.drainCapped(process.inputStream)
            }
            val errThread = Thread {
                errResult = Streams.drainCapped(process.errorStream)
            }
            val inThread = input?.let { descriptor ->
                Thread {
                    try {
                        Streams.copyDescriptorToStream(descriptor, process.outputStream)
                    } catch (_: Throwable) {
                        try {
                            process.outputStream.close()
                        } catch (_: Throwable) {
                        }
                    }
                }
            }
            outThread.start()
            errThread.start()
            inThread?.start()
            val safeTimeout = if (timeoutMs > 0) timeoutMs.toLong() else 10_000L
            val finished = process.waitFor(safeTimeout, TimeUnit.MILLISECONDS)
            val timedOut = !finished
            if (timedOut) {
                process.destroyForcibly()
                process.waitFor()
            }
            inThread?.join(2000L)
            outThread.join(2000L)
            errThread.join(2000L)
            val elapsedMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - started)
            ShellResult(
                code = if (timedOut) -1 else process.exitValue(),
                out = outResult.text,
                err = errResult.text,
                timedOut = timedOut,
                truncated = outResult.truncated || errResult.truncated,
                durationMs = elapsedMs
            )
        } catch (error: Throwable) {
            val elapsedMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - started)
            ShellResult(
                code = -1,
                out = "",
                err = error.message.orEmpty(),
                timedOut = false,
                truncated = false,
                durationMs = elapsedMs
            )
        }
    }
}
