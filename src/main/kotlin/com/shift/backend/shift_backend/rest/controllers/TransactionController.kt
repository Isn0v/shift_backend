package com.shift.backend.shift_backend.rest.controllers

import com.shift.backend.shift_backend.SellerTransactionService
import com.shift.backend.shift_backend.database.entities.Transaction
import com.shift.backend.shift_backend.rest.TransactionDTO
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/transactions")
class TransactionController(
    final val sellerTransactionService: SellerTransactionService
) {
    @GetMapping("/")
    fun findAll() = sellerTransactionService.findAllTransactions()

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long) = sellerTransactionService.findTransactionById(id)

    @PostMapping("/")
    fun create(@Valid @RequestBody transactionDTO: TransactionDTO) = sellerTransactionService.createTransaction(transactionDTO)

    @GetMapping("/seller/{id}")
    fun findBySellerId(@PathVariable id: Long) = sellerTransactionService.findTransactionsBySellerId(id)

}