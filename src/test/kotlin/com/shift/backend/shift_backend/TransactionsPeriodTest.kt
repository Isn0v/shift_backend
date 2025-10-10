package com.shift.backend.shift_backend

import com.shift.backend.shift_backend.database.PeriodType
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.time.LocalDateTime

class TransactionsPeriodTest {

    @Test
    fun `one point - one result`() {
        val points = listOf(
            LocalDateTime.of(2023, 1, 1, 0, 0)
        )
        val periods = findBestPeriods(
            points,
            PeriodType.DAY // assume that the period is day
        )
        assertEquals(1, periods.size)
        assertEquals(points[0].toLocalDate(), periods[0].first.toLocalDate())
    }

    @Test
    fun `one points at one day`() {
        val points = listOf(
            LocalDateTime.of(2023, 1, 1, 10, 0),
            LocalDateTime.of(2023, 1, 1, 15, 30)
        )
        val periods = findBestPeriods(
            points,
            PeriodType.DAY
        )
        assertEquals(1, periods.size)
        // обе транзакции в одном дне
        assertEquals(points[0].toLocalDate(), periods[0].first.toLocalDate())
    }

    @Test
    fun `several points in several days - best day`() {
        val points = listOf(
            LocalDateTime.of(2023, 1, 1, 10, 0),
            LocalDateTime.of(2023, 1, 2, 11, 0),
            LocalDateTime.of(2023, 1, 2, 13, 0),
            LocalDateTime.of(2023, 1, 3, 11, 0)
        )
        val periods = findBestPeriods(
            points,
            PeriodType.DAY
        )
        assertEquals(1, periods.size)
        // second day - max amount of points
        assertEquals(LocalDateTime.of(2023, 1, 2, 0, 0).toLocalDate(), periods[0].first.toLocalDate())
    }

    @Test
    fun `empty points - empty result`() {
        val periods = findBestPeriods(
            emptyList(),
            PeriodType.DAY
        )
        assertEquals(0, periods.size)
    }

    @Test
    fun `several best periods - several returned`() {
        val points = listOf(
            LocalDateTime.of(2023, 1, 1, 10, 0),
            LocalDateTime.of(2023, 1, 2, 11, 0),
            LocalDateTime.of(2023, 1, 2, 13, 0),
            LocalDateTime.of(2023, 1, 5, 9, 0),
            LocalDateTime.of(2023, 1, 5, 20, 0)
        )
        val periods = findBestPeriods(points, PeriodType.DAY)
        // 2 days with max amount of points (2 points)
        assertEquals(2, periods.size)
        val bestDays = periods.map { it.first.toLocalDate() }
        assert(bestDays.contains(LocalDateTime.of(2023, 1, 2, 0, 0).toLocalDate()))
        assert(bestDays.contains(LocalDateTime.of(2023, 1, 5, 0, 0).toLocalDate()))
    }
}