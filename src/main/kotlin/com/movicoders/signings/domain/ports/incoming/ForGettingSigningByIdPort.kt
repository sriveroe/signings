package com.movicoders.signings.domain.ports.incoming

import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.Signing

data class GetSigningByIdCommand(val identifier: Identifier)

fun interface ForGettingSigningByIdPort {
    fun execute(command: GetSigningByIdCommand): Signing
}