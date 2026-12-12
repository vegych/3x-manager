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
import com.example.ui.i18n.AppLanguage
import java.time.LocalDate
import java.util.Locale

object BillingNotificationManager {
    const val CHANNEL_ID = "billing_reminders"
    const val CHANNEL_NAME = "Напоминания об оплате серверов"

    private fun languageCode(context: Context): String {
        val prefs = context.getSharedPreferences("app_settings", Context.MODE_PRIVATE)
        val name = prefs.getString("app_language", AppLanguage.SYSTEM.name) ?: AppLanguage.SYSTEM.name
        val language = AppLanguage.values().find { it.name == name } ?: AppLanguage.SYSTEM
        return when (language) {
            AppLanguage.RU -> "ru"
            AppLanguage.EN -> "en"
            AppLanguage.ES -> "es"
            AppLanguage.FR -> "fr"
            AppLanguage.DE -> "de"
            AppLanguage.ZH -> "zh"
            AppLanguage.SYSTEM -> {
                val system = Locale.getDefault().language
                if (system in setOf("ru", "es", "fr", "de", "zh")) system else "en"
            }
        }
    }

    private fun channelName(code: String): String = when (code) {
        "ru" -> "Напоминания об оплате серверов"
        "es" -> "Recordatorios de pago de servidores"
        "fr" -> "Rappels de paiement des serveurs"
        "de" -> "Server-Zahlungserinnerungen"
        "zh" -> "服务器付款提醒"
        else -> "Server payment reminders"
    }

    private fun channelDescription(code: String): String = when (code) {
        "ru" -> "Уведомления за 7, 3 и 1 день до окончания срока оплаты или баланса сервера"
        "es" -> "Avisos 7, 3 y 1 día antes del vencimiento del pago o del saldo del servidor"
        "fr" -> "Alertes 7, 3 et 1 jour avant l’échéance de paiement ou le solde du serveur"
        "de" -> "Hinweise 7, 3 und 1 Tag vor Zahlungsfälligkeit oder Server-Guthabenende"
        "zh" -> "在付款到期或服务器余额不足前 7、3、1 天提醒"
        else -> "Reminders 7, 3 and 1 day before payment or server balance expiry"
    }

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val code = languageCode(context)
            val channel = NotificationChannel(
                CHANNEL_ID,
                channelName(code),
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = channelDescription(code)
            }
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun titleFor(code: String, daysLeft: Int, name: String): String = when (code) {
        "ru" -> if (daysLeft == 1) "⚠️ Завтра оплата: $name" else "⏳ Напоминание об оплате: $name"
        "es" -> if (daysLeft == 1) "⚠️ Pago mañana: $name" else "⏳ Recordatorio de pago: $name"
        "fr" -> if (daysLeft == 1) "⚠️ Paiement demain : $name" else "⏳ Rappel de paiement : $name"
        "de" -> if (daysLeft == 1) "⚠️ Zahlung morgen: $name" else "⏳ Zahlungserinnerung: $name"
        "zh" -> if (daysLeft == 1) "⚠️ 明天付款：$name" else "⏳ 付款提醒：$name"
        else -> if (daysLeft == 1) "⚠️ Payment tomorrow: $name" else "⏳ Payment reminder: $name"
    }

    private fun textFor(code: String, daysLeft: Int, name: String): String = when (code) {
        "ru" -> if (daysLeft == 1) {
            "Остался всего 1 день до окончания оплаты сервера «$name»!"
        } else {
            "До даты оплаты сервера «$name» осталось $daysLeft дн."
        }
        "es" -> if (daysLeft == 1) {
            "¡Solo queda 1 día para el pago del servidor «$name»!"
        } else {
            "Faltan $daysLeft días para el pago del servidor «$name»."
        }
        "fr" -> if (daysLeft == 1) {
            "Il ne reste qu’un jour avant le paiement du serveur « $name » !"
        } else {
            "Il reste $daysLeft jours avant le paiement du serveur « $name »."
        }
        "de" -> if (daysLeft == 1) {
            "Nur noch 1 Tag bis zur Zahlung des Servers „$name“!"
        } else {
            "Noch $daysLeft Tage bis zur Zahlung des Servers „$name“."
        }
        "zh" -> if (daysLeft == 1) {
            "距离「$name」付款仅剩 1 天！"
        } else {
            "距离「$name」付款还有 $daysLeft 天。"
        }
        else -> if (daysLeft == 1) {
            "Only 1 day left until payment for server \"$name\"!"
        } else {
            "Payment for server \"$name\" is due in $daysLeft days."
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
        val todayKey = LocalDate.now().toString()
        val code = languageCode(context)

        servers.forEach { server ->
            val status = BillingManager.calculateStatus(server)
            val daysLeft = status.daysLeft ?: return@forEach

            // Trigger notification strictly if daysLeft matches one of thresholdDays configured by user (e.g. 7, 3, 1)
            if (thresholdDays.contains(daysLeft)) {
                // The background worker can run twice on the same day; alert only once per threshold.
                val guardKey = "billing_notified_${server.id}_$daysLeft"
                if (prefs.getString(guardKey, null) == todayKey) return@forEach

                val notifId = (server.id * 1000 + daysLeft).toInt()

                val title = titleFor(code, daysLeft, server.name)
                val text = textFor(code, daysLeft, server.name)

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
