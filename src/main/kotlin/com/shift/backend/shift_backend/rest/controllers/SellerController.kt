package com.shift.backend.shift_backend.rest.controllers

import com.shift.backend.shift_backend.database.PeriodType
import com.shift.backend.shift_backend.rest.SellerTransactionService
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
    // TODO @ApiResponses if needed
    @Operation(
        summary = "List of sellers",
        description = "Get list of all sellers",
        tags = ["seller"]
    )
    fun getAll() = sellerTransactionService.findAllSellers()

    @GetMapping("/{id}")
    @Operation(
        summary = "Seller by id",
        description = "Get seller by specified id",
        tags = ["seller"],
    )
    fun getById(@PathVariable id: Long) = sellerTransactionService.findSellerById(id)

    @PostMapping("/")
    @Operation(
        summary = "Create seller",
        tags = ["seller"],
    )
    fun create(@Valid @RequestBody sellerDTO: SellerDTO) = sellerTransactionService.createSeller(sellerDTO)

    @PutMapping("/{id}")
    @Operation(
        summary = "Update seller",
        tags = ["seller"],
    )
    fun update(
        @PathVariable id: Long, @Valid @RequestBody updatedSellerDTO: SellerDTO
    ) = sellerTransactionService.updateSeller(id, updatedSellerDTO)

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Delete seller",
        description = "Delete seller. By deletion of the seller all transactions related to him will also be deleted",
        tags = ["seller"],
    )
    fun delete(@PathVariable id: Long) = sellerTransactionService.deleteSellerById(id)

    @GetMapping("/top")
    @Operation(
        summary = "Top seller for specified period",
        description = "Get the seller with the highest amount of transactions within specified time period",
        tags = ["seller"],
    )
    fun findTopSellerForPeriod(@RequestParam period: PeriodType = PeriodType.DAY) =
        sellerTransactionService.findTopSellerForPeriod(period)

    // same as above but with custom period parameter
    @GetMapping("/top/custom")
    @Operation(
        summary = "Top seller for custom period",
        description = "Get the seller with the highest amount of transactions within custom time period",
        tags = ["seller"],
    )
    fun findTopSellerForCustomPeriod(
        @RequestParam from: LocalDateTime, @RequestParam to: LocalDateTime
    ) = sellerTransactionService.findTopSellerForCustomPeriod(from, to)

    // we allow returning of empty list with OK status code
    // it is still semantically correct
    @Operation(
        summary = "Transaction summary of sellers for specified period",
        description = "Get the list of sellers with overall transaction amount within specified period not much than maxSize",
        tags = ["seller"],
    )
    @GetMapping("/transactions-summary")
    fun findSellersByTransactionSumLessThanForPeriod(
        @RequestParam period: PeriodType = PeriodType.DAY, @RequestParam @Positive maxSum: Long
    ) = sellerTransactionService.findSellersByTransactionSumLessThanForPeriod(period, maxSum)

    // same as above but with custom period parameter
    @GetMapping("/transactions-summary/custom")
    @Operation(
        summary = "Transaction summary of sellers for custom period",
        description = "Get the list of sellers with overall transaction amount within custom period not much than maxSize",
        tags = ["seller"],
    )
    fun findSellersByTransactionSumLessThanForCustomPeriod(
        @RequestParam from: LocalDateTime, @RequestParam to: LocalDateTime, @RequestParam @Positive maxSum: Long
    ) = sellerTransactionService.findSellersByTransactionSumLessThanForCustomPeriod(from, to, maxSum)

    @GetMapping("/{id}/best-transaction-period")
    @Operation(
        summary = "Get the best transaction Periods for Seller",
        description = "Get the best periods for Seller specified by id where his number of transactions reaches the highest amount. " +
                "Works with only PeriodType enum values",
        tags = ["seller"]
    )
    fun findBestTransactionPeriodsForSellerById(
        @PathVariable id: Long,
        @RequestParam period: PeriodType = PeriodType.DAY
    ) = sellerTransactionService.findBestTransactionPeriodsForSellerById(id, period)
}