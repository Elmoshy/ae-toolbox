package com.elmoshy.aetoolbox.core.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.aeDataStore by preferencesDataStore(name = "ae_toolbox_settings")

class SettingsStore(private val context: Context) {
    val language: Flow<String> = context.aeDataStore.data.map { prefs ->
        prefs[SettingsKeys.LANGUAGE] ?: "system"
    }

    val logEnabled: Flow<Boolean> = context.aeDataStore.data.map { prefs ->
        prefs[SettingsKeys.LOG_ENABLED] ?: false
    }

    val logRetentionKb: Flow<Int> = context.aeDataStore.data.map { prefs ->
        prefs[SettingsKeys.LOG_RETENTION_KB] ?: 500
    }

    suspend fun setLanguage(code: String) {
        context.aeDataStore.edit { it[SettingsKeys.LANGUAGE] = code }
    }

    suspend fun setLogEnabled(enabled: Boolean) {
        context.aeDataStore.edit { it[SettingsKeys.LOG_ENABLED] = enabled }
    }
}
