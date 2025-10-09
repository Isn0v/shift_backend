package com.shift.backend.shift_backend.rest.controllers

import com.shift.backend.shift_backend.rest.SellerTransactionService
import com.shift.backend.shift_backend.rest.data.TransactionDTO
import io.swagger.v3.oas.annotations.Operation
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/transactions")
class TransactionController(
    final val sellerTransactionService: SellerTransactionService
) {
    @GetMapping("/")
    @Operation(
        summary = "List of transactions", description = "Get list of all transactions", tags = ["transaction"]
    )
    fun findAll() = sellerTransactionService.findAllTransactions()

    @GetMapping("/{id}")
    @Operation(
        summary = "Transaction by id", description = "Get transaction by specified id", tags = ["transaction"]
    )
    fun findById(@PathVariable id: Long) = sellerTransactionService.findTransactionById(id)

    @PostMapping("/")
    // TODO user can specify only seller.id without entire seller request body (fix logic or structure of TransactionDTO)
    @Operation(
        summary = "Create transaction ",
        description = "Creates transaction. To refer to existed seller, " +
                "seller.id must be specified and other SellerDTO fields will be ignored, " +
                "otherwise specify all SellerDTO fields without seller.id to create new seller",
        tags = ["transaction"]
    )
    fun create(@Valid @RequestBody transactionDTO: TransactionDTO) =
        sellerTransactionService.createTransaction(transactionDTO)

    @Operation(
        summary = "Seller transactions",
        description = "Get transactions of seller by specified seller id",
        tags = ["transaction", "seller"]
    )
    @GetMapping("/seller/{id}")
    fun findBySellerId(@PathVariable id: Long) = sellerTransactionService.findTransactionsBySellerId(id)

}