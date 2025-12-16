package com.movicoders.signings.application

import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.Signing
import com.movicoders.signings.domain.ports.incoming.CreateSigningCommand
import com.movicoders.signings.domain.ports.incoming.ForCreatingSigningPort
import com.movicoders.signings.domain.ports.outgoing.SigningPersistencePort
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.UUID

class CreateSigningUseCase(val persistencePort: SigningPersistencePort) : ForCreatingSigningPort {
    override fun execute(command: CreateSigningCommand): Identifier {
        val signing =
            Signing(
                Identifier.default(),
                UUID.randomUUID(),
                Identifier(command.userId),
                LocalDateTime.now(),
                command.signingTimestamp,
                command.signingType,
                command.signingMode,
                command.workingMode,
                command.pauseType,
                command.paidPause,
                command.specialWorkingHours,
                command.shiftStart ?: LocalTime.MIN,
                command.shiftEnd ?: LocalTime.MAX,
                command.shiftHours ?: 24.0,
                isCurrent = true,
                deleted = false
            )
        return persistencePort.save(signing)
    }
}