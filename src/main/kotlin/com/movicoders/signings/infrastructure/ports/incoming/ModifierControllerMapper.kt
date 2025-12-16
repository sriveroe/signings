package com.movicoders.signings.infrastructure.ports.incoming

import com.movicoders.signings.domain.model.Modifier
import com.movicoders.signings.domain.ports.incoming.CreateModifierCommand
import com.movicoders.signings.domain.ports.incoming.ListModifierCommand


data class ModifierDTO(
    val name: String = "",
) {
    companion object {
        fun fromModel(modifier: Modifier): ModifierDTO {
            return ModifierDTO(
                modifier,
            )
        }
    }
}

data class CreateModifierCommandDTO(
    val name: String = "",
) {
    fun toModel(): CreateModifierCommand {
        return CreateModifierCommand(
            name,
        )
    }
}


typealias ListModifierCommandDTO = ListModifierCommand?