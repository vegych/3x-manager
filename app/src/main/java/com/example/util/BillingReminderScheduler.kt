package com.example.util

import android.content.Context
import androidx.work.BackoffPolicy
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

/**
 * Registers the unique periodic billing-reminder job.
 *
 * WorkManager persists the job across app restarts and reboots, so reminders keep
 * arriving while 3x manager is not running.
 */
object BillingReminderScheduler {
    private const val UNIQUE_WORK_NAME = "billing-reminders-periodic"

    fun schedule(context: Context) {
        val request = PeriodicWorkRequestBuilder<BillingReminderWorker>(12, TimeUnit.HOURS)
            .setInitialDelay(1, TimeUnit.HOURS)
            .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 30, TimeUnit.MINUTES)
            .build()

        WorkManager.getInstance(context.applicationContext).enqueueUniquePeriodicWork(
            UNIQUE_WORK_NAME,
            ExistingPeriodicWorkPolicy.UPDATE,
            request
        )
    }

    fun cancel(context: Context) {
        WorkManager.getInstance(context.applicationContext).cancelUniqueWork(UNIQUE_WORK_NAME)
    }
}
