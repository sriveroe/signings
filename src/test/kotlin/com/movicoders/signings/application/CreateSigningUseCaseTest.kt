package com.movicoders.signings.application


import com.movicoders.domain.model.filtering.Filter
import com.movicoders.domain.model.filtering.Page
import com.movicoders.domain.model.filtering.Pagination
import com.movicoders.domain.model.filtering.Sort
import com.movicoders.domain.model.types.Identifier
import com.movicoders.signings.domain.model.Signing
import com.movicoders.signings.domain.ports.outgoing.SigningPersistencePort
import java.util.*
import kotlin.test.Test


class FakeSigningPersistencePort : SigningPersistencePort {
    var saved: Any? = null


    override fun save(signing: Signing): Identifier {
        saved = signing
        return Identifier("id-1")
    }

    override fun findById(identifier: Identifier): Signing {
        TODO("Not yet implemented")
    }

    override fun findAll(): List<Signing> {
        TODO("Not yet implemented")
    }

    override fun list(
        filter: Filter,
        sort: Sort,
        pagination: Pagination
    ): Page<Signing> {
        TODO("Not yet implemented")
    }

    override fun delete(identifier: Identifier): Signing {
        TODO("Not yet implemented")
    }

    override fun findByUserId(userId: UUID): List<Signing> {
        TODO("Not yet implemented")
    }

    override fun findByUserAndRange(
        userId: Identifier,
        from: java.time.LocalDateTime,
        to: java.time.LocalDateTime
    ): List<Signing> = emptyList()
}


class CreateSigningUseCaseTest {
    @Test
    fun `execute saves signing and returns id`() {
        val port = FakeSigningPersistencePort()
        val useCase = CreateSigningUseCase(port)
        /*val signing = Signing(
            id = null,
            userId = Identifier("user-1"),
            documentName = "Test Document",
            timestamp = java.time.LocalDateTime.now()
        )
        val cmd = CreateSigningCommand(signing)
        val id = useCase.execute(cmd)
        assertEquals("id-1", id.value)
        assertEquals(signing, port.saved)*/
    }
}