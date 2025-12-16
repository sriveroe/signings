package com.movicoders.signings.domain.ports.incoming

import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.PauseTypology

data class DeletePauseTypologyCommand(val identifier: Identifier)

fun interface ForDeletingPauseTypologyPort {
    fun execute(command: DeletePauseTypologyCommand): PauseTypology
}