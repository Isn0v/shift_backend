package com.shift.backend.shift_backend.rest.controllers

import com.shift.backend.shift_backend.database.PeriodType
import com.shift.backend.shift_backend.database.entities.Seller
import com.shift.backend.shift_backend.database.repositories.SellerRepository
import jakarta.validation.Valid
import jakarta.validation.constraints.Positive
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException
import java.net.URI
import java.time.LocalDateTime


@RestController
@RequestMapping("/sellers")
class SellerController(private val repository: SellerRepository) {

    @GetMapping("/")
    fun getAll(): List<Seller> = repository.findAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): Seller =
        repository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Seller with id=$id is not found") }

    @PostMapping("/")
    fun create(@Valid @RequestBody seller: Seller): ResponseEntity<Seller> {
        repository.save(seller)
        val sellerUri = URI("/api/sellers/${seller.id}")
        return ResponseEntity.created(sellerUri).build()
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @Valid @RequestBody updatedSeller: Seller
    ): Seller {
        return repository.findById(id).map {
            val updated = it.copy(
                name = updatedSeller.name,
                contactInfo = updatedSeller.contactInfo,
                registrationDate = updatedSeller.registrationDate
            )
            repository.save(updated)
        }.orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Seller with id=$id is not found") }
    }

    // When we delete seller, we don't delete transactions which where related to him
    // Upd. This decision was made due to simplicity of backend logic and can be rewritten if needed
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Seller?> {
        val sellerOption = repository.findById(id)
        if (sellerOption.isEmpty) {
            return ResponseEntity.noContent().build()
        } else {
            repository.deleteById(id)
            return ResponseEntity.ok(sellerOption.get())
        }
    }


    @GetMapping("/top")
    fun findTopSellerForPeriod(@RequestParam period: PeriodType = PeriodType.DAY): ResponseEntity<Seller?> {
        val (from, to) = period.getDateInterval()
        val topSellers = repository.findTopSellersForPeriod(from, to)

        return if (topSellers.isEmpty()) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.ok(topSellers[0])
        }
    }

    // same as above but with custom period parameter
    @GetMapping("/top/custom")
    fun findTopSellerForPeriod(
        @RequestParam from: LocalDateTime,
        @RequestParam to: LocalDateTime
    ): ResponseEntity<Seller?> {
        // from >= to
        if (from.isAfter(to) or from.isEqual(to)) {
            return ResponseEntity.badRequest().build()
        }

        val topSellers = repository.findTopSellersForPeriod(from, to)
        return if (topSellers.isEmpty()) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.ok(topSellers[0])
        }
    }

    // we allow returning of empty list with OK status code
    // it is still semantically correct
    @GetMapping("/transactions-summary")
    fun findSellersByTransactionSumLessThanForPeriod(
        @RequestParam period: PeriodType = PeriodType.DAY,
        @RequestParam @Positive maxSum: Long
    ): List<Seller> {
        val (from, to) = period.getDateInterval()
        return repository.findSellersByTransactionSumLessThanForPeriod(from, to, maxSum)
    }

    // same as above but with custom period parameter
    @GetMapping("/transactions-summary/custom")
    fun findSellersByTransactionSumLessThanForPeriod(
        @RequestParam from: LocalDateTime, @RequestParam to: LocalDateTime,
        @RequestParam @Positive maxSum: Long
    ): ResponseEntity<List<Seller>> {
        // from >= to
        if (from.isAfter(to) or from.isEqual(to)) {
            return ResponseEntity.badRequest().build()
        }

        val ans = repository.findSellersByTransactionSumLessThanForPeriod(from, to, maxSum)
        return ResponseEntity.ok(ans)
    }
}