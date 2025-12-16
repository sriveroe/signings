package com.movicoders.signings.domain.ports.outgoing

import com.movicoders.domain.model.filtering.Filter
import com.movicoders.domain.model.filtering.Page
import com.movicoders.domain.model.filtering.Pagination
import com.movicoders.domain.model.filtering.Sort
import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.Signing
import com.movicoders.signings.infrastructure.ports.outgoing.SigningEntity
import java.time.LocalDateTime
import java.util.*

interface SigningPersistencePort {
    fun save(signing: Signing): Identifier
    fun findById(identifier: Identifier): Signing
    fun findAll(): List<Signing>
    fun list(filter: Filter, sort: Sort, pagination: Pagination): Page<Signing>
    fun delete(identifier: Identifier): Signing
    fun findByUserId(userId: UUID): List<Signing>
    fun findByUserAndRange(userId: Identifier, start: LocalDateTime, end: LocalDateTime): List<Signing>
    fun findBySigningGroupIdAndIsCurrentTrue(signingGroupId: UUID): Signing?
    fun findAllBySigningGroupIdOrderByActionTimestampDesc(signingGroupId: UUID): List<Signing>
    fun findAllByUserIdAndIsCurrentTrue(userId: UUID): List<Signing>
}