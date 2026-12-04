package com.venice.punch;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class PunchReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) {
        boolean in = i.getBooleanExtra("in", true);
        String now = new SimpleDateFormat("hh:mm a", Locale.US).format(new Date());

        NotificationManager nm = c.getSystemService(NotificationManager.class);
        if (Build.VERSION.SDK_INT >= 26 && nm.getNotificationChannel("att") == null)
            nm.createNotificationChannel(new NotificationChannel("att", "Attendance", NotificationManager.IMPORTANCE_HIGH));

        int icon = c.getResources().getIdentifier("ic_launcher", "mipmap", c.getPackageName());
        if (icon == 0) icon = android.R.drawable.ic_dialog_info;

        Intent real = c.getPackageManager().getLaunchIntentForPackage("com.aakash.myaakashapp");
        if (real == null) real = c.getPackageManager().getLaunchIntentForPackage(c.getPackageName());
        PendingIntent tap = PendingIntent.getActivity(c, 0, real, PendingIntent.FLAG_IMMUTABLE);

        String body = in
            ? "Dear Parent, your ward has entered the Aakash Centre at " + now + "."
            : "Dear Parent, your ward has exited the Aakash Centre at " + now + ".";

        nm.notify(in ? 1 : 2, new NotificationCompat.Builder(c, "att")
            .setSmallIcon(icon).setContentTitle("myAakash").setContentText(body)
            .setStyle(new NotificationCompat.BigTextStyle().bigText(body))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true).setContentIntent(tap).build());
    }
}
