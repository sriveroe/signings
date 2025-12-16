package com.movicoders.signings.domain.ports.outgoing

import com.movicoders.domain.model.filtering.Filter
import com.movicoders.domain.model.filtering.Page
import com.movicoders.domain.model.filtering.Pagination
import com.movicoders.domain.model.filtering.Sort
import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.PauseTypology

interface PauseTypologyPersistencePort {
    fun findById(identifier: Identifier): PauseTypology
    fun findAllByIdIn(identifiers: Set<Identifier>): List<PauseTypology>
    fun save(pauseTypology: PauseTypology): Identifier
    fun update(pauseTypology: PauseTypology): PauseTypology
    fun delete(identifier: Identifier): PauseTypology
    fun list(filter: Filter, sort: Sort, pagination: Pagination): Page<PauseTypology>
}