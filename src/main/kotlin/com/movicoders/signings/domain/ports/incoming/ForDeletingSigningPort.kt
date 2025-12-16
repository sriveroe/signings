package com.movicoders.signings.domain.ports.incoming

import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.Signing

data class DeleteSigningCommand(val identifier: Identifier)

fun interface ForDeletingSigningPort {
    fun execute(command: DeleteSigningCommand): Signing
}