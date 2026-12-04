package com.venice.punch;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import java.util.Calendar;
import java.util.Random;

public final class Punch {
    private static final int IN_A = 955, OUT_A = 1168; // 15:55 and 19:28

    static void arm(Context c, boolean on) {
        c.getSharedPreferences("p", 0).edit().putBoolean("armed", on).apply();
        if (!on) { cancel(c, 1); cancel(c, 2); return; }
        Calendar b = Calendar.getInstance();
        b.set(Calendar.HOUR_OF_DAY, 0); b.set(Calendar.MINUTE, 0);
        b.set(Calendar.SECOND, 0); b.set(Calendar.MILLISECOND, 0);
        long day = b.getTimeInMillis();
        Random r = new Random();
        set(c, day + IN_A  * 60000L + r.nextInt(26) * 60000L + r.nextInt(60) * 1000L, true, 1);
        set(c, day + OUT_A * 60000L + r.nextInt(13) * 60000L + r.nextInt(60) * 1000L, false, 2);
    }

    private static void set(Context c, long at, boolean in, int code) {
        AlarmManager am = c.getSystemService(AlarmManager.class);
        PendingIntent pi = pi(c, in, code);
        try { am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi); }
        catch (SecurityException e) { am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi); }
    }

    private static void cancel(Context c, int code) {
        c.getSystemService(AlarmManager.class).cancel(pi(c, true, code));
    }

    private static PendingIntent pi(Context c, boolean in, int code) {
        Intent i = new Intent(c, PunchReceiver.class).putExtra("in", in);
        return PendingIntent.getBroadcast(c, code, i,
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }
}
