package com.movicoders.signings.application

import com.movicoders.domain.model.filtering.Page
import com.movicoders.signings.domain.model.Modifier
import com.movicoders.signings.domain.ports.incoming.ForListingModifierPort
import com.movicoders.signings.domain.ports.incoming.ListModifierCommand
import com.movicoders.signings.domain.ports.outgoing.ModifierPersistencePort

class ListModifierUseCase(private val persistencePort: ModifierPersistencePort) :
    ForListingModifierPort {

    override fun execute(command: ListModifierCommand?): Page<Modifier> {
        val (filter, sort, pagination) = command ?: ListModifierCommand()
        return persistencePort.list(filter, sort, pagination)
    }

}