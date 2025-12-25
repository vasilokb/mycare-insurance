package ru.astondevs.mycare.repository

import org.springframework.boot.autoconfigure.jdbc.JdbcConnectionDetails
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import org.springframework.boot.testcontainers.service.connection.ServiceConnection
import org.springframework.test.annotation.DirtiesContext
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.context.jdbc.Sql
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import java.time.Duration

@DataJpaTest
@Testcontainers
@DirtiesContext
@ActiveProfiles("testcontainers")
@Sql(scripts = ["/test.sql"])
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
abstract class IntegrationTest {

    companion object {
        @JvmStatic
        @Container
        @ServiceConnection(type = [JdbcConnectionDetails::class])
        val POSTGRESQL_CONTAINER: PostgreSQLContainer<*> = PostgreSQLContainer("postgres:16.3-alpine")
            .withUrlParam("stringtype", "unspecified")
            .withDatabaseName("risks")
            .withInitScript("init.sql")
            .withStartupTimeout(Duration.ofSeconds(60))
    }
}