package com.shift.backend.shift_backend.database

import io.swagger.v3.oas.annotations.media.Schema
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDate.now
import java.time.LocalDateTime

enum class PeriodType {
    @Schema(description = "Period from the start of current day till its end")
    DAY {
        override fun getDateInterval(localDate: LocalDate): Pair<LocalDateTime, LocalDateTime> =
            this.getStart(localDate) to this.getStart(localDate).plusDays(1)

        override fun getStart(localDate: LocalDate): LocalDateTime = localDate.atStartOfDay()
    },

    @Schema(description = "Period from the start of current month till its end")
    MONTH {
        override fun getDateInterval(localDate: LocalDate): Pair<LocalDateTime, LocalDateTime> =
            this.getStart(localDate) to this.getStart(localDate).plusMonths(1)

        override fun getStart(localDate: LocalDate): LocalDateTime =
            localDate.withDayOfMonth(1).atStartOfDay()
    },

    @Schema(description = "Period from the start of current quarter till its end")
    QUARTER {
        override fun getDateInterval(localDate: LocalDate): Pair<LocalDateTime, LocalDateTime> =
            this.getStart(localDate) to this.getStart(localDate).plusMonths(3)

        override fun getStart(localDate: LocalDate): LocalDateTime {
            val q = ((localDate.monthValue - 1) / 3) + 1
            return LocalDate.of(localDate.year, (q - 1) * 3 + 1, 1).atStartOfDay()
        }
    },

    @Schema(description = "Period from the start of year till its end")
    YEAR {
        override fun getDateInterval(localDate: LocalDate): Pair<LocalDateTime, LocalDateTime> =
            this.getStart(localDate) to this.getStart(localDate).plusYears(1)

        override fun getStart(localDate: LocalDate): LocalDateTime = localDate.withDayOfYear(1).atStartOfDay()
    };

    // from getStart to getStart + period.Duration
    abstract fun getDateInterval(localDate: LocalDate = now()): Pair<LocalDateTime, LocalDateTime>

    // subtracks value from specified time so that the date will be at the start of the current period
    // (start of day, month and so on)
    abstract fun getStart(localDate: LocalDate = now()): LocalDateTime

    fun getDuration(): Duration {
        val (from, to) = this.getDateInterval()
        return Duration.between(from, to)
    }

}
