package com.movicoders.signings.domain.ports.outgoing

import com.movicoders.domain.model.filtering.Filter
import com.movicoders.domain.model.filtering.Page
import com.movicoders.domain.model.filtering.Pagination
import com.movicoders.domain.model.filtering.Sort
import com.movicoders.signings.domain.model.Modifier

interface ModifierPersistencePort {
    fun save(modifier: Modifier): Modifier
    fun delete(modifier: Modifier): Modifier
    fun list(filter: Filter, sort: Sort, pagination: Pagination): Page<Modifier>
}