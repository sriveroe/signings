package com.movicoders.signings.domain.model

import com.movicoders.domain.model.types.Identifier
import kotlin.time.Duration

data class PauseTypology(
    val identifier: Identifier = Identifier.default(),
    val name: String = "",
    val type: PauseTypologyType = PauseTypologyType.UNPAID,
    val duration: Duration = Duration.ZERO
)