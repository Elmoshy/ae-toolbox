package com.elmoshy.aetoolbox.core.data

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object SettingsKeys {
    val LANGUAGE = stringPreferencesKey("language")
    val LOG_ENABLED = booleanPreferencesKey("log_enabled")
    val LOG_RETENTION_KB = intPreferencesKey("log_retention_kb")
    val HISTORY_ENABLED = booleanPreferencesKey("history_enabled")
    val BETA_VISIBLE = booleanPreferencesKey("beta_visible")
    val GRID_DENSE = booleanPreferencesKey("grid_dense")
    val HIDING_ACTIVE_MASK = intPreferencesKey("hiding_active_mask")
    val DISPLAY_LAST_OVERRIDE = stringPreferencesKey("display_last_override")
    val ROTATION_LAST_LOCK = intPreferencesKey("rotation_last_lock")
    val INSTALL_FLAGS = stringPreferencesKey("install_flags")
    val LAST_TOOL = stringPreferencesKey("last_tool")
}
