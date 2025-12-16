package com.movicoders.signings.domain.ports.incoming

import com.movicoders.signings.domain.model.Modifier

data class DeleteModifierCommand(val modifier: Modifier)

fun interface ForDeletingModifierPort {
    fun execute(command: DeleteModifierCommand): Modifier
}