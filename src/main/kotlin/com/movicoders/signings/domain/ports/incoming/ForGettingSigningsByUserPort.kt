package com.movicoders.signings.domain.ports.incoming

import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.Signing

data class GetSigningsByUserCommand(
    val identifier: Identifier,
)

fun interface ForGettingSigningsByUserPort {
    fun execute(command: GetSigningsByUserCommand): List<Signing>
}
