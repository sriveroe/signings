package com.movicoders.signings.infrastructure.ports.outgoing

import com.movicoders.signings.SigningsTestConfiguration
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.annotation.DirtiesContext
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.junit.jupiter.Testcontainers


@SpringBootTest(classes = [SigningsTestConfiguration::class])
@ActiveProfiles("test")
@DirtiesContext
@Testcontainers
open class TestContainerIntegrationTest {


    companion object {
        @JvmField
        val postgres: PostgreSQLContainer<*> = PostgreSQLContainer("postgres:17-alpine")
            .withDatabaseName("timeshift")
            .withUsername("postgres")
            .withPassword("postgres")

        @JvmStatic
        @DynamicPropertySource
        fun properties(registry: DynamicPropertyRegistry) {
            postgres.start()
            registry.add("app.database.driver") { "org.postgresql.Driver" }
            registry.add("app.database.url") { postgres.jdbcUrl }
            registry.add("app.database.username") { postgres.username }
            registry.add("app.database.password") { postgres.password }
            registry.add("app.encryption.key") { "a9N6aBd8Z9z9l4WgIN8EAr5iK2d2Z5tzVqPYOB0Jj2Y=" }
            registry.add("app.multitenancy") { true }
        }
    }

    //TODO: Implement tests here
}
