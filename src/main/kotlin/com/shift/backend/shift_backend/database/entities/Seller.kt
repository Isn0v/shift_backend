package com.shift.backend.shift_backend.database.entities

import jakarta.persistence.*
import org.hibernate.envers.Audited
import org.hibernate.envers.NotAudited
import java.time.LocalDateTime

@Entity(name = "seller")
@Table(name = "seller")
@Audited
data class Seller(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val name: String = "",

    val contactInfo: String = "",

    // we allow to set future dates, which means registrationDate >= date.now()
    val registrationDate: LocalDateTime? = null,

    @NotAudited
    @OneToMany(mappedBy = "seller", cascade = [CascadeType.REMOVE], fetch = FetchType.LAZY)
    val transactions: List<Transaction>? = null
)


