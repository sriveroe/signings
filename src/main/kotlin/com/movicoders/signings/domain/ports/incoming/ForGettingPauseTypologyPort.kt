package com.movicoders.signings.domain.ports.incoming

import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.PauseTypology

data class GetPauseTypologyCommand(val identifier: Identifier)
data class GetManyPauseTypologyCommand(val identifiers: Set<Identifier> = setOf())

interface ForGettingPauseTypologyPort {
    fun execute(command: GetPauseTypologyCommand): PauseTypology
    fun execute(command: GetManyPauseTypologyCommand): List<PauseTypology>
}