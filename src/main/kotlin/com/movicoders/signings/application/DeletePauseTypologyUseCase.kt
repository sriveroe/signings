package com.movicoders.signings.application

import com.movicoders.signings.domain.model.PauseTypology
import com.movicoders.signings.domain.ports.incoming.DeletePauseTypologyCommand
import com.movicoders.signings.domain.ports.incoming.ForDeletingPauseTypologyPort
import com.movicoders.signings.domain.ports.outgoing.PauseTypologyPersistencePort

class DeletePauseTypologyUseCase(
    val persistencePort: PauseTypologyPersistencePort
) : ForDeletingPauseTypologyPort {

    override fun execute(command: DeletePauseTypologyCommand): PauseTypology {
        return persistencePort.delete(command.identifier)
    }
}