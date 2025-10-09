package com.shift.backend.shift_backend.database.entities

import com.shift.backend.shift_backend.database.PaymentType
import jakarta.persistence.*
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import org.hibernate.annotations.NotFound
import org.hibernate.annotations.NotFoundAction
import java.time.LocalDateTime

@Entity(name = "transaction")
@Table(name = "transaction")
//@Audited
data class Transaction(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(cascade = [CascadeType.ALL]) // we save all sellers related to this transaction before saving the transaction
    @JoinColumn(
        name = "seller_id"
    )
    @NotFound(action = NotFoundAction.IGNORE)
    @field:NotNull(message = "Transaction must have a relation with seller")
    val seller: Seller? = null,

    @field:Positive(message = "Transaction amount must be positive")
    val amount: Double = 0.0,

    @Enumerated(EnumType.STRING)
    @field:NotNull(message = "Transaction payment type must be set")
    val paymentType: PaymentType? = null,

    // we allow to set future dates, which means transactionDate >= date.now()
    @field:NotNull(message = "Transaction registration date must be set")
    val transactionDate: LocalDateTime = LocalDateTime.now()
)

