package com.movicoders.signings.application

import com.movicoders.signings.domain.model.PauseTypology
import com.movicoders.signings.domain.ports.incoming.ForUpdatingPauseTypologyPort
import com.movicoders.signings.domain.ports.incoming.UpdatePauseTypologyCommand
import com.movicoders.signings.domain.ports.outgoing.PauseTypologyPersistencePort


class UpdatePauseTypologyUseCase(val persistencePort: PauseTypologyPersistencePort) : ForUpdatingPauseTypologyPort {
    override fun execute(
        command: UpdatePauseTypologyCommand
    ): PauseTypology {
        val pauseTypology =
            PauseTypology(command.identifier, command.name, command.type, command.duration)
        return persistencePort.update(pauseTypology)
    }
}
