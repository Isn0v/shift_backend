package com.shift.backend.shift_backend.rest

import com.shift.backend.shift_backend.database.PaymentType
import com.shift.backend.shift_backend.database.entities.Seller
import com.shift.backend.shift_backend.database.entities.Transaction
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.time.LocalDateTime

data class TransactionDTO(
    @field:NotNull(message = "Transaction must have a relation with seller")
    val seller: Seller? = null,

    @field:Positive(message = "Transaction amount must be positive")
    val amount: Double = 0.0,

    @field:NotNull(message = "Transaction payment type must be set")
    val paymentType: PaymentType? = null,

    @field:NotNull(message = "Transaction registration date must be set")
    val transactionDate: LocalDateTime = LocalDateTime.now()
) {
    companion object {
        fun fromTransaction(transaction: Transaction) = TransactionDTO(
            seller = transaction.seller,
            amount = transaction.amount,
            paymentType = transaction.paymentType,
            transactionDate = transaction.transactionDate
        )

        fun toTransaction(transactionDTO: TransactionDTO) = Transaction(
            seller = transactionDTO.seller,
            amount = transactionDTO.amount,
            paymentType = transactionDTO.paymentType,
            transactionDate = transactionDTO.transactionDate
        )
    }
}
