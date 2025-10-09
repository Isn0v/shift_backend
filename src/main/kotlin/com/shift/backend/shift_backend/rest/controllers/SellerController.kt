package com.shift.backend.shift_backend.rest.controllers

import com.shift.backend.shift_backend.rest.SellerTransactionService
import com.shift.backend.shift_backend.database.PeriodType
import com.shift.backend.shift_backend.rest.data.SellerDTO
import io.swagger.v3.oas.annotations.Operation
import jakarta.validation.Valid
import jakarta.validation.constraints.Positive
import org.springframework.web.bind.annotation.*
import java.time.LocalDateTime


@RestController
@RequestMapping("/api/sellers")
class SellerController(val sellerTransactionService: SellerTransactionService) {

    @GetMapping("/")
    fun getAll() = sellerTransactionService.findAllSellers()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long) = sellerTransactionService.findSellerById(id)

    @PostMapping("/")
    fun create(@Valid @RequestBody sellerDTO: SellerDTO) = sellerTransactionService.createSeller(sellerDTO)

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long, @Valid @RequestBody updatedSellerDTO: SellerDTO
    ) = sellerTransactionService.updateSeller(id, updatedSellerDTO)

    // When we delete seller, we don't delete transactions which where related to him
    // Upd. This decision was made due to simplicity of backend logic and can be rewritten if needed
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) = sellerTransactionService.deleteSellerById(id)


    @GetMapping("/top")
    fun findTopSellerForPeriod(@RequestParam period: PeriodType = PeriodType.DAY) =
        sellerTransactionService.findTopSellerForPeriod(period)

    // same as above but with custom period parameter
    @GetMapping("/top/custom")
    fun findTopSellerForCustomPeriod(
        @RequestParam from: LocalDateTime, @RequestParam to: LocalDateTime
    ) = sellerTransactionService.findTopSellerForCustomPeriod(from, to)

    // we allow returning of empty list with OK status code
    // it is still semantically correct
    @GetMapping("/transactions-summary")
    fun findSellersByTransactionSumLessThanForPeriod(
        @RequestParam period: PeriodType = PeriodType.DAY, @RequestParam @Positive maxSum: Long
    ) = sellerTransactionService.findSellersByTransactionSumLessThanForPeriod(period, maxSum)

    // same as above but with custom period parameter
    @GetMapping("/transactions-summary/custom")
    fun findSellersByTransactionSumLessThanForCustomPeriod(
        @RequestParam from: LocalDateTime, @RequestParam to: LocalDateTime, @RequestParam @Positive maxSum: Long
    ) = sellerTransactionService.findSellersByTransactionSumLessThanForCustomPeriod(from, to, maxSum)
}