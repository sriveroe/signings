package com.movicoders.signings.application

import com.movicoders.signings.domain.model.Signing
import com.movicoders.signings.domain.ports.incoming.DeleteSigningCommand
import com.movicoders.signings.domain.ports.incoming.ForDeletingSigningPort
import com.movicoders.signings.domain.ports.outgoing.SigningPersistencePort

class DeleteSigningUseCase(
    val persistencePort: SigningPersistencePort
) : ForDeletingSigningPort {

    override fun execute(command: DeleteSigningCommand): Signing {
        return persistencePort.delete(command.identifier)
    }
}