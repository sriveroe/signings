package com.movicoders.signings.application

import com.movicoders.signings.domain.model.Modifier
import com.movicoders.signings.domain.ports.incoming.CreateModifierCommand
import com.movicoders.signings.domain.ports.incoming.ForCreatingModifierPort
import com.movicoders.signings.domain.ports.outgoing.ModifierPersistencePort

class CreateModifierUseCase(val persistencePort: ModifierPersistencePort) : ForCreatingModifierPort {
    override fun execute(
        command: CreateModifierCommand
    ): Modifier {
        val modifier = command.modifier
        return persistencePort.save(modifier)
    }
}