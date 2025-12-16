package com.movicoders.signings.infrastructure.ports.outgoing

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.repository.CrudRepository
import java.time.LocalDateTime
import java.util.*


interface SigningRepository : CrudRepository<SigningEntity, UUID>, JpaRepository<SigningEntity, UUID>,
    JpaSpecificationExecutor<SigningEntity> {

    fun findByUserId(userId: UUID): List<SigningEntity>
    fun findByUserIdAndSigningTimestampBetween(
        userId: UUID,
        start: LocalDateTime,
        end: LocalDateTime
    ): List<SigningEntity>

    fun findAllByIsCurrentTrue(): List<SigningEntity>

    fun findByUserIdAndSigningTimestampBetweenAndIsCurrentTrue(
        userId: UUID,
        start: LocalDateTime,
        end: LocalDateTime
    ): List<SigningEntity>

    fun findBySigningGroupIdAndIsCurrentTrue(signingGroupId: UUID): SigningEntity?

    fun findAllBySigningGroupIdOrderByActionTimestampDesc(
        signingGroupId: UUID
    ): List<SigningEntity>

    fun findAllByUserIdAndIsCurrentTrue(userId: UUID): List<SigningEntity>
}