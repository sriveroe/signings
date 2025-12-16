package com.movicoders.signings.infrastructure.ports.outgoing

import com.movicoders.commons.config.tenancy.ConditionalColumn
import com.movicoders.commons.infrastructure.persistence.types.Auditable
import com.movicoders.domain.model.tenancy.TenantContext
import com.movicoders.signings.domain.model.PauseTypologyType
import jakarta.persistence.*
import org.hibernate.annotations.TenantId
import java.util.*
import kotlin.time.Duration


@Entity
@Table(
    name = "pause_typologies", indexes = [
        Index(name = "idx_pause_typology_name", columnList = "name"),
        Index(name = "idx_pause_typology_active", columnList = "active"),
        Index(name = "idx_pause_typology_deleted", columnList = "deleted")
    ],
    uniqueConstraints = [
        UniqueConstraint(columnNames = ["name", TenantContext.TENANT_COLUMN])]
)
class PauseTypologyEntity : Auditable() {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null

    @Column
    var active: Boolean = false

    @Column
    var deleted: Boolean = false

    @Column
    var name: String = ""

    @Column
    var duration: Duration = Duration.ZERO

    @Column(name = "type", nullable = false)
    @Enumerated(EnumType.STRING)
    var type: PauseTypologyType = PauseTypologyType.UNPAID

    @ConditionalColumn("multitenancy")
    @Column(name = TenantContext.TENANT_COLUMN)
    @TenantId
    var tenantId: UUID? = null

    fun merge(other: PauseTypologyEntity) {
        this.name = other.name
        this.duration = other.duration
        this.type = other.type
    }
}