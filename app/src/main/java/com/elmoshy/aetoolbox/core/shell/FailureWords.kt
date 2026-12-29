package com.elmoshy.aetoolbox.core.shell

object FailureWords {
    private val markers = listOf("fail", "error", "exception", "denied", "unknown")

    fun hasFailure(output: String): Boolean {
        val lower = output.lowercase()
        return markers.any { lower.contains(it) }
    }
}
