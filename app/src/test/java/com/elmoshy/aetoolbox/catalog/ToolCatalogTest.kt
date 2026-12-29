package com.elmoshy.aetoolbox.catalog

import com.elmoshy.aetoolbox.core.shizuku.ShizukuState
import org.junit.Assert.assertEquals
import org.junit.Test

class ToolCatalogTest {
    @Test
    fun catalogHasTwentyTools() {
        assertEquals(20, ToolCatalog.all.size)
    }

    @Test
    fun soundLockRequiresApi35() {
        val soundLock = ToolCatalog.all.first { it.id == ToolId.SOUND_LOCK }
        val ready = ShizukuState.Ready(13, 13, 0, 2000)
        assertEquals(AvailabilityReason.TOO_OLD, soundLock.availability(30, ready))
        assertEquals(AvailabilityReason.TOO_OLD, soundLock.availability(34, ready))
        assertEquals(AvailabilityReason.AVAILABLE, soundLock.availability(35, ready))
    }

    @Test
    fun shellToolsRequireServer() {
        val appOps = ToolCatalog.all.first { it.id == ToolId.APP_OPS }
        assertEquals(AvailabilityReason.NO_SERVER, appOps.availability(32, ShizukuState.NotRunning))
    }
}
