package com.movicoders.signings.infrastructure.ports.outgoing

import com.movicoders.commons.infrastructure.persistence.extensions.toPage
import com.movicoders.commons.infrastructure.persistence.specifications.CustomSpecificationFacade
import com.movicoders.domain.model.DEFAULT_UUID
import com.movicoders.domain.model.filtering.Filter
import com.movicoders.domain.model.filtering.Page
import com.movicoders.domain.model.filtering.Pagination
import com.movicoders.domain.model.filtering.Sort
import com.movicoders.domain.model.tenancy.TenantContext
import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.exceptions.PauseTypologyCreationException
import com.movicoders.signings.domain.exceptions.PauseTypologyNotFoundException
import com.movicoders.signings.domain.model.PauseTypology
import com.movicoders.signings.domain.ports.outgoing.PauseTypologyPersistencePort
import jakarta.transaction.Transactional
import jakarta.validation.ConstraintViolationException
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.data.domain.PageRequest
import org.springframework.transaction.interceptor.TransactionAspectSupport
import org.springframework.data.domain.Sort as JPASort


private fun PauseTypology.toEntity(): PauseTypologyEntity {
    val entity = PauseTypologyEntity()
    entity.id = if (this.identifier.id == Identifier.default().id) null else this.identifier.id
    entity.active = true
    entity.name = this.name
    entity.duration = this.duration
    entity.type = this.type
    entity.tenantId = TenantContext.getTenant()
    return entity
}

private fun PauseTypologyEntity.toModel(): PauseTypology {
    val pauseTypology = PauseTypology(
        identifier = Identifier(this.id!!),
        name = this.name,
        this.type,
        this.duration
    )
    return pauseTypology
}

open class PauseTypologyPersistenceAdapter(
    private val repository: PauseTypologyRepository
) : PauseTypologyPersistencePort {

    @Transactional
    override fun save(pauseTypology: PauseTypology): Identifier {
        try {
            val entity = pauseTypology.toEntity()
            val persistedPauseTypology = repository.save(entity)
            return Identifier(persistedPauseTypology.id!!)
        } catch (e: DataIntegrityViolationException) {
            if (e.cause is ConstraintViolationException) {
                throw ConstraintViolationException(
                    "Duplicate key error: ${e.message}",
                    (e.cause as ConstraintViolationException).constraintViolations
                )
            } else {
                // La excepción original (DataIntegrityViolationException) puede haber marcado
                // la transacción como rollback-only en bajo nivel. Si convertimos y lanzamos
                // una excepción checked (PauseTypologyCreationException) sin marcar explícitamente
                // rollback, Spring intentará hacer commit y lanzará UnexpectedRollbackException.
                // Marcamos la transacción como rollback-only antes de lanzar la excepción de dominio.
                try {
                    TransactionAspectSupport.currentTransactionStatus().setRollbackOnly()
                } catch (_: Exception) {
                    // Si no hay transacción activa o falla obtener el estado, ignoramos y seguimos
                }
                throw PauseTypologyCreationException()
            }
        } catch (e: Exception) {
            println(e)
            try {
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly()
            } catch (_: Exception) {
                // Ignorar si no hay transacción activa
            }
            throw PauseTypologyCreationException()
        }
    }

    @Transactional
    override fun update(pauseTypology: PauseTypology): PauseTypology {
        val existingEntity = repository.findById(pauseTypology.identifier.id).get()
        val entity = pauseTypology.toEntity()
        existingEntity.merge(entity)
        return repository.save(existingEntity).toModel()
    }

    @Transactional
    override fun delete(identifier: Identifier): PauseTypology {
        val entity = repository.findById(identifier.id)
        if (!entity.isPresent) {
            throw PauseTypologyNotFoundException(identifier)
        }
        repository.deleteById(identifier.id)
        return entity.get().toModel()
    }

    override fun findById(identifier: Identifier): PauseTypology {
        val pauseTypology = repository.findById(identifier.id)
        return if (pauseTypology.isPresent) pauseTypology.get()
            .toModel() else throw PauseTypologyNotFoundException(identifier)
    }

    override fun findAllByIdIn(identifiers: Set<Identifier>): List<PauseTypology> {
        val cleanIdentifiers = identifiers.filter { it != Identifier(DEFAULT_UUID) }
        val pauseTypologys = repository.findAllByIdIn(cleanIdentifiers.map { it.id }.toSet())
        if (pauseTypologys.size < cleanIdentifiers.size) {
            val foundIds = pauseTypologys.map { it.id }
            val notFoundIds = cleanIdentifiers.filterNot { foundIds.contains(it.id) }
            throw PauseTypologyNotFoundException(notFoundIds)
        }
        return pauseTypologys.map { it.toModel() }
    }

    override fun list(filter: Filter, sort: Sort, pagination: Pagination): Page<PauseTypology> {
        val orders = sort.fields.map {
            JPASort.Order(
                JPASort.Direction.fromString(it.order.value),
                it.field
            )
        }

        val pageRequest = PageRequest.of((pagination.offset / pagination.limit), pagination.limit, JPASort.by(orders))

        val spec = CustomSpecificationFacade.getSpecification<PauseTypologyEntity>(filter)

        val page = repository.findAll(spec, pageRequest)

        return page.toPage().withContent(PauseTypologyEntity::toModel)
    }

}