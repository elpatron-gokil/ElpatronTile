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
        try {
            // Jalankan action.sh secara detached agar tidak menahan UI TileService
            Process p = Runtime.getRuntime().exec(new String[]{
                "su", "-c", "nohup sh /data/adb/modules/elpatron_gamerec/action.sh </dev/null >/dev/null 2>&1 &"
            });
            p.waitFor();
            Thread.sleep(400);
        } catch (Exception e) {
            e.printStackTrace();
        }
        updateTileState();
    }

    private void updateTileState() {
        Tile tile = getQsTile();
        if (tile == null) return;
        boolean isRecording = false;
        try {
            // Cek status file PID lewat root shell (menembus sandbox Android 15)
            Process p = Runtime.getRuntime().exec(new String[]{
                "su", "-c", "test -f /data/local/tmp/elpatron_rec.pid"
            });
            isRecording = (p.waitFor() == 0);
        } catch (Exception ignored) {}

        tile.setState(isRecording ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
        tile.setLabel(isRecording ? "Stop Rec" : "Elpatron Rec");
        tile.updateTile();
    }
}
