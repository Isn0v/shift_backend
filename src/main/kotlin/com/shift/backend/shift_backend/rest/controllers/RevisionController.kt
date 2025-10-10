package com.shift.backend.shift_backend.rest.controllers

import com.shift.backend.shift_backend.rest.RevisionService
import io.swagger.v3.oas.annotations.Operation
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/revision")
class RevisionController(val revisionService: RevisionService) {

    @GetMapping("/sellers")
    @Operation(
        summary = "Get revision data for all sellers",
        description = "Get Seller data, Revision information and Revision Type for all sellers",
        tags = ["revision-seller"]
    )
    fun getSellerRevisions() = revisionService.getSellerRevisions()

    @GetMapping("/transactions")
    @Operation(
        summary = "Get revision data for all transactions",
        description = "Get Transaction data, Revision information and Revision Type for all transactions",
        tags = ["revision-transaction"]
    )
    fun getTransactionRevisions() = revisionService.getTransactionRevisions()

    @GetMapping("/sellers/{id}")
    @Operation(
        summary = "Get revision data for Seller by id",
        description = "Get Seller data, Revision information and Revision Type for the seller specified by id",
        tags = ["revision-seller"]
    )
    fun getSellerRevisionsById(@PathVariable id: Long) = revisionService.getRevisionsBySellerId(id)


    @GetMapping("/transactions/{id}")
    @Operation(
        summary = "Get revision data for Transaction by id",
        description = "Get Transaction data, Revision information and Revision Type for the transaction specified by id",
        tags = ["revision-transaction"]
    )
    fun getTransactionRevisionsById(@PathVariable id: Long) = revisionService.getRevisionsByTransactionId(id)


    @GetMapping("/sellers/{sellerId}/{revisionId}")
    @Operation(
        summary = "Get Seller data by seller id and revision id",
        description = "Get Seller data specified by sellerId by at the moment of revision specified by revisionId",
        tags = ["revision-seller"]
    )
    fun getSellerByIdAndRevision(@PathVariable sellerId: Long, @PathVariable revisionId: Long) =
        revisionService.getSellerByIdAndRevision(sellerId, revisionId)

    @GetMapping("/transactions/{transactionId}/{revisionId}")
    @Operation(
        summary = "Get Seller data by seller id and revision id",
        description = "Get Seller data specified by sellerId by at the moment of revision specified by revisionId",
        tags = ["revision-seller"]
    )
    fun getTransactionByIdAndRevision(@PathVariable transactionId: Long, @PathVariable revisionId: Long) =
        revisionService.getTransactionByIdAndRevision(transactionId, revisionId)
}