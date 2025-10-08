package com.shift.backend.shift_backend.database.repositories

import com.shift.backend.shift_backend.database.entities.Transaction
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TransactionRepository : JpaRepository<Transaction, Long> {
//  TODO  interface TransactionRepository : JpaRepository<Transaction, Long>, RevisionRepository<Transaction, Long, Long> {

    fun findBySellerId(sellerId: Long): List<Transaction>
}