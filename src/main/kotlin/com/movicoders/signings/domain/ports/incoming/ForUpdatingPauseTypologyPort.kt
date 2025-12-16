package com.movicoders.signings.domain.ports.incoming

import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.PauseTypology
import com.movicoders.signings.domain.model.PauseTypologyType
import kotlin.time.Duration

data class UpdatePauseTypologyCommand(
    val identifier: Identifier,
    val name: String,
    val type: PauseTypologyType,
    val duration: Duration
)

fun interface ForUpdatingPauseTypologyPort {
    fun execute(command: UpdatePauseTypologyCommand): PauseTypology
}