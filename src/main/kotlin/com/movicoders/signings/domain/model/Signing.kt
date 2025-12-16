package com.movicoders.signings.domain.model

import com.movicoders.domain.model.types.Identifier
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.UUID

data class Signing(
    var identifier: Identifier = Identifier.default(),
    var signingGroupId: UUID = UUID.randomUUID(),
    var userId: Identifier = Identifier.default(),
    var actionTimestamp: LocalDateTime,
    var signingTimestamp: LocalDateTime,
    var signingType: SigningType,
    var signingMode: SigningMode,
    var workingMode: WorkingMode,
    var pauseType: String?,
    var paidPause: Boolean,
    var specialWorkingHours: List<String>,
    var shiftStart: LocalTime?,
    var shiftEnd: LocalTime?,
    var shiftHours: Double?,
    var isCurrent: Boolean = true,
    var deleted: Boolean = false
)