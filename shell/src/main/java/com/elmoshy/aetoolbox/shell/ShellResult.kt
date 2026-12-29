package com.elmoshy.aetoolbox.shell

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ShellResult(
    val code: Int,
    val out: String,
    val err: String,
    val timedOut: Boolean,
    val truncated: Boolean,
    val durationMs: Long
) : Parcelable
