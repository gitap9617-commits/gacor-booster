package com.gacor.booster;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);

        layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(25, 35, 25, 25);
        layout.setBackgroundColor(Color.rgb(15,15,15));

        TextView title = new TextView(this);
        title.setText("GACOR BOOSTER PRO");
        title.setTextColor(Color.RED);
        title.setTextSize(27);
        title.setGravity(17);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("\nGAMING PERFORMANCE PANEL\n\nPerangkat: Android\nStatus: Siap digunakan\n");
        info.setTextColor(Color.WHITE);
        info.setTextSize(17);
        layout.addView(info);

        Button boost = new Button(this);
        boost.setText("🚀 BOOST MODE");
        layout.addView(boost);

        boost.setOnClickListener(v -> {
            Toast.makeText(this,
                "BOOST MODE AKTIF!",
                Toast.LENGTH_LONG).show();
        });

        Button game = new Button(this);
        game.setText("🎮 GAME MODE");
        layout.addView(game);

        game.setOnClickListener(v -> {
            startActivity(new android.content.Intent(
                android.provider.Settings.ACTION_SETTINGS));
        });

        Button battery = new Button(this);
        battery.setText("🔋 CEK BATERAI");
        layout.addView(battery);

        battery.setOnClickListener(v -> {
            Intent i = registerReceiver(null,
                new android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED));
            int level = i.getIntExtra("level", 0);
            Toast.makeText(this,
                "Baterai: " + level + "%",
                Toast.LENGTH_LONG).show();
        });

        setContentView(layout);
    }
}
