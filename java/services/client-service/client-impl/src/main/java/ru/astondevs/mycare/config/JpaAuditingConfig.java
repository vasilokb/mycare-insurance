package ru.astondevs.mycare.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Конфигурация для JPA Auditing.
 * <p>
 * Вынесена в отдельный класс согласно рекомендациям Spring Boot:
 * https://docs.spring.io/spring-boot/reference/testing/spring-boot-applications.html#testing.spring-boot-applications.user-configuration-and-slicing
 * <p>
 * Это позволяет избежать загрузки JPA Auditing в slice-тестах (например, {@code @WebMvcTest}),
 * где нет JPA сущностей и метамодели, что вызывает ошибки при поднятии контекста.
 */
@Configuration(proxyBeanMethods = false)
@EnableJpaAuditing
public class JpaAuditingConfig {

}

