package com.movicoders.signings.infrastructure.ports.outgoing

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface ModifierRepository : CrudRepository<ModifierEntity, UUID>, JpaRepository<ModifierEntity, UUID>,
    JpaSpecificationExecutor<ModifierEntity> {

    fun findByName(name: String): Optional<ModifierEntity>
}