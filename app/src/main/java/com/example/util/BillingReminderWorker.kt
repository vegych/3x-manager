package com.example.util

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.data.billing.BillingManager
import com.example.data.billing.BillingType
import com.example.data.repository.AppRepository
import kotlinx.coroutines.flow.first

/**
 * Periodic background check for server payment reminders.
 *
 * Runs via WorkManager even when the app is closed (subject to the system's battery
 * optimizations). API-backed servers are refreshed at most once per their configured
 * auto-refresh interval, so the notification uses up-to-date days-left values.
 */
class BillingReminderWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val prefs = applicationContext.getSharedPreferences("app_settings", Context.MODE_PRIVATE)
        if (!prefs.getBoolean("billing_notifications_enabled", false)) {
            return Result.success()
        }

        val thresholdDays = prefs.getStringSet("billing_notification_days", setOf("7", "3", "1"))
            ?.mapNotNull { it.toIntOrNull() }
            ?.toSet()
            ?.takeIf { it.isNotEmpty() }
            ?: setOf(7, 3, 1)

        val repository = AppRepository(applicationContext)
        repository.encryptLegacySecrets()
        val now = System.currentTimeMillis()

        val servers = repository.allServers.first().map { server ->
            val isApiBacked = server.billingType == BillingType.TIMEWEB_CLOUD.name ||
                server.billingType == BillingType.SELECTEL.name ||
                server.billingType == BillingType.BEGET.name

            if (!isApiBacked || server.billingApiKey.isBlank() || !server.apiAutoRefreshEnabled) {
                return@map server
            }

            val minIntervalMs = server.apiAutoRefreshIntervalHours.coerceAtLeast(2) * 3_600_000L
            if (now - server.billingLastCheckedAt < minIntervalMs) {
                return@map server
            }

            val result = BillingManager.fetchBillingData(server)
            if (!result.success) {
                // Keep the last cached values; the reminder can still use them.
                return@map server
            }

            val updated = server.copy(
                cachedBalance = result.balance,
                cachedCurrency = result.currency,
                cachedHoursLeft = result.hoursLeft,
                cachedDaysLeft = result.daysLeft,
                billingLastCheckedAt = now
            )
            repository.saveServer(updated)
            updated
        }

        BillingNotificationManager.checkAndNotify(
            context = applicationContext,
            servers = servers,
            enabled = true,
            thresholdDays = thresholdDays
        )
        return Result.success()
    }
}
