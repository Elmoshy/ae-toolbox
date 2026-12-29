package com.elmoshy.aetoolbox.tile

import android.content.Intent
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import com.elmoshy.aetoolbox.AeApp
import com.elmoshy.aetoolbox.MainActivity
import com.elmoshy.aetoolbox.R
import com.elmoshy.aetoolbox.core.ui.nav.Routes
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DisplayResetTileService : TileService() {
    override fun onStartListening() {
        val ready = (application as AeApp).container.gate.evaluate().canRun
        qsTile?.let { tile ->
            tile.label = getString(if (ready) R.string.tile_display_reset else R.string.tile_no_server)
            tile.state = Tile.STATE_INACTIVE
            tile.updateTile()
        }
    }

    override fun onClick() {
        val container = (application as AeApp).container
        if (!container.gate.evaluate().canRun) {
            val intent = Intent(this, MainActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                putExtra(Routes.EXTRA_ROUTE, Routes.SERVER)
            }
            startActivityAndCollapse(intent)
            return
        }
        CoroutineScope(Dispatchers.IO).launch {
            container.runner.bind()
            container.runner.exec("display", "wm size reset")
            container.runner.exec("display", "wm density reset")
        }
    }
}
