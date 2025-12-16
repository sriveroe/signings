package com.movicoders.signings.infrastructure.ports.outgoing

import com.movicoders.domain.model.tenancy.TenantContext
import com.movicoders.signings.domain.model.SigningMode
import com.movicoders.signings.domain.model.SigningType
import com.movicoders.signings.domain.model.WorkingMode
import jakarta.persistence.*
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.*


@Entity
@Table(
    name = "signings", indexes = [
        Index(name = "idx_signings_user", columnList = "userid"),
        Index(name = "idx_signings_pause", columnList = "pausetype"),
        Index(name = "idx_signings_group", columnList = "signingGroupId"),
        Index(name = "idx_signings_current", columnList = "isCurrent")
    ],
    uniqueConstraints = [UniqueConstraint(columnNames = ["userid", "pausetype", TenantContext.TENANT_COLUMN])]
)
open class SigningEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    open var id: UUID? = null,

    @Column(nullable = false, updatable = false)
    val signingGroupId: UUID,

    @Column(nullable = false)
    open var userId: UUID,


    @Column(nullable = false)
    open val actionTimestamp: LocalDateTime = LocalDateTime.now(),


    @Column(nullable = false)
    open val signingTimestamp: LocalDateTime = LocalDateTime.now(),


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    open val signingType: SigningType = SigningType.WORKDAY_START,


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    open val signingMode: SigningMode = SigningMode.AUTOMATIC,


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    open val workingMode: WorkingMode = WorkingMode.ONSITE,


    @Column(nullable = false)
    open val pauseType: String? = null,


    @Column(nullable = false)
    open val paidPause: Boolean = true,

    @Column(nullable = false)
    var isCurrent: Boolean = true,


    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "signing_special_hours", joinColumns = [JoinColumn(name = "signing_id")])
    @Column(name = "hour")
    open val specialWorkingHours: List<String> = emptyList(),

    @Column(nullable = false)
    open val shiftStart: LocalTime? = LocalTime.MIN,


    @Column(nullable = false)
    open val shiftEnd: LocalTime? = LocalTime.MAX,


    @Column(nullable = false)
    open val shiftHours: Double? = 24.0
) {

    @Suppress("unused")
    protected constructor() : this(
        id = UUID.randomUUID(),
        userId = UUID.randomUUID(),
        signingGroupId = UUID.randomUUID(),
        actionTimestamp = LocalDateTime.MIN,
        signingTimestamp = LocalDateTime.MIN,
        signingType = SigningType.WORKDAY_START,
        signingMode = SigningMode.AUTOMATIC,
        workingMode = WorkingMode.ONSITE,
        pauseType = "",
        paidPause = false,
        isCurrent = true,
        specialWorkingHours = emptyList(),
        shiftStart = LocalTime.MIN,
        shiftEnd = LocalTime.MIN,
        shiftHours = 0.0
    )

}