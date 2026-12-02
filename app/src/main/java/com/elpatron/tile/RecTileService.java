package com.elpatron.tile;

import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;

public class RecTileService extends TileService {
    @Override
    public void onStartListening() {
        super.onStartListening();
        updateTileState();
    }

    @Override
    public void onClick() {
        super.onClick();
        MainActivity.runRootCmd("sh /data/adb/modules/elpatron_gamerec/action.sh");
        try { Thread.sleep(400); } catch (Exception ignored) {}
        updateTileState();
    }

    private void updateTileState() {
        Tile tile = getQsTile();
        if (tile == null) return;
        boolean rec = MainActivity.isRecording();
        tile.setState(rec ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
        tile.setLabel(rec ? "Hentikan" : "Perekam Layar");
        tile.updateTile();
    }
}
