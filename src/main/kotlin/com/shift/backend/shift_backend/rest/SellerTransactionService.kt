package com.shift.backend.shift_backend.rest

import com.shift.backend.shift_backend.database.PeriodType
import com.shift.backend.shift_backend.database.entities.Seller
import com.shift.backend.shift_backend.database.repositories.SellerRepository
import com.shift.backend.shift_backend.database.repositories.TransactionRepository
import com.shift.backend.shift_backend.findBestPeriods
import com.shift.backend.shift_backend.rest.data.SellerDTO
import com.shift.backend.shift_backend.rest.data.TransactionDTO
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException
import java.time.LocalDateTime

@Service
class SellerTransactionService(
    private val transactionRepository: TransactionRepository, private val sellerRepository: SellerRepository
) {

    @Transactional(readOnly = true)
    fun findTransactionsBySellerId(sellerId: Long): ResponseEntity<List<TransactionDTO>> {
        sellerRepository.findById(sellerId).orElseThrow {
            ResponseStatusException(
                HttpStatus.NOT_FOUND, "Seller with id=$sellerId is not found"
            )
        }
        val transactions = sellerRepository.findTransactionsBySellerIdOrdered(sellerId)

        val transactionsDTO = transactions.map { transaction -> TransactionDTO.fromTransaction(transaction) }
        return ResponseEntity.ok(transactionsDTO)
    }

    @Transactional(readOnly = true)
    fun findAllSellers(): ResponseEntity<List<SellerDTO>> {
        val sellers = sellerRepository.findAll()
        val sellersDTO = sellers.map { seller -> SellerDTO.fromSeller(seller) }
        return ResponseEntity.ok(sellersDTO)
    }

    @Transactional(readOnly = true)
    fun findAllTransactions(): ResponseEntity<List<TransactionDTO>> {
        val transactions = transactionRepository.findAll()
        val transactionsDTO = transactions.map { transaction -> TransactionDTO.fromTransaction(transaction) }
        return ResponseEntity.ok(transactionsDTO)
    }

    @Transactional(readOnly = true)
    fun findSellerById(id: Long): ResponseEntity<SellerDTO> {
        val sellerEntity = sellerRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Seller with id=$id is not found") }

        return ResponseEntity.ok(SellerDTO.fromSeller(sellerEntity))
    }

    @Transactional(readOnly = true)
    fun findTransactionById(id: Long): ResponseEntity<TransactionDTO> {
        val transactionEntity = transactionRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Transaction with id=$id not found") }

        return ResponseEntity.ok(TransactionDTO.fromTransaction(transactionEntity))
    }

    fun createSeller(sellerDTO: SellerDTO): ResponseEntity<Any> {
        val seller = SellerDTO.toSeller(sellerDTO)
        sellerRepository.save(seller)
        return ResponseEntity(HttpStatus.CREATED)
    }

    fun resolveSeller(sellerDTO: SellerDTO?): Seller {
        return when {
            sellerDTO?.id != null -> sellerRepository.findById(sellerDTO.id).orElseThrow {
                ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Seller with id=${sellerDTO.id} not found. Create transaction with all seller fields without setting seller.id"
                )
            }

            sellerDTO != null -> sellerRepository.save(SellerDTO.toSeller(sellerDTO))
            else -> throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Seller is not specified")
        }
    }

    fun createTransaction(transactionDTO: TransactionDTO): ResponseEntity<Any> {
        val seller = resolveSeller(transactionDTO.seller)
        val transaction = TransactionDTO.toTransaction(transactionDTO).copy(seller = seller)
        transactionRepository.save(transaction)
        return ResponseEntity(HttpStatus.CREATED)
    }

    fun updateSeller(id: Long, updatedSellerDTO: SellerDTO): ResponseEntity<SellerDTO> {
        sellerRepository.findById(id).map {
            val updated = it.copy(
                name = updatedSellerDTO.name,
                contactInfo = updatedSellerDTO.contactInfo,
                registrationDate = updatedSellerDTO.registrationDate
            )
            sellerRepository.save(updated)
        }.orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Seller with id=$id is not found") }
        return ResponseEntity.ok(updatedSellerDTO)
    }

    fun deleteSellerById(id: Long): ResponseEntity<SellerDTO?> {
        val seller = sellerRepository.findById(id).orElseThrow {
            throw ResponseStatusException(HttpStatus.NO_CONTENT, "No seller with id=$id found to delete")
        }
        val sellerTransactions = sellerRepository.findTransactionsBySellerIdOrdered(id)
        sellerTransactions.forEach { transactionRepository.delete(it) }

        sellerRepository.delete(seller)
        return ResponseEntity.ok(SellerDTO.fromSeller(seller))
    }

    @Transactional(readOnly = true)
    fun findTopSellerForCustomPeriod(from: LocalDateTime, to: LocalDateTime): ResponseEntity<SellerDTO> {
        // from >= to
        if (from.isAfter(to) or from.isEqual(to)) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid time interval for request")
        }

        val topSellers = sellerRepository.findTopSellersForPeriod(from, to)
        return if (topSellers.isEmpty()) {
            throw ResponseStatusException(HttpStatus.NO_CONTENT, "No top seller within time interval found")
        } else {
            ResponseEntity.ok(SellerDTO.fromSeller(topSellers[0]))
        }
    }

    fun findTopSellerForPeriod(periodType: PeriodType): ResponseEntity<SellerDTO> {
        val (from, to) = periodType.getDateInterval()
        return findTopSellerForCustomPeriod(from, to)
    }

    @Transactional(readOnly = true)
    fun findSellersByTransactionSumLessThanForCustomPeriod(
        from: LocalDateTime, to: LocalDateTime, maxSum: Long
    ): ResponseEntity<List<SellerDTO>> {
        // from >= to
        if (from.isAfter(to) or from.isEqual(to)) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid time interval for request")
        }

        val sellers = sellerRepository.findSellersByTransactionSumLessThanForPeriod(from, to, maxSum)
        val sellerDTOs = sellers.map { seller -> SellerDTO.fromSeller(seller) }
        return ResponseEntity.ok(sellerDTOs)
    }

    fun findSellersByTransactionSumLessThanForPeriod(
        periodType: PeriodType, maxSum: Long
    ): ResponseEntity<List<SellerDTO>> {
        val (from, to) = periodType.getDateInterval()
        return findSellersByTransactionSumLessThanForCustomPeriod(from, to, maxSum)
    }

    @Transactional(readOnly = true)
    fun findBestTransactionPeriodsForSellerById(
        sellerId: Long,
        periodType: PeriodType
    ): ResponseEntity<List<Pair<LocalDateTime, LocalDateTime>>> {
        val orderedTransactions = sellerRepository.findTransactionsBySellerIdOrdered(sellerId)
        if (orderedTransactions.isEmpty()) {
            return ResponseEntity(HttpStatus.NO_CONTENT)
        }
        val transactionDates = orderedTransactions.map { it.transactionDate!! }

        val bestPeriods = findBestPeriods(transactionDates, periodType)
        return ResponseEntity.ok(bestPeriods)
    }
}