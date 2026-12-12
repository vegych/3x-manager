package com.example

import com.example.data.billing.BillingManager
import com.example.data.db.ServerEntity
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

class BillingManagerTest {

    private val zone = ZoneId.systemDefault()

    private fun atStart(date: LocalDate): Long =
        date.atStartOfDay(zone).toInstant().toEpochMilli()

    private fun dateOf(epochMs: Long): LocalDate =
        Instant.ofEpochMilli(epochMs).atZone(zone).toLocalDate()

    private fun server(
        type: String,
        day: Int = 1,
        interval: Int = 30,
        lastPaid: Long = 0L
    ) = ServerEntity(
        name = "Test",
        host = "127.0.0.1",
        billingType = type,
        billingDayOfMonth = day,
        billingIntervalDays = interval,
        billingLastPaidDate = lastPaid
    )

    @Test
    fun `monthly addPeriod clamps to the last day of a short month`() {
        val base = atStart(LocalDate.of(2026, 1, 31))
        val next = BillingManager.addPeriod(server("MONTHLY_DAY", day = 31), base)
        assertEquals(LocalDate.of(2026, 2, 28), dateOf(next))
    }

    @Test
    fun `monthly addPeriod keeps the configured day`() {
        val base = atStart(LocalDate.of(2026, 1, 31))
        val next = BillingManager.addPeriod(server("MONTHLY_DAY", day = 4), base)
        assertEquals(LocalDate.of(2026, 2, 4), dateOf(next))
    }

    @Test
    fun `interval addPeriod adds exact days`() {
        val base = atStart(LocalDate.of(2026, 1, 31))
        val next = BillingManager.addPeriod(server("INTERVAL_DAYS", interval = 30), base)
        assertEquals(LocalDate.of(2026, 3, 2), dateOf(next))
    }

    @Test
    fun `subtractPeriod is the inverse of addPeriod for intervals`() {
        val base = atStart(LocalDate.of(2026, 3, 2))
        val previous = BillingManager.subtractPeriod(server("INTERVAL_DAYS", interval = 30), base)
        assertEquals(LocalDate.of(2026, 1, 31), dateOf(previous))
    }

    @Test
    fun `calculateStatus counts days until the next interval payment`() {
        val today = LocalDate.now(zone)
        val lastPaid = atStart(today.minusDays(3))
        val status = BillingManager.calculateStatus(
            server("INTERVAL_DAYS", interval = 30, lastPaid = lastPaid)
        )
        assertEquals(27, status.daysLeft)
    }

    @Test
    fun `monthly next due date is in the current month when the day is ahead`() {
        val today = LocalDate.now(zone)
        org.junit.Assume.assumeTrue(today.dayOfMonth < today.lengthOfMonth())
        val targetDay = today.dayOfMonth + 1
        val next = BillingManager.getNextDueDate(server("MONTHLY_DAY", day = targetDay))
        assertEquals(targetDay, next.dayOfMonth)
        assertEquals(today.month, next.month)
    }
}
