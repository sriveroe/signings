package com.movicoders.signings.application

import com.movicoders.signings.domain.model.Signing
import com.movicoders.signings.domain.ports.incoming.ForUpdatingSigningPort
import com.movicoders.signings.domain.ports.incoming.UpdateSigningCommand
import com.movicoders.signings.domain.ports.outgoing.SigningPersistencePort
import com.movicoders.signings.infrastructure.ports.outgoing.SigningEntity
import com.movicoders.signings.infrastructure.ports.outgoing.toModel
import org.springframework.data.crossstore.ChangeSetPersister
import java.time.LocalDateTime


class UpdateSigningUseCase(val persistencePort: SigningPersistencePort) : ForUpdatingSigningPort {
    override fun execute(
        command: UpdateSigningCommand
    ): Signing {

        val current = persistencePort.findBySigningGroupIdAndIsCurrentTrue(
            command.signing.signingGroupId
        ) ?: throw ChangeSetPersister.NotFoundException()

        persistencePort.save(current.copy(isCurrent = false))

        val newEntity = SigningEntity(
            signingGroupId = current.signingGroupId,
            userId = current.userId.id,
            actionTimestamp = LocalDateTime.now(),
            signingTimestamp = command.signing.signingTimestamp,
            signingType = command.signing.signingType,
            signingMode = command.signing.signingMode,
            workingMode = command.signing.workingMode,
            pauseType = command.signing.pauseType,
            paidPause = command.signing.paidPause,
            specialWorkingHours = command.signing.specialWorkingHours,
            shiftStart = command.signing.shiftStart,
            shiftEnd = command.signing.shiftEnd,
            shiftHours = command.signing.shiftHours,
            isCurrent = true
        )

        persistencePort.save(newEntity.toModel())
        return command.signing
    }
}

