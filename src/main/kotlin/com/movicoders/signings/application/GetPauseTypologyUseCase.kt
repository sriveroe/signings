package com.movicoders.signings.application

import com.movicoders.signings.domain.exceptions.PauseTypologyNotFoundException
import com.movicoders.signings.domain.model.PauseTypology
import com.movicoders.signings.domain.ports.incoming.ForGettingPauseTypologyPort
import com.movicoders.signings.domain.ports.incoming.GetManyPauseTypologyCommand
import com.movicoders.signings.domain.ports.incoming.GetPauseTypologyCommand
import com.movicoders.signings.domain.ports.outgoing.PauseTypologyPersistencePort


class GetPauseTypologyUseCase(
    val pauseTypologyPersistence: PauseTypologyPersistencePort
) : ForGettingPauseTypologyPort {

    override fun execute(command: GetPauseTypologyCommand): PauseTypology {
        try {
            return pauseTypologyPersistence.findById(command.identifier)
        } catch (_: Exception) {
            throw PauseTypologyNotFoundException(command.identifier)
        }
    }

    override fun execute(command: GetManyPauseTypologyCommand): List<PauseTypology> {
        try {
            return pauseTypologyPersistence.findAllByIdIn(command.identifiers)
        } catch (_: Exception) {
            throw PauseTypologyNotFoundException(command.identifiers.toList())
        }
    }

}