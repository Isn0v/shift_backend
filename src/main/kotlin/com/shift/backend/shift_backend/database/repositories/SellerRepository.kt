package com.shift.backend.shift_backend.database.repositories

import com.shift.backend.shift_backend.database.entities.Seller
import com.shift.backend.shift_backend.database.entities.Transaction
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDateTime


@Repository
interface SellerRepository : JpaRepository<Seller, Long> {

    // future period interval is allowed (from >= date.now() or to >= date.now())
    // condition (from < to) remains consistent
    @Query(
        "SELECT s FROM transaction t JOIN t.seller s " +
                "WHERE t.transactionDate >= :from AND t.transactionDate < :to " +
                "GROUP BY s " +
                "ORDER BY SUM(t.amount) DESC"
    )
    fun findTopSellersForPeriod(
        @Param("from") from: LocalDateTime,
        @Param("to") to: LocalDateTime
    ): List<Seller>

    // future period interval is allowed (from >= date.now() or to >= date.now())
    // condition (from < to) remains consistent
    @Query(
        "SELECT s FROM transaction t JOIN t.seller s " +
                "WHERE t.transactionDate >= :from AND t.transactionDate < :to " +
                "GROUP BY s " +
                "HAVING SUM(t.amount) < :maxSum"
    )
    fun findSellersByTransactionSumLessThanForPeriod(
        @Param("from") from: LocalDateTime,
        @Param("to") to: LocalDateTime,
        @Param("maxSum") maxSum: Long
    ): List<Seller>

    @Query(
        "SELECT t FROM transaction t " +
                "JOIN t.seller s WHERE s.id = :sellerId " +
                "ORDER BY t.transactionDate ASC"
    )
    fun findTransactionsBySellerIdOrdered(@Param("sellerId") sellerId: Long): List<Transaction>
}