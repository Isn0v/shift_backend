package com.shift.backend.shift_backend

import com.shift.backend.shift_backend.database.PeriodType
import com.shift.backend.shift_backend.rest.SellerDTO
import com.shift.backend.shift_backend.database.entities.Seller
import com.shift.backend.shift_backend.database.entities.Transaction
import com.shift.backend.shift_backend.database.repositories.SellerRepository
import com.shift.backend.shift_backend.database.repositories.TransactionRepository
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import java.net.URI
import java.time.LocalDateTime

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

    fun findAllSellers() = sellerRepository.findAll()

    fun getSellerById(id: Long): ResponseEntity<SellerDTO> {
        val sellerEntity = sellerRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Seller with id=$id is not found") }

        return ResponseEntity.ok().body(SellerDTO.fromSeller(sellerEntity))
    }

    fun createSeller(sellerDTO: SellerDTO): ResponseEntity<Seller> {
        val seller = SellerDTO.toSeller(sellerDTO)
        sellerRepository.save(seller)
        val sellerUri = URI("/api/sellers/${seller.id}")
        return ResponseEntity.created(sellerUri).build()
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
        val sellerOption = sellerRepository.findById(id)
        if (sellerOption.isEmpty) {
            return ResponseEntity.noContent().build()
        } else {
            sellerRepository.deleteById(id)
            return ResponseEntity.ok(SellerDTO.fromSeller(sellerOption.get()))
        }
    }

    fun findTopSellerForCustomPeriod(from: LocalDateTime, to: LocalDateTime): ResponseEntity<SellerDTO?> {
        // from >= to
        if (from.isAfter(to) or from.isEqual(to)) {
            return ResponseEntity.badRequest().build()
        }

        val topSellers = sellerRepository.findTopSellersForPeriod(from, to)
        return if (topSellers.isEmpty()) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.ok(SellerDTO.fromSeller(topSellers[0]))
        }
    }

    fun findTopSellerForPeriod(periodType: PeriodType): ResponseEntity<SellerDTO?> {
        val (from, to) = periodType.getDateInterval()
        return findTopSellerForCustomPeriod(from, to)
    }

    fun findSellersByTransactionSumLessThanForCustomPeriod(
        from: LocalDateTime,
        to: LocalDateTime,
        maxSum: Long
    ): ResponseEntity<List<SellerDTO?>> {
        // from >= to
        if (from.isAfter(to) or from.isEqual(to)) {
            return ResponseEntity.badRequest().build()
        }

        val sellers = sellerRepository.findSellersByTransactionSumLessThanForPeriod(from, to, maxSum)
        val sellerDTOs = sellers.map { seller -> SellerDTO.fromSeller(seller) }
        return ResponseEntity.ok(sellerDTOs)
    }

    fun findSellersByTransactionSumLessThanForPeriod(
        periodType: PeriodType,
        maxSum: Long
    ): ResponseEntity<List<SellerDTO?>> {
        val (from, to) = periodType.getDateInterval()
        return findSellersByTransactionSumLessThanForCustomPeriod(from, to, maxSum)
    }
}