package com.shift.backend.shift_backend.database

import io.swagger.v3.oas.annotations.media.Schema

enum class PaymentType {
    @Schema(description = "Cash payment")
    CASH,

    @Schema(description = "Card Payment")
    CARD,

    @Schema(description = "Transfer payment")
    TRANSFER
}