package ru.astondevs.mycare.logging.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.core.annotation.Order;
import ru.astondevs.mycare.logging.filter.ReactiveStrictCorrelationFilter;
import ru.astondevs.mycare.logging.filter.ServletStrictCorrelationFilter;
import ru.astondevs.mycare.logging.logger.ReactiveAspectLogger;
import ru.astondevs.mycare.logging.logger.ServletAspectLogger;

/**
 * Основной конфигурационный класс-оркестратор для библиотеки логирования.
 * <p>
 * Этот класс отвечает за автоматическую настройку компонентов логирования в зависимости от типа
 * текущего веб-приложения (Servlet или Reactive).
 * <p>
 * Поддерживает глобальное отключение через свойство {@code logging.starter.enabled=false}.
 * <p>
 * Архитектурно конфигурация разделена на вложенные статические классы, чтобы избежать
 * ошибок загрузки классов ({@link ClassNotFoundException}) в средах, где отсутствуют
 * специфические библиотеки (например, Reactor в чистом Tomcat-окружении).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@AutoConfiguration
@ConditionalOnProperty(
    prefix = "logging.starter",
    name = "enabled",
    havingValue = "true",
    matchIfMissing = true
)
@Import(LoggerConfig.class)
public class LoggingAutoConfiguration {

    /**
     * Конфигурация, активируемая только в среде Spring MVC (Servlet API).
     * <p>
     * Инициализирует синхронный аспект логирования.
     */
    @Configuration(proxyBeanMethods = false)
    @ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
    static class ServletLoggingConfig {

        /**
         * Создает бин синхронного аспекта логирования.
         *
         * @return экземпляр {@link ServletAspectLogger}.
         */
        @Bean
        @ConditionalOnMissingBean
        public ServletAspectLogger servletAspectLogger() {
            return new ServletAspectLogger();
        }

        /**
         * Создает и регистрирует фильтр строгой проверки наличия Correlation ID.
         * <p>
         * Фильтр активируется только при явном включении свойства
         * {@code management.tracing.baggage.correlation.fail-on-missing=true}.
         * Регистрируется с наивысшим приоритетом, чтобы отклонить некорректные запросы
         * до начала выполнения бизнес-логики.
         *
         * @param objectMapper маппер для формирования JSON-ответа об ошибке.
         * @return регистрационный бин фильтра.
         */
        @Bean
        @ConditionalOnProperty(
            name = "management.tracing.baggage.correlation.fail-on-missing",
            havingValue = "true"
        )
        public FilterRegistrationBean<ServletStrictCorrelationFilter>
        servletStrictCorrelationFilter(ObjectMapper objectMapper) {

            ServletStrictCorrelationFilter filter = new ServletStrictCorrelationFilter(objectMapper);
            var registrationBean = new org.springframework.boot.web.servlet.FilterRegistrationBean<>(filter);
            registrationBean.setOrder(org.springframework.core.Ordered.HIGHEST_PRECEDENCE + 50);
            return registrationBean;
        }
    }

    /**
     * Конфигурация, активируемая только в среде Spring WebFlux (Reactive API).
     * <p>
     * Инициализирует реактивный аспект и специфичные для Reactor хуки.
     * Дополнительно проверяет наличие класса {@code Flux}, чтобы гарантировать совместимость.
     */
    @Configuration(proxyBeanMethods = false)
    @ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.REACTIVE)
    @ConditionalOnClass(name = "reactor.core.publisher.Flux")
    @Import(ReactorHooksConfig.class)
    static class ReactiveLoggingConfig {

        /**
         * Создает бин реактивного аспекта логирования.
         *
         * @return экземпляр {@link ReactiveAspectLogger}.
         */
        @Bean
        @ConditionalOnMissingBean
        public ReactiveAspectLogger reactiveAspectLogger() {
            return new ReactiveAspectLogger();
        }

        /**
         * Создает WebFilter строгой проверки наличия Correlation ID.
         * <p>
         * Фильтр активируется только при явном включении свойства
         * {@code management.tracing.baggage.correlation.fail-on-missing=true}.
         *
         * @param objectMapper маппер для формирования JSON-ответа об ошибке.
         * @return экземпляр {@link ReactiveStrictCorrelationFilter}.
         */
        @Bean
        @ConditionalOnProperty(
            name = "management.tracing.baggage.correlation.fail-on-missing",
            havingValue = "true"
        )
        @Order(org.springframework.core.Ordered.HIGHEST_PRECEDENCE + 50)
        public ReactiveStrictCorrelationFilter reactiveStrictCorrelationFilter(ObjectMapper objectMapper) {
            return new ReactiveStrictCorrelationFilter(objectMapper);
        }
    }
}
