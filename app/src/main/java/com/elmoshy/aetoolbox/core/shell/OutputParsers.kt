package com.elmoshy.aetoolbox.core.shell

object OutputParsers {
    fun firstNonEmptyLine(text: String): String {
        return text.lineSequence().map { it.trim() }.firstOrNull { it.isNotEmpty() }.orEmpty()
    }

    fun isSettingsUnset(raw: String): Boolean {
        return raw.trim() == "null"
    }

    fun parseKeyValues(text: String, separator: Char = ':'): Map<String, String> {
        val map = LinkedHashMap<String, String>()
        for (line in text.lineSequence()) {
            val idx = line.indexOf(separator)
            if (idx <= 0) continue
            val key = line.substring(0, idx).trim()
            val value = line.substring(idx + 1).trim()
            if (key.isNotEmpty()) map[key] = value
        }
        return map
    }
}
