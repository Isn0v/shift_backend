package com.shift.backend.shift_backend.rest.data

import com.shift.backend.shift_backend.database.entities.Seller
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.time.LocalDateTime

data class SellerDTO(
    @field:NotBlank(message = "Name must not be blank")
    val name: String = "",

    @field:Email(message = "Contact info must be a valid email")
    val contactInfo: String = "",

    // we allow to set future dates, which means registrationDate >= date.now()
    @field:NotNull(message = "Seller registration date must be set")
    val registrationDate: LocalDateTime = LocalDateTime.now()
) {
    companion object {
        fun fromSeller(seller: Seller) = SellerDTO(
            name = seller.name,
            contactInfo = seller.contactInfo,
            registrationDate = seller.registrationDate
        )

        fun toSeller(sellerDTO: SellerDTO) = Seller(
            name = sellerDTO.name,
            contactInfo = sellerDTO.contactInfo,
            registrationDate = sellerDTO.registrationDate
        )
    }
}