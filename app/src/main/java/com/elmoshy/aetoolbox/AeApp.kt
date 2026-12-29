package com.elmoshy.aetoolbox

import android.app.Application

class AeApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        container.gate.register()
        container.gate.evaluate()
    }
}
