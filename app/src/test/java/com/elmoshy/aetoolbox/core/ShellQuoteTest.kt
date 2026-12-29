package com.elmoshy.aetoolbox.core

import com.elmoshy.aetoolbox.core.shell.ShellQuote
import org.junit.Assert.assertEquals
import org.junit.Test

class ShellQuoteTest {
    @Test
    fun quotesSpacesAndSymbols() {
        assertEquals("'hello world'", ShellQuote.quote("hello world"))
        assertEquals("'a'\\''b'", ShellQuote.quote("a'b"))
        assertEquals("'\$HOME'", ShellQuote.quote("\$HOME"))
        assertEquals("''", ShellQuote.quote(""))
    }

    @Test
    fun buildsCommand() {
        assertEquals(
            "cmd appops get '--user' '0' 'com.example.app'",
            ShellQuote.command("cmd appops get", "--user", "0", "com.example.app")
        )
    }
}
