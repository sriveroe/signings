package com.movicoders.signings.domain.ports.incoming

import com.movicoders.signings.domain.model.Signing

data class UpdateSigningCommand(
    val signing: Signing
)

fun interface ForUpdatingSigningPort {
    fun execute(command: UpdateSigningCommand): Signing
}