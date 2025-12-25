package ru.astondevs.mycare.controller.integration.config;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Profile;

/**
 * Тестовая конфигурация для отключения JPA в {@code @WebMvcTest} тестах.
 * <p>
 * Исключает JPA auto-configuration, чтобы предотвратить попытки
 * загрузить JPA репозитории, сущности и DataSource в slice-тестах,
 * где они не нужны.
 * <p>
 */
@TestConfiguration
@Profile("test")
@EnableAutoConfiguration(exclude = {
        DataSourceAutoConfiguration.class,
        HibernateJpaAutoConfiguration.class,
        JpaRepositoriesAutoConfiguration.class
})
public class TestJpaConfig {

}
