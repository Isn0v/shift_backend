package com.shift.backend.shift_backend.database

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDate
import java.time.LocalDate.now
import java.time.LocalDateTime

enum class PeriodType {
    @Schema(description = "Period from the start of current day till its end")
    DAY {
        override fun getDateInterval(): Pair<LocalDateTime, LocalDateTime> {
            val start = now().atStartOfDay()
            return start to start.plusDays(1)
        }
    },

    @Schema(description = "Period from the start of current month till its end")
    MONTH {
        override fun getDateInterval(): Pair<LocalDateTime, LocalDateTime> {
            val start = now().withDayOfMonth(1).atStartOfDay()
            return start to start.plusMonths(1)
        }
    },

    @Schema(description = "Period from the start of current quarter till its end")
    QUARTER {
        override fun getDateInterval(): Pair<LocalDateTime, LocalDateTime> {
            val q = ((now().monthValue - 1) / 3) + 1
            val start = LocalDate.of(now().year, (q - 1) * 3 + 1, 1).atStartOfDay()
            return start to start.plusMonths(3)
        }
    },

    @Schema(description = "Period from the start of year till its end")
    YEAR {
        override fun getDateInterval(): Pair<LocalDateTime, LocalDateTime> {
            val start = now().withDayOfYear(1).atStartOfDay()
            return start to start.plusYears(1)
        }
    };

    abstract fun getDateInterval(): Pair<LocalDateTime, LocalDateTime>
}
