package com.elmoshy.aetoolbox.core.shell

object ShellQuote {
    fun quote(value: String): String {
        return "'" + value.replace("'", "'\\''") + "'"
    }

    fun command(verb: String, vararg args: String): String {
        if (args.isEmpty()) return verb
        return buildString {
            append(verb)
            for (arg in args) {
                append(' ')
                append(quote(arg))
            }
        }
    }
}
