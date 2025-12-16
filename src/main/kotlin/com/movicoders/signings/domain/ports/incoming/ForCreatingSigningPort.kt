package com.movicoders.signings.domain.ports.incoming

import com.movicoders.domain.model.DEFAULT_UUID
import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.SigningMode
import com.movicoders.signings.domain.model.SigningType
import com.movicoders.signings.domain.model.WorkingMode
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.UUID

data class CreateSigningCommand(
    val userId: UUID = DEFAULT_UUID,
    val signingTimestamp: LocalDateTime = LocalDateTime.MIN,
    val signingType: SigningType = SigningType.WORKDAY_START,
    val signingMode: SigningMode = SigningMode.AUTOMATIC,
    val workingMode: WorkingMode = WorkingMode.ONSITE,
    val pauseType: String = "",
    val paidPause: Boolean = false,
    val specialWorkingHours: List<String> = emptyList(),
    val shiftStart: LocalTime? = LocalTime.MIN,
    val shiftEnd: LocalTime? = LocalTime.MAX,
    val shiftHours: Double? = 24.0
)

fun interface ForCreatingSigningPort {
    fun execute(command: CreateSigningCommand): Identifier
}