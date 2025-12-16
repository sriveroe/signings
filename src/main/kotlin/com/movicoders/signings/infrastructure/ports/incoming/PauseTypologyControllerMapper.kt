package com.movicoders.signings.infrastructure.ports.incoming

import com.movicoders.domain.model.DEFAULT_UUID
import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.PauseTypology
import com.movicoders.signings.domain.model.PauseTypologyType
import com.movicoders.signings.domain.ports.incoming.CreatePauseTypologyCommand
import com.movicoders.signings.domain.ports.incoming.ListPauseTypologyCommand
import com.movicoders.signings.domain.ports.incoming.UpdatePauseTypologyCommand
import java.util.*
import kotlin.time.Duration

data class PauseTypologyDTO(
    val id: UUID = DEFAULT_UUID,
    val name: String = "",
    val type: PauseTypologyType = PauseTypologyType.UNPAID,
    val duration: Duration = Duration.ZERO,
) {
    companion object {
        fun fromModel(pauseTypology: PauseTypology): PauseTypologyDTO {
            return PauseTypologyDTO(
                pauseTypology.identifier.id,
                pauseTypology.name,
                pauseTypology.type,
                pauseTypology.duration
            )
        }
    }
}

data class CreatePauseTypologyCommandDTO(
    val name: String = "",
    val type: PauseTypologyType = PauseTypologyType.UNPAID,
    val duration: String = "",
) {
    fun toModel(): CreatePauseTypologyCommand {
        return CreatePauseTypologyCommand(
            name = this.name,
            type = this.type,
            duration = Duration.parse(this.duration)
        )
    }
}

data class UpdatePauseTypologyCommandDTO(
    val name: String = "",
    val type: PauseTypologyType = PauseTypologyType.UNPAID,
    val duration: String = "",
) {
    private var id: UUID? = null

    fun withId(id: UUID): UpdatePauseTypologyCommandDTO {
        this.id = id
        return this
    }

    fun toModel(): UpdatePauseTypologyCommand {
        return UpdatePauseTypologyCommand(
            Identifier(id!!),
            name = this.name,
            type = this.type,
            duration = Duration.parse(this.duration)
        )
    }
}

typealias ListPauseTypologyCommandDTO = ListPauseTypologyCommand?