package com.movicoders.signings.application

import com.movicoders.domain.model.filtering.Page
import com.movicoders.signings.domain.model.Signing
import com.movicoders.signings.domain.ports.incoming.ForListingSigningPort
import com.movicoders.signings.domain.ports.incoming.ListSigningCommand
import com.movicoders.signings.domain.ports.outgoing.SigningPersistencePort

class ListSigningUseCase(private val persistencePort: SigningPersistencePort) : ForListingSigningPort {

    override fun execute(command: ListSigningCommand?): Page<Signing> {
        val (filter, sort, pagination) = command ?: ListSigningCommand()
        return persistencePort.list(filter, sort, pagination)
    }

}