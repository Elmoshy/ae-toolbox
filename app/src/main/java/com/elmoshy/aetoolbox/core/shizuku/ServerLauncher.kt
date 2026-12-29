package com.elmoshy.aetoolbox.core.shizuku

import android.content.Context
import android.content.Intent
import android.net.Uri

object ServerLauncher {
    const val SERVER_PACKAGE = "moe.shizuku.privileged.api"
    const val RELEASES_URL = "https://github.com/Elmoshy/ae-shizuku/releases"

    fun openServer(context: Context): Boolean {
        val launch = context.packageManager.getLaunchIntentForPackage(SERVER_PACKAGE) ?: return false
        launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        return try {
            context.startActivity(launch)
            true
        } catch (_: Throwable) {
            false
        }
    }

    fun openReleases(context: Context) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(RELEASES_URL)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: Throwable) {
        }
    }
}
