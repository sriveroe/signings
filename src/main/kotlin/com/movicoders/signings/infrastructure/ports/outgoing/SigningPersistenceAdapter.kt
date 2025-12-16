package com.movicoders.signings.infrastructure.ports.outgoing

import com.movicoders.commons.infrastructure.persistence.extensions.toPage
import com.movicoders.commons.infrastructure.persistence.specifications.CustomSpecificationFacade
import com.movicoders.domain.model.filtering.Filter
import com.movicoders.domain.model.filtering.Page
import com.movicoders.domain.model.filtering.Pagination
import com.movicoders.domain.model.filtering.Sort
import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.Signing
import com.movicoders.signings.domain.ports.outgoing.SigningPersistencePort
import org.springframework.data.domain.PageRequest
import java.time.LocalDateTime
import java.util.*
import org.springframework.data.domain.Sort as JPASort


fun Signing.toEntity(
    signingGroupId: UUID,
    isCurrent: Boolean = true
) = SigningEntity(
    id = if (this.identifier.id == Identifier.default().id) null else this.identifier.id,
    signingGroupId = signingGroupId,
    userId = this.userId.id,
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
    isCurrent = isCurrent
)


fun SigningEntity.toModel() = Signing(
    identifier = Identifier.fromUUID(id) ?: Identifier.default(),
    userId = Identifier(this.userId),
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
    shiftHours = this.shiftHours
)

open class SigningPersistenceAdapter(
    private val repository: SigningRepository
) : SigningPersistencePort {

    override fun save(signing: Signing): Identifier {
        val entity = signing.toEntity(
            signingGroupId = UUID.randomUUID(),
            isCurrent = true
        )

        val savedEntity = repository.save(entity)
        return Identifier(savedEntity.id!!)
    }

    override fun findById(identifier: Identifier): Signing {
        val signing = repository.findById(identifier.id)
        return if (signing.isPresent) {
            signing.get().toModel()
        } else throw Exception()
    }

    override fun findAll(): List<Signing> {
        val entities = repository.findAllByIsCurrentTrue()
        return entities.map { it.toModel() }
    }

    override fun list(filter: Filter, sort: Sort, pagination: Pagination): Page<Signing> {
        val orders = sort.fields.map {
            JPASort.Order(
                JPASort.Direction.fromString(it.order.value),
                it.field
            )
        }

        val pageRequest = PageRequest.of(
            pagination.offset / pagination.limit,
            pagination.limit,
            JPASort.by(orders)
        )

        val spec = CustomSpecificationFacade
            .getSpecification<SigningEntity>(filter)
            .and { root, _, cb -> cb.isTrue(root.get("isCurrent")) }

        val page = repository.findAll(spec, pageRequest)

        return page.toPage().withContent { it.toModel() }
    }

    override fun delete(identifier: Identifier): Signing {
        val current = repository.findBySigningGroupIdAndIsCurrentTrue(identifier.id)
            ?: throw Exception()

        current.isCurrent = false
        repository.save(current)

        return current.toModel()
    }

    override fun findByUserId(userId: UUID): List<Signing> {
        return repository
            .findAllByUserIdAndIsCurrentTrue(userId)
            .map { it.toModel() }
    }

    override fun findByUserAndRange(
        userId: Identifier,
        start: LocalDateTime,
        end: LocalDateTime
    ): List<Signing> {

        return repository
            .findByUserIdAndSigningTimestampBetweenAndIsCurrentTrue(
                userId.id,
                start,
                end
            )
            .map { it.toModel() }
    }

    override fun findBySigningGroupIdAndIsCurrentTrue(signingGroupId: UUID): Signing? {
        return repository.findBySigningGroupIdAndIsCurrentTrue(signingGroupId)?.toModel()
    }

    override fun findAllBySigningGroupIdOrderByActionTimestampDesc(signingGroupId: UUID): List<Signing> {
        return repository.findAllBySigningGroupIdOrderByActionTimestampDesc(signingGroupId).map {it.toModel()}
    }

    override fun findAllByUserIdAndIsCurrentTrue(userId: UUID): List<Signing> {
        return repository.findAllByUserIdAndIsCurrentTrue(userId).map {it.toModel()}
    }
}