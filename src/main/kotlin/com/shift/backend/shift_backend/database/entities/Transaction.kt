package com.shift.backend.shift_backend.database.entities

import com.shift.backend.shift_backend.database.PaymentType
import jakarta.persistence.*
import org.hibernate.envers.Audited
import org.hibernate.envers.NotAudited
import java.time.LocalDateTime

@Entity(name = "transaction")
@Table(name = "transaction")
@Audited
data class Transaction(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    // TODO not serialized in revision
    @NotAudited
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "seller_id"
    )
    val seller: Seller? = null,

    val amount: Double = 0.0,

    @Enumerated(EnumType.STRING)
    val paymentType: PaymentType? = null,

    // we allow to set future dates, which means transactionDate >= date.now()
    val transactionDate: LocalDateTime? = null
)

