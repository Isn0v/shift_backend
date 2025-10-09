package com.shift.backend.shift_backend.database.entities

import jakarta.persistence.*
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.time.LocalDateTime

@Entity(name = "seller")
@Table(name = "seller")
//@Audited
data class Seller(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @field:NotBlank(message = "Name must not be blank")
    val name: String = "",

    @field:Email(message = "Contact info must be a valid email")
    val contactInfo: String = "",

    // we allow to set future dates, which means registrationDate >= date.now()
    @field:NotNull(message = "Seller registration date must be set")
    val registrationDate: LocalDateTime = LocalDateTime.now(),

    @OneToMany(mappedBy = "seller", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    val transactions: List<Transaction>? = null
)


