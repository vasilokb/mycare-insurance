package ru.astondevs.mycare.config

import org.springframework.boot.autoconfigure.jdbc.JdbcConnectionDetails
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import org.springframework.boot.testcontainers.service.connection.ServiceConnection
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.context.jdbc.Sql
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import org.testcontainers.containers.PostgreSQLContainer


@DataJpaTest
@Testcontainers
@ActiveProfiles("test")
@Sql(scripts = ["/test.sql"])
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class TestContainersConfig {
    companion object {
        @Container
        @ServiceConnection(type = [JdbcConnectionDetails::class])
        val POSTGRESQL_CONTAINER: PostgreSQLContainer<*>? =
            PostgreSQLContainer("postgres:16.3-alpine")
                .withUrlParam("stringtype", "unspecified")
                .withDatabaseName("property")
                .withInitScript("init.sql")
    }
}
