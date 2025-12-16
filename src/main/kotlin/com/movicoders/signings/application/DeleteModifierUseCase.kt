package com.movicoders.signings.application

import com.movicoders.signings.domain.model.Modifier
import com.movicoders.signings.domain.ports.incoming.DeleteModifierCommand
import com.movicoders.signings.domain.ports.incoming.ForDeletingModifierPort
import com.movicoders.signings.domain.ports.outgoing.ModifierPersistencePort

class DeleteModifierUseCase(
    val persistencePort: ModifierPersistencePort
) : ForDeletingModifierPort {

    override fun execute(command: DeleteModifierCommand): Modifier {
        return persistencePort.delete(command.modifier)
    }
}