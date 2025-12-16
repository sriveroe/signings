package com.movicoders.signings.infrastructure.ports.outgoing

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface PauseTypologyRepository : CrudRepository<PauseTypologyEntity, UUID>, JpaRepository<PauseTypologyEntity, UUID>,
    JpaSpecificationExecutor<PauseTypologyEntity> {
    fun findAllByIdIn(ids: Set<UUID>): List<PauseTypologyEntity>
}