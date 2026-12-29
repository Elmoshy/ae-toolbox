package com.elmoshy.aetoolbox.tile

import android.content.Intent
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import com.elmoshy.aetoolbox.AeApp
import com.elmoshy.aetoolbox.MainActivity
import com.elmoshy.aetoolbox.R
import com.elmoshy.aetoolbox.core.ui.nav.Routes

class ServerTileService : TileService() {
    override fun onStartListening() {
        val state = (application as AeApp).container.gate.evaluate()
        qsTile?.let { tile ->
            tile.label = getString(if (state.canRun) R.string.tile_server_ready else R.string.tile_server_stopped)
            tile.state = if (state.canRun) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
            tile.updateTile()
        }
    }

    override fun onClick() {
        val intent = Intent(this, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            putExtra(Routes.EXTRA_ROUTE, Routes.SERVER)
        }
        startActivityAndCollapse(intent)
    }
}
