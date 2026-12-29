package com.elmoshy.aetoolbox.core

import com.elmoshy.aetoolbox.core.shell.FailureWords
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FailureWordsTest {
    @Test
    fun detectsFailureWordsCaseInsensitive() {
        assertTrue(FailureWords.hasFailure("Command failed"))
        assertTrue(FailureWords.hasFailure("SecurityException: denied"))
        assertFalse(FailureWords.hasFailure("Success"))
    }
}
