package com.movicoders.signings.domain.ports.incoming

import com.movicoders.signings.domain.model.Modifier


data class CreateModifierCommand(
    val modifier: Modifier,
)

fun interface ForCreatingModifierPort {
    fun execute(command: CreateModifierCommand): Modifier
}