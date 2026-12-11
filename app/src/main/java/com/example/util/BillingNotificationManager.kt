package com.example.util

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import com.example.data.billing.BillingManager
import com.example.data.db.ServerEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object BillingNotificationManager {
    const val CHANNEL_ID = "billing_reminders"
    const val CHANNEL_NAME = "Напоминания об оплате серверов"

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Уведомления за 7, 3 и 1 день до окончания срока оплаты или баланса сервера"
            }
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun checkAndNotify(
        context: Context,
        servers: List<ServerEntity>,
        enabled: Boolean,
        thresholdDays: Set<Int>
    ) {
        if (!enabled || servers.isEmpty()) return
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) !=
            PackageManager.PERMISSION_GRANTED
        ) {
            return
        }
        createNotificationChannel(context)

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val prefs = context.getSharedPreferences("app_settings", Context.MODE_PRIVATE)
        val todayKey = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

        servers.forEach { server ->
            val status = BillingManager.calculateStatus(server)
            val daysLeft = status.daysLeft ?: return@forEach

            // Trigger notification strictly if daysLeft matches one of thresholdDays configured by user (e.g. 7, 3, 1)
            if (thresholdDays.contains(daysLeft)) {
                // The background worker can run twice on the same day; alert only once per threshold.
                val guardKey = "billing_notified_${server.id}_$daysLeft"
                if (prefs.getString(guardKey, null) == todayKey) return@forEach

                val notifId = (server.id * 1000 + daysLeft).toInt()

                val title = if (daysLeft == 1) {
                    "⚠️ Завтра оплата: ${server.name}"
                } else {
                    "⏳ Напоминание об оплате: ${server.name}"
                }

                val text = if (daysLeft == 1) {
                    "Остался всего 1 день до окончания оплаты сервера «${server.name}»!"
                } else {
                    "До даты оплаты сервера «${server.name}» осталось $daysLeft дн."
                }

                val intent = Intent(context, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                }
                val pendingIntent = PendingIntent.getActivity(
                    context,
                    notifId,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )

                val notif = NotificationCompat.Builder(context, CHANNEL_ID)
                    .setSmallIcon(R.mipmap.ic_launcher)
                    .setContentTitle(title)
                    .setContentText(text)
                    .setStyle(NotificationCompat.BigTextStyle().bigText(text))
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setDefaults(NotificationCompat.DEFAULT_ALL)
                    .setOnlyAlertOnce(true)
                    .setAutoCancel(true)
                    .setContentIntent(pendingIntent)
                    .build()

                try {
                    notificationManager.notify(notifId, notif)
                    prefs.edit().putString(guardKey, todayKey).apply()
                } catch (e: SecurityException) {
                    // Permission not granted
                }
            }
        }
    }
}
