package com.elmoshy.aetoolbox.catalog

import com.elmoshy.aetoolbox.R

object ToolCatalog {
    val all: List<ToolCapability> = listOf(
        ToolCapability(ToolId.APP_OPS, R.string.tool_app_ops_name, R.string.tool_app_ops_desc, 30, 36, true, false),
        ToolCapability(ToolId.AUTOSTART, R.string.tool_autostart_name, R.string.tool_autostart_desc, 30, 36, true, false),
        ToolCapability(ToolId.HIDING, R.string.tool_hiding_name, R.string.tool_hiding_desc, 30, 36, true, false),
        ToolCapability(ToolId.FORCE_DARK, R.string.tool_force_dark_name, R.string.tool_force_dark_desc, 30, 36, true, true),
        ToolCapability(ToolId.PERMISSION_HISTORY, R.string.tool_permission_history_name, R.string.tool_permission_history_desc, 30, 36, false, false),
        ToolCapability(ToolId.ACTIVITIES, R.string.tool_activities_name, R.string.tool_activities_desc, 30, 36, true, false),
        ToolCapability(ToolId.DEVICE_INFO, R.string.tool_device_info_name, R.string.tool_device_info_desc, 30, 36, true, false),
        ToolCapability(ToolId.DISPLAY, R.string.tool_display_name, R.string.tool_display_desc, 30, 36, true, false),
        ToolCapability(ToolId.ROTATION, R.string.tool_rotation_name, R.string.tool_rotation_desc, 30, 36, true, true),
        ToolCapability(ToolId.SOUND_LOCK, R.string.tool_sound_lock_name, R.string.tool_sound_lock_desc, 35, 36, true, false),
        ToolCapability(ToolId.POWER, R.string.tool_power_name, R.string.tool_power_desc, 30, 36, true, true),
        ToolCapability(ToolId.PRIVATE_DNS, R.string.tool_private_dns_name, R.string.tool_private_dns_desc, 30, 36, true, false),
        ToolCapability(ToolId.NETWORK_MODE, R.string.tool_network_mode_name, R.string.tool_network_mode_desc, 30, 36, true, true),
        ToolCapability(ToolId.WIFI_PASSWORDS, R.string.tool_wifi_passwords_name, R.string.tool_wifi_passwords_desc, 30, 36, true, true),
        ToolCapability(ToolId.FILES, R.string.tool_files_name, R.string.tool_files_desc, 30, 36, true, false),
        ToolCapability(ToolId.INSTALL, R.string.tool_install_name, R.string.tool_install_desc, 30, 36, true, false),
        ToolCapability(ToolId.ACCESSIBILITY, R.string.tool_accessibility_name, R.string.tool_accessibility_desc, 30, 36, true, false),
        ToolCapability(ToolId.LOG, R.string.tool_log_name, R.string.tool_log_desc, 30, 36, true, false),
        ToolCapability(ToolId.DEVICE_OWNER, R.string.tool_device_owner_name, R.string.tool_device_owner_desc, 30, 36, false, false),
        ToolCapability(ToolId.TILES_WIDGETS, R.string.tool_tiles_widgets_name, R.string.tool_tiles_widgets_desc, 30, 36, false, false)
    )
}
