package com.example.eposyanduta;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

public class NotificationScheduler {
    private Context context;

    public NotificationScheduler(Context context) {
        this.context = context;
    }

    public void scheduleNotification(long delayMillis) {
        Intent intent = new Intent(context, NotificationReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        if (alarmManager != null) {
            // Menentukan waktu pemicu notifikasi
            long triggerAtMillis = System.currentTimeMillis() + delayMillis; // Notifikasi muncul setelah delay
            alarmManager.set(AlarmManager.RTC_WAKEUP, triggerAtMillis, pendingIntent);
        }
    }
}
