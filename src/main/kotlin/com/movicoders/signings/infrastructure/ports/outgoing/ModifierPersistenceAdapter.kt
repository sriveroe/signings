package com.movicoders.signings.infrastructure.ports.outgoing

import com.movicoders.commons.infrastructure.persistence.extensions.toPage
import com.movicoders.commons.infrastructure.persistence.specifications.CustomSpecificationFacade
import com.movicoders.domain.model.filtering.Filter
import com.movicoders.domain.model.filtering.Page
import com.movicoders.domain.model.filtering.Pagination
import com.movicoders.domain.model.filtering.Sort
import com.movicoders.domain.model.tenancy.TenantContext
import com.movicoders.signings.domain.exceptions.ModifierCreationException
import com.movicoders.signings.domain.exceptions.ModifierNotFoundException
import com.movicoders.signings.domain.model.Modifier
import com.movicoders.signings.domain.ports.outgoing.ModifierPersistencePort
import jakarta.transaction.Transactional
import jakarta.validation.ConstraintViolationException
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.data.domain.PageRequest
import org.springframework.transaction.interceptor.TransactionAspectSupport
import org.springframework.data.domain.Sort as JPASort


private fun Modifier.toEntity(): ModifierEntity {
    val entity = ModifierEntity()
    entity.name = this
    entity.tenantId = TenantContext.getTenant()
    return entity
}

private fun ModifierEntity.toModel(): Modifier {
    val modifier = this.name
    return modifier
}

open class ModifierPersistenceAdapter(
    private val repository: ModifierRepository
) : ModifierPersistencePort {

    @Transactional
    override fun save(modifier: Modifier): Modifier {
        try {
            val entity = modifier.toEntity()
            val persistedModifier = repository.save(entity)
            return persistedModifier.toModel()
        } catch (e: DataIntegrityViolationException) {
            if (e.cause is ConstraintViolationException) {
                throw ConstraintViolationException(
                    "Duplicate key error: ${e.message}",
                    (e.cause as ConstraintViolationException).constraintViolations
                )
            } else {
                // La excepción original (DataIntegrityViolationException) puede haber marcado
                // la transacción como rollback-only en bajo nivel. Si convertimos y lanzamos
                // una excepción checked (ModifierCreationException) sin marcar explícitamente
                // rollback, Spring intentará hacer commit y lanzará UnexpectedRollbackException.
                // Marcamos la transacción como rollback-only antes de lanzar la excepción de dominio.
                try {
                    TransactionAspectSupport.currentTransactionStatus().setRollbackOnly()
                } catch (_: Exception) {
                    // Si no hay transacción activa o falla obtener el estado, ignoramos y seguimos
                }
                throw ModifierCreationException()
            }
        } catch (e: Exception) {
            println(e)
            try {
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly()
            } catch (_: Exception) {
                // Ignorar si no hay transacción activa
            }
            throw ModifierCreationException()
        }
    }

    override fun delete(modifier: Modifier): Modifier {
        val entity = repository.findByName(modifier)
        if (!entity.isPresent) {
            throw ModifierNotFoundException(modifier)
        }
        val value = entity.get()
        repository.delete(value)
        return value.toModel()
    }


    override fun list(filter: Filter, sort: Sort, pagination: Pagination): Page<Modifier> {
        val orders = sort.fields.map {
            JPASort.Order(
                JPASort.Direction.fromString(it.order.value),
                it.field
            )
        }

        val pageRequest = PageRequest.of((pagination.offset / pagination.limit), pagination.limit, JPASort.by(orders))

        val spec = CustomSpecificationFacade.getSpecification<ModifierEntity>(filter)

        val page = repository.findAll(spec, pageRequest)

        return page.toPage().withContent(ModifierEntity::toModel)
    }

}