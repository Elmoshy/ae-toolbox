package com.elmoshy.aetoolbox.catalog

import com.elmoshy.aetoolbox.core.shizuku.ShizukuState

enum class AvailabilityReason {
    AVAILABLE,
    TOO_OLD,
    NO_SERVER
}

data class ToolCapability(
    val id: ToolId,
    val nameRes: Int,
    val descriptionRes: Int,
    val minApi: Int,
    val maxKnownApi: Int,
    val needsShell: Boolean,
    val beta: Boolean
) {
    fun availability(sdkInt: Int, serverState: ShizukuState): AvailabilityReason {
        return when {
            sdkInt < minApi -> AvailabilityReason.TOO_OLD
            needsShell && !serverState.canRun -> AvailabilityReason.NO_SERVER
            else -> AvailabilityReason.AVAILABLE
        }
    }
}
