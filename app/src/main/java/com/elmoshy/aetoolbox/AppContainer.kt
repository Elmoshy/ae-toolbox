package com.elmoshy.aetoolbox

import android.content.Context
import com.elmoshy.aetoolbox.catalog.ToolCatalog
import com.elmoshy.aetoolbox.core.data.SettingsStore
import com.elmoshy.aetoolbox.core.log.GrantHistory
import com.elmoshy.aetoolbox.core.log.ToolLog
import com.elmoshy.aetoolbox.core.shell.ShellRunner
import com.elmoshy.aetoolbox.core.shizuku.ShizukuGate

class AppContainer(context: Context) {
    val appContext: Context = context.applicationContext
    val settings = SettingsStore(appContext)
    val log = ToolLog(appContext)
    val history = GrantHistory(appContext)
    val gate = ShizukuGate(appContext, history)
    val runner = ShellRunner(gate, log)
    val catalog = ToolCatalog
}
