package com.elpatron.tile;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private Button btnRec;
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.parseColor("#0D1015"));
        root.setPadding(60, 60, 60, 60);

        TextView title = new TextView(this);
        title.setText("Perekam Layar XOS");
        title.setTextColor(Color.parseColor("#14C764"));
        title.setTextSize(23);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView sub = new TextView(this);
        sub.setText("Mode Performa Tinggi • 120Hz Adaptive Sync");
        sub.setTextColor(Color.parseColor("#8E96A4"));
        sub.setTextSize(13);
        sub.setGravity(Gravity.CENTER);
        sub.setPadding(0, 10, 0, 70);
        root.addView(sub);

        tvStatus = new TextView(this);
        tvStatus.setTextSize(15);
        tvStatus.setGravity(Gravity.CENTER);
        tvStatus.setPadding(0, 0, 0, 40);
        root.addView(tvStatus);

        btnRec = new Button(this);
        btnRec.setTextSize(15);
        btnRec.setTypeface(null, Typeface.BOLD);
        btnRec.setTextColor(Color.WHITE);
        btnRec.setPadding(40, 40, 40, 40);
        btnRec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                runRootCmd("sh /data/adb/modules/elpatron_gamerec/action.sh");
                btnRec.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        refreshUI();
                    }
                }, 450);
            }
        });
        root.addView(btnRec);

        Button btn120 = new Button(this);
        btn120.setText("Kunci Refresh Rate 120Hz (Screen Share)");
        btn120.setTextSize(13);
        btn120.setTextColor(Color.parseColor("#14C764"));
        GradientDrawable bgOutline = new GradientDrawable();
        bgOutline.setColor(Color.parseColor("#161B22"));
        bgOutline.setCornerRadius(30);
        bgOutline.setStroke(3, Color.parseColor("#14C764"));
        btn120.setBackground(bgOutline);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, 40, 0, 0);
        btn120.setLayoutParams(lp);
        btn120.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                runRootCmd("settings put system min_refresh_rate 120.00001; settings put system peak_refresh_rate 120.00001; settings put system tran_refresh_mode 120; settings put system tran_need_recovery_refresh_mode 120");
                Toast.makeText(MainActivity.this, "Layar dikunci pada 120Hz", Toast.LENGTH_SHORT).show();
            }
        });
        root.addView(btn120);

        setContentView(root);
        refreshUI();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshUI();
    }

    private void refreshUI() {
        boolean rec = isRecording();
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(35);
        if (rec) {
            tvStatus.setText("Status: ● Merekam Layar (120Hz Aktif)");
            tvStatus.setTextColor(Color.parseColor("#FF4D4D"));
            btnRec.setText("Hentikan Perekaman");
            bg.setColor(Color.parseColor("#D9383A"));
        } else {
            tvStatus.setText("Status: Siap Merekam");
            tvStatus.setTextColor(Color.parseColor("#A0AAB8"));
            btnRec.setText("Mulai Rekam Layar");
            bg.setColor(Color.parseColor("#14C764"));
        }
        btnRec.setBackground(bg);
    }

    public static boolean isRecording() {
        try {
            Process p = Runtime.getRuntime().exec(new String[]{"su", "-c", "test -f /data/local/tmp/elpatron_rec.pid"});
            return p.waitFor() == 0;
        } catch (Exception e) {
            return false;
        }
    }

    public static void runRootCmd(String cmd) {
        try {
            Runtime.getRuntime().exec(new String[]{"su", "-c", cmd}).waitFor();
        } catch (Exception ignored) {}
    }
}
