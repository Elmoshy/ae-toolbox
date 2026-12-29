package com.elmoshy.aetoolbox.core.log

object Redaction {
    private val passwordExtra = Regex("""(--es\s+['"]?password['"]?\s+)(?:'[^']*'|"[^"]*"|\S+)""", RegexOption.IGNORE_CASE)
    private val pskValue = Regex("""(preSharedKey\s*=\s*)\S+""", RegexOption.IGNORE_CASE)

    fun redact(command: String): String {
        var cleaned = passwordExtra.replace(command) { "${it.groupValues[1]}<redacted>" }
        cleaned = pskValue.replace(cleaned) { "${it.groupValues[1]}<redacted>" }
        return cleaned
    }
}
