package com.elmoshy.aetoolbox.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.elmoshy.aetoolbox.AeApp
import com.elmoshy.aetoolbox.MainActivity
import com.elmoshy.aetoolbox.R
import com.elmoshy.aetoolbox.core.ui.nav.Routes

class ServerWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        manager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        val ready = (context.applicationContext as AeApp).container.gate.evaluate().canRun
        val status = context.getString(if (ready) R.string.tile_server_ready else R.string.tile_server_stopped)
        val intent = Intent(context, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            putExtra(Routes.EXTRA_ROUTE, Routes.SERVER)
        }
        val pending = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        for (id in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.server_widget)
            views.setTextViewText(R.id.widget_status, status)
            views.setOnClickPendingIntent(R.id.widget_root, pending)
            manager.updateAppWidget(id, views)
        }
    }
}
