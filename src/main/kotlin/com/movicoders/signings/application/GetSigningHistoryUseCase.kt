package com.movicoders.signings.application

import com.movicoders.signings.domain.model.Signing
import com.movicoders.signings.domain.ports.incoming.ForGettingSigningHistoryPort
import com.movicoders.signings.domain.ports.incoming.GetSigningHistoryCommand
import com.movicoders.signings.domain.ports.outgoing.SigningPersistencePort

class GetSigningHistoryUseCase(
    private val persistence: SigningPersistencePort
) : ForGettingSigningHistoryPort {

    override fun execute(command: GetSigningHistoryCommand): List<Signing> {
        return persistence
            .findAllBySigningGroupIdOrderByActionTimestampDesc(
                command.signingGroupId.id
            )
    }
}