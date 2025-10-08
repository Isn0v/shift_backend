package com.shift.backend.shift_backend.rest.controllers

import com.shift.backend.shift_backend.SellerTransactionService
import com.shift.backend.shift_backend.database.entities.Transaction
import com.shift.backend.shift_backend.database.repositories.TransactionRepository
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException
import java.net.URI

@RestController
@RequestMapping("/transactions")
class TransactionController(
    final val repository: TransactionRepository, final val sellerTransactionService: SellerTransactionService
) {


    @GetMapping("/")
    fun findAll(): List<Transaction> = repository.findAll()

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long): Transaction = repository.findById(id)
        .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Transaction with id=$id not found") }

    @PostMapping("/")
    fun create(@RequestBody transaction: Transaction): ResponseEntity<Transaction> {
        val transaction = repository.save(transaction)
        val transactionUri = URI("/api/transactions/${transaction.id}")
        return ResponseEntity.created(transactionUri).build()
    }

    @GetMapping("/seller/{id}")
    fun findBySellerId(@PathVariable id: Long): List<Transaction> =
        sellerTransactionService.findTransactionsBySellerId(id)

}