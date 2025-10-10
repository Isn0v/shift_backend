package com.shift.backend.shift_backend

import com.shift.backend.shift_backend.database.PeriodType
import java.time.LocalDateTime
import java.util.*
import kotlin.math.max

fun findBestPeriods(
    points: List<LocalDateTime>,
    periodType: PeriodType
): List<Pair<LocalDateTime, LocalDateTime>> {
    if (points.isEmpty()) return emptyList()

    // amountOfTransactions: [periodStart1, periodStart2, periodStart3]
    val frequenciesToPeriods = Hashtable<Int, MutableList<LocalDateTime>>()

    val duration = periodType.getDuration()
    val start = periodType.getStart(points.first().toLocalDate())
    val end = periodType.getStart(points.last().toLocalDate()).plus(duration)

    var maxCount = 0
    var pointIndex = 0

    var current = start
    while (current < end) {
        val oldPointIndex = pointIndex
        while (pointIndex < points.size
            && points[pointIndex] < current.plus(duration)
        ) {
            // gather, how many transactions will be within current duration period
            // (from current to current.plus(duration))
            pointIndex++
        }
        if (frequenciesToPeriods[pointIndex - oldPointIndex] == null) {
            frequenciesToPeriods[pointIndex - oldPointIndex] = mutableListOf(current)
        } else {
            frequenciesToPeriods[pointIndex - oldPointIndex]?.add(current)
        }
        maxCount = max(maxCount, pointIndex - oldPointIndex)
        if (pointIndex < points.size) {
            // to transaction dates can be nearby indexes but very far from each other by values
            // we don't want to iterate through each duration period if we know that there were no transactions
            current = periodType.getStart(points[pointIndex].toLocalDate())
        } else {
            break
        }
    }
    return frequenciesToPeriods[maxCount]!!.map { it to it.plus(duration) }
}