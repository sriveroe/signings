package com.movicoders.signings.application

import com.movicoders.signings.domain.model.Signing
import com.movicoders.signings.domain.ports.incoming.ForGettingSigningByIdPort
import com.movicoders.signings.domain.ports.incoming.ForGettingSigningsByUserPort
import com.movicoders.signings.domain.ports.incoming.GetSigningByIdCommand
import com.movicoders.signings.domain.ports.incoming.GetSigningsByUserCommand
import com.movicoders.signings.domain.ports.outgoing.SigningPersistencePort

interface ForGettingSigningPort : ForGettingSigningsByUserPort, ForGettingSigningByIdPort

class GetSigningUseCase(
    val signingPersistencePort: SigningPersistencePort
) : ForGettingSigningPort {

    override fun execute(command: GetSigningByIdCommand): Signing {
        try {
            return signingPersistencePort.findById(command.identifier)
        } catch (_: Exception) {
            throw Exception()
        }
    }

    override fun execute(command: GetSigningsByUserCommand): List<Signing> {
        return signingPersistencePort.findAllByUserIdAndIsCurrentTrue(command.identifier.id)
    }

}