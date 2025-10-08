package com.shift.backend.shift_backend

import com.shift.backend.shift_backend.database.entities.Transaction
import com.shift.backend.shift_backend.database.repositories.SellerRepository
import com.shift.backend.shift_backend.database.repositories.TransactionRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class SellerTransactionService(
    private val transactionRepository: TransactionRepository,
    private val sellerRepository: SellerRepository
) {
    fun findTransactionsBySellerId(sellerId: Long): List<Transaction> {
        if (!sellerRepository.existsById(sellerId)) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "Seller with id=$sellerId not found")
        }
        return transactionRepository.findBySellerId(sellerId)
    }
}