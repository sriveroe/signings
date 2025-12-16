package com.movicoders.signings.domain.ports.incoming

import com.movicoders.domain.model.filtering.Filter
import com.movicoders.domain.model.filtering.Page
import com.movicoders.domain.model.filtering.Pagination
import com.movicoders.domain.model.filtering.Sort
import com.movicoders.signings.domain.model.PauseTypology

data class ListPauseTypologyCommand(
    val filter: Filter = Filter(),
    val sort: Sort = Sort(),
    val pagination: Pagination = Pagination()
)

fun interface ForListingPauseTypologyPort {
    fun execute(command: ListPauseTypologyCommand?): Page<PauseTypology>
}