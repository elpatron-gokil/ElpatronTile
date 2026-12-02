package com.elpatron.tile;

import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import java.io.File;

public class RecTileService extends TileService {
    @Override
    public void onStartListening() {
        super.onStartListening();
        updateTileState();
    }

    @Override
    public void onClick() {
        super.onClick();
        try {
            Runtime.getRuntime().exec(new String[]{"su", "-c", "sh /data/adb/modules/elpatron_gamerec/action.sh"}).waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
        updateTileState();
    }

    private void updateTileState() {
        Tile tile = getQsTile();
        if (tile == null) return;
        boolean isRecording = new File("/data/local/tmp/elpatron_rec.pid").exists();
        tile.setState(isRecording ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
        tile.setLabel(isRecording ? "Stop Rec" : "Elpatron Rec");
        tile.updateTile();
    }
}
