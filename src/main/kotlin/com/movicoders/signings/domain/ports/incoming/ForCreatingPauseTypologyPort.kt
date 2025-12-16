package com.movicoders.signings.domain.ports.incoming

import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.PauseTypologyType
import kotlin.time.Duration


data class CreatePauseTypologyCommand(
    val name: String,
    val type: PauseTypologyType,
    val duration: Duration
)

fun interface ForCreatingPauseTypologyPort {
    fun execute(command: CreatePauseTypologyCommand): Identifier
}