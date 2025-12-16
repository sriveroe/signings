package com.movicoders.signings.application

import com.movicoders.domain.model.filtering.Page
import com.movicoders.signings.domain.model.PauseTypology
import com.movicoders.signings.domain.ports.incoming.ForListingPauseTypologyPort
import com.movicoders.signings.domain.ports.incoming.ListPauseTypologyCommand
import com.movicoders.signings.domain.ports.outgoing.PauseTypologyPersistencePort

class ListPauseTypologyUseCase(private val persistencePort: PauseTypologyPersistencePort) :
    ForListingPauseTypologyPort {

    override fun execute(command: ListPauseTypologyCommand?): Page<PauseTypology> {
        val (filter, sort, pagination) = command ?: ListPauseTypologyCommand()
        return persistencePort.list(filter, sort, pagination)
    }

}