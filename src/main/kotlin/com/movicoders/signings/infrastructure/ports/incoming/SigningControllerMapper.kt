package com.movicoders.signings.infrastructure.ports.incoming

import com.movicoders.domain.model.DEFAULT_UUID
import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.Signing
import com.movicoders.signings.domain.model.SigningMode
import com.movicoders.signings.domain.model.SigningType
import com.movicoders.signings.domain.model.WorkingMode
import com.movicoders.signings.domain.ports.incoming.CreateSigningCommand
import com.movicoders.signings.domain.ports.incoming.ListSigningCommand
import com.movicoders.signings.domain.ports.incoming.UpdateSigningCommand
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.*

data class SigningDTO(
    val id: UUID = DEFAULT_UUID,
    val userId: Identifier = Identifier.default(),
    val actionTimestamp: LocalDateTime = LocalDateTime.MIN,
    val signingTimestamp: LocalDateTime = LocalDateTime.MIN,
    val signingType: SigningType = SigningType.WORKDAY_START,
    val signingMode: SigningMode = SigningMode.AUTOMATIC,
    val workingMode: WorkingMode = WorkingMode.ONSITE,
    val pauseType: String? = "",
    val paidPause: Boolean = false,
    val specialWorkingHours: List<String> = emptyList(),
    val shiftStart: LocalTime? = LocalTime.MIN,
    val shiftEnd: LocalTime? = LocalTime.MAX,
    val shiftHours: Double? = 24.0,
    val deleted: Boolean = false

) {
    fun toModel(): Signing {
        return Signing(
            identifier = Identifier(this.id),
            userId = this.userId,
            actionTimestamp = this.actionTimestamp,
            signingTimestamp = this.signingTimestamp,
            signingType = this.signingType,
            signingMode = this.signingMode,
            workingMode = this.workingMode,
            pauseType = this.pauseType,
            paidPause = this.paidPause,
            specialWorkingHours = this.specialWorkingHours,
            shiftStart = this.shiftStart,
            shiftEnd = this.shiftEnd,
            shiftHours = this.shiftHours,
            deleted = this.deleted
        )
    }

    companion object {
        fun fromModel(signing: Signing): SigningDTO {
            return SigningDTO(
                signing.identifier.id,
                signing.userId,
                signing.actionTimestamp,
                signing.signingTimestamp,
                signing.signingType,
                signing.signingMode,
                signing.workingMode,
                signing.pauseType,
                signing.paidPause,
                signing.specialWorkingHours,
                signing.shiftStart,
                signing.shiftEnd,
                signing.shiftHours,
                signing.deleted
            )
        }
    }
}

data class ListSigningDTO(
    val id: UUID = DEFAULT_UUID,
    val userId: Identifier = Identifier.default(),
    val actionTimestamp: LocalDateTime = LocalDateTime.MIN,
    val signingTimestamp: LocalDateTime = LocalDateTime.MIN,
    val signingType: SigningType = SigningType.WORKDAY_START,
    val signingMode: SigningMode = SigningMode.AUTOMATIC,
    val workingMode: WorkingMode = WorkingMode.ONSITE,
    val pauseType: String? = "",
    val paidPause: Boolean = false,
    val specialWorkingHours: List<String> = emptyList(),
    val shiftStart: LocalTime? = LocalTime.MIN,
    val shiftEnd: LocalTime? = LocalTime.MAX,
    val shiftHours: Double? = 24.0,
    val deleted: Boolean = false
) {
    companion object {
        fun fromModel(signing: Signing): ListSigningDTO {
            return ListSigningDTO(
                signing.identifier.id,
                signing.userId,
                signing.actionTimestamp,
                signing.signingTimestamp,
                signing.signingType,
                signing.signingMode,
                signing.workingMode,
                signing.pauseType,
                signing.paidPause,
                signing.specialWorkingHours,
                signing.shiftStart,
                signing.shiftEnd,
                signing.shiftHours,
                signing.deleted
            )
        }
    }
}

data class SigningGroupDTO(
    val lastSigning: SigningDTO,
    val oldSignings: List<SigningDTO>
)

typealias ListSigningCommandDTO = ListSigningCommand?

data class CreateSigningCommandDTO(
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
) {
    fun toModel(): CreateSigningCommand {
        return CreateSigningCommand(
            userId = userId,
            signingTimestamp = signingTimestamp,
            signingType = signingType,
            signingMode = signingMode,
            workingMode = workingMode,
            pauseType = pauseType,
            paidPause = paidPause,
            specialWorkingHours = specialWorkingHours,
            shiftStart = shiftStart,
            shiftEnd = shiftEnd,
            shiftHours = shiftHours
        )
    }
}

data class UpdateSigningCommandDTO(
    val userId: Identifier = Identifier.default(),
    val actionTimestamp: LocalDateTime = LocalDateTime.MIN,
    val signingTimestamp: LocalDateTime = LocalDateTime.MIN,
    val signingType: SigningType = SigningType.WORKDAY_START,
    val signingMode: SigningMode = SigningMode.AUTOMATIC,
    val workingMode: WorkingMode = WorkingMode.ONSITE,
    val pauseType: String = "",
    val paidPause: Boolean = false,
    val specialWorkingHours: List<String> = emptyList(),
    val shiftStart: LocalTime = LocalTime.MIN,
    val shiftEnd: LocalTime = LocalTime.MAX,
    val shiftHours: Double = 24.0,
    val deleted: Boolean = false
) {
    private var id: UUID? = null

    fun withId(id: UUID): UpdateSigningCommandDTO {
        this.id = id
        return this
    }

    fun toModel(): UpdateSigningCommand {
        return UpdateSigningCommand(
            id?.let {
                SigningDTO(
                    id = it,
                    userId = userId,
                    actionTimestamp = actionTimestamp,
                    signingTimestamp = signingTimestamp,
                    signingType = signingType,
                    signingMode = signingMode,
                    workingMode = workingMode,
                    pauseType = pauseType,
                    paidPause = paidPause,
                    specialWorkingHours = specialWorkingHours,
                    shiftStart = shiftStart,
                    shiftEnd = shiftEnd,
                    shiftHours = shiftHours,
                    deleted = deleted
                )
            }!!.toModel(),
        )
    }
}