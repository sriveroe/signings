package com.movicoders.signings.domain.ports.incoming

import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.Signing

data class GetSigningHistoryCommand(
    val signingGroupId: Identifier
)

fun interface ForGettingSigningHistoryPort {
    fun execute(command: GetSigningHistoryCommand): List<Signing>
}