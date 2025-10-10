package com.shift.backend.shift_backend.audit

import org.hibernate.envers.RevisionListener

class MyRevisionListener : RevisionListener {
    override fun newRevision(revisionEntity: Any?) {
        val myRevEntity = revisionEntity as MyRevisionEntity

        val username = System.getProperty("user.name")
        myRevEntity.username = username
    }
}