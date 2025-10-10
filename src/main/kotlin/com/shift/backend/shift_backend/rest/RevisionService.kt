package com.shift.backend.shift_backend.rest

import com.shift.backend.shift_backend.audit.MyRevisionEntity
import com.shift.backend.shift_backend.database.entities.Seller
import com.shift.backend.shift_backend.database.entities.Transaction
import jakarta.persistence.EntityManager
import org.hibernate.envers.AuditReader
import org.hibernate.envers.AuditReaderFactory
import org.hibernate.envers.RevisionType
import org.hibernate.envers.query.AuditEntity
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import kotlin.reflect.KClass

@Service
class RevisionService(
    val entityManager: EntityManager
) {

    @Transactional(readOnly = true)
    fun <T : Any> getEntityRevisions(
        clazz: KClass<T>, responseTriple: (Array<Any>) -> Triple<T, MyRevisionEntity, RevisionType>
    ): ResponseEntity<List<Triple<T, MyRevisionEntity, RevisionType>>> {
        val auditReader: AuditReader = AuditReaderFactory.get(entityManager)
        val query = auditReader.createQuery().forRevisionsOfEntity(clazz.java, false, true)
            .addOrder(AuditEntity.revisionNumber().asc())
        val revisions = query.resultList.filterIsInstance<Array<Any>>().map(responseTriple)
        return ResponseEntity.ok(revisions)
    }

    fun getSellerRevisions() = getEntityRevisions(Seller::class) { array ->
        Triple(array[0] as Seller, array[1] as MyRevisionEntity, array[2] as RevisionType)
    }

    fun getTransactionRevisions() = getEntityRevisions(Transaction::class) { array ->
        Triple(array[0] as Transaction, array[1] as MyRevisionEntity, array[2] as RevisionType)
    }

    @Transactional(readOnly = true)
    fun <T : Any> getEntityRevisionsById(
        clazz: KClass<T>, id: Long, responseTriple: (Array<Any>) -> Triple<T, MyRevisionEntity, RevisionType>
    ): ResponseEntity<List<Triple<T, MyRevisionEntity, RevisionType>>> {
        val auditReader: AuditReader = AuditReaderFactory.get(entityManager)
        val query = auditReader.createQuery().forRevisionsOfEntity(clazz.java, false, true).add(AuditEntity.id().eq(id))
        val revisions = query.resultList.filterIsInstance<Array<Any>>().map(responseTriple)
        return ResponseEntity.ok(revisions)
    }

    fun getRevisionsBySellerId(id: Long) = getEntityRevisionsById(Seller::class, id) { array ->
        Triple(array[0] as Seller, array[1] as MyRevisionEntity, array[2] as RevisionType)
    }


    fun getRevisionsByTransactionId(id: Long) = getEntityRevisionsById(Transaction::class, id) { array ->
        Triple(array[0] as Transaction, array[1] as MyRevisionEntity, array[2] as RevisionType)
    }

    @Transactional(readOnly = true)
    fun <T : Any> getEntityByIdAndRevision(clazz: KClass<T>, entityId: Long, revisionId: Long): ResponseEntity<T> {
        val auditReader: AuditReader = AuditReaderFactory.get(entityManager)
        val entity = auditReader.find(clazz.java, entityId, revisionId)
        return ResponseEntity.ok(entity)
    }

    fun getSellerByIdAndRevision(sellerId: Long, revisionId: Long) =
        getEntityByIdAndRevision(Seller::class, sellerId, revisionId)

    fun getTransactionByIdAndRevision(transactionId: Long, revisionId: Long) =
        getEntityByIdAndRevision(Transaction::class, transactionId, revisionId)

}