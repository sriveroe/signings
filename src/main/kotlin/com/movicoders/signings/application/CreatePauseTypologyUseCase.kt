package com.movicoders.signings.application

import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.PauseTypology
import com.movicoders.signings.domain.ports.incoming.CreatePauseTypologyCommand
import com.movicoders.signings.domain.ports.incoming.ForCreatingPauseTypologyPort
import com.movicoders.signings.domain.ports.outgoing.PauseTypologyPersistencePort

class CreatePauseTypologyUseCase(val persistencePort: PauseTypologyPersistencePort) : ForCreatingPauseTypologyPort {
    override fun execute(
        command: CreatePauseTypologyCommand
    ): Identifier {
        val pauseTypology =
            PauseTypology(
                Identifier.default(),
                command.name,
                command.type,
                command.duration
            )
        return persistencePort.save(pauseTypology)
    }
}