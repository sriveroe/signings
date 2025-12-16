package com.movicoders.signings.domain.ports.incoming

import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.Signing
import java.time.LocalDateTime

data class GetSigningsByUserAndRangeCommand(
    val userId: Identifier,
    val start: LocalDateTime,
    val end: LocalDateTime
)

fun interface ForGettingSigningsByUserAndRangePort {
    fun execute(command: GetSigningsByUserAndRangeCommand): List<Signing>
}