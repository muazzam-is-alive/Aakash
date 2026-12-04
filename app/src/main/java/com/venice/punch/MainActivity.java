package com.venice.punch;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        if (Build.VERSION.SDK_INT >= 33) requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1);

        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(56, 120, 56, 56);

        Switch s = new Switch(this);
        s.setText("Bunk today");
        s.setChecked(getSharedPreferences("p", 0).getBoolean("armed", false));
        s.setOnCheckedChangeListener((v, on) -> Punch.arm(this, on));
        l.addView(s);

        TextView t = new TextView(this);
        t.setPadding(0, 40, 0, 40);
        t.setText("In: random 3:55–4:20 PM\nOut: random 7:28–7:40 PM\n\nLeave this switch ON only on days you skip.");
        l.addView(t);

        Button test = new Button(this);
        test.setText("Send a test notification");
        test.setOnClickListener(v -> startService(new android.content.Intent(this, PunchReceiver.class)));
        l.addView(test);
        test.setOnClickListener(v -> sendBroadcast(new android.content.Intent(this, PunchReceiver.class).putExtra("in", true)));

        setContentView(l);
    }
}
