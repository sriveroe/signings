package com.movicoders.signings.application

import com.movicoders.signings.domain.model.Signing
import com.movicoders.signings.domain.ports.incoming.ForGettingSigningsByUserAndRangePort
import com.movicoders.signings.domain.ports.incoming.GetSigningsByUserAndRangeCommand
import com.movicoders.signings.domain.ports.outgoing.SigningPersistencePort

class GetSigningsByUserAndRangeUseCase(
    private val persistencePort: SigningPersistencePort
) : ForGettingSigningsByUserAndRangePort {

    override fun execute(command: GetSigningsByUserAndRangeCommand): List<Signing> {
        return persistencePort.findByUserAndRange(
            command.userId,
            command.start,
            command.end
        )
    }
}