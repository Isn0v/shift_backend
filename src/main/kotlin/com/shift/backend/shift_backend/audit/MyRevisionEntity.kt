package com.shift.backend.shift_backend.audit

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import org.hibernate.envers.RevisionEntity
import org.hibernate.envers.RevisionNumber
import org.hibernate.envers.RevisionTimestamp


@Entity
@RevisionEntity(MyRevisionListener::class)
data class MyRevisionEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @RevisionNumber
    val id: Long = 0,

    @RevisionTimestamp
    val timestamp: Long = 0,

    // TODO useless information because we take not actual username but username of user which is login of the machine which hosts this backend server
    var username: String? = null,
)
