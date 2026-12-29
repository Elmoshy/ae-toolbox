package com.elmoshy.aetoolbox.core

import com.elmoshy.aetoolbox.core.log.Redaction
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RedactionTest {
    @Test
    fun stripsPasswordExtra() {
        val raw = "am start --es password 'secretValue123'"
        val redacted = Redaction.redact(raw)
        assertFalse(redacted.contains("secretValue123"))
        assertTrue(redacted.contains("<redacted>"))
    }
}
