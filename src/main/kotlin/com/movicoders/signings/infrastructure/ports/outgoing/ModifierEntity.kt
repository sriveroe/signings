package com.movicoders.signings.infrastructure.ports.outgoing

import com.movicoders.commons.config.tenancy.ConditionalColumn
import com.movicoders.domain.model.tenancy.TenantContext
import jakarta.persistence.*
import org.hibernate.annotations.TenantId
import java.util.*

@Entity
@Table(
    name = "modifiers", indexes = [
        Index(name = "idx_modifier_name", columnList = "name"),
    ],
    uniqueConstraints = [
        UniqueConstraint(columnNames = ["name", TenantContext.TENANT_COLUMN])]
)
class ModifierEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null

    @Column
    var name: String = ""

    @ConditionalColumn("multitenancy")
    @Column(name = TenantContext.TENANT_COLUMN)
    @TenantId
    var tenantId: UUID? = null
}