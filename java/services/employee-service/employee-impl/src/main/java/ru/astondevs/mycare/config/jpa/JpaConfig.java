package ru.astondevs.mycare.config.jpa;


import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Конфигурационный класс для настройки инфраструктуры JPA.
 * <p>
 * Основная задача этого класса — активация механизма аудита сущностей через аннотацию
 * {@link EnableJpaAuditing}. Это позволяет автоматически заполнять поля, помеченные
 * аннотациями {@code @CreatedDate}, {@code @LastModifiedDate} и другими.
 * <p>
 * <b>Архитектурное примечание:</b>
 * Конфигурация вынесена из основного класса приложения в этот отдельный компонент
 * для предотвращения ошибок инициализации контекста (например, "JPA metamodel must not be empty")
 * при запуске интеграционных "слайс-тестов" (таких как {@code @WebMvcTest}).
 * Это позволяет тестировать контроллеры изолированно, не поднимая слой работы с базой данных.
 *
 * @author Ivan Sakharov
 * @since 12/17/2025
 */
@Configuration(proxyBeanMethods = false)
@EnableJpaAuditing
public class JpaConfig {

}
