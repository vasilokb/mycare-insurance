package ru.astondevs.mycare.starterexceptionhandler.config;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.tracing.Tracer;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import ru.astondevs.mycare.starterexceptionhandler.handler.ExceptionHandlerDelegate;
import ru.astondevs.mycare.starterexceptionhandler.service.ErrorLogEnricher;
import ru.astondevs.mycare.starterexceptionhandler.service.ErrorResponseFactory;
import ru.astondevs.mycare.starterexceptionhandler.service.ErrorTraceEnricher;
import ru.astondevs.mycare.starterexceptionhandler.service.HttpStatusResolver;
import ru.astondevs.mycare.starterexceptionhandler.service.MetricsService;
import ru.astondevs.mycare.starterexceptionhandler.service.impl.*;

/**
 * Базовая автоконфигурация обработчика исключений.
 * <p>
 * Создает общие для всех веб-окружений (Servlet и Reactive) бины,
 * составляющие ядро системы обработки ошибок.
 * Использует {@link ObjectProvider} для безопасной работы с опциональными зависимостями.
 * <p>
 * Стартер можно полностью отключить, установив свойство {@code mycare.exception-handler.enabled=false}.
 * По умолчанию (если свойство отсутствует) конфигурация активна.
 *
 * @author Ivan Sergienko
 * @since 1.1.0
 */
@AutoConfiguration
@EnableConfigurationProperties(ErrorMessagesProperties.class)
@ConditionalOnProperty(
    prefix = "mycare.exception-handler",
    name = "enabled",
    havingValue = "true",
    matchIfMissing = true
)
public class BaseExceptionHandlerAutoConfiguration {

    /**
     * Создает базовый резолвер HTTP-статусов.
     * <p>
     * Этот компонент реализует общую логику определения статуса на основе аннотаций
     * и маркерных интерфейсов. В конкретных веб-стеках он может быть обернут в декораторы.
     *
     * @return экземпляр {@link CommonHttpStatusResolver}.
     */
    @Bean
    public CommonHttpStatusResolver commonHttpStatusResolver() {
        return new CommonHttpStatusResolver();
    }

    /**
     * Создает сервис для структурного обогащения логов.
     * Отвечает за принятие решения о том, с каким уровнем (WARN/ERROR) писать лог.
     *
     * @return стандартная реализация {@link DefaultErrorLogEnricher}.
     */
    @Bean
    public ErrorLogEnricher errorLogEnricher() {
        return new DefaultErrorLogEnricher();
    }

    /**
     * Создает сервис интеграции с распределенной трассировкой.
     * <p>
     * Использует {@link ObjectProvider} для получения бина {@link Tracer}.
     * Если приложение не использует трассировку (нет зависимостей Sleuth/Micrometer Tracing),
     * метод {@code getIfAvailable()} вернет {@code null}, и сервис перейдет в режим заглушки.
     *
     * @param tracerProvider провайдер опциональной зависимости трейсера.
     * @return безопасный экземпляр сервиса трассировки.
     */
    @Bean
    public ErrorTraceEnricher errorTraceEnricher(ObjectProvider<Tracer> tracerProvider) {
        return new ErrorTraceEnricherImpl(tracerProvider.getIfAvailable());
    }

    /**
     * Создает фабрику для формирования тел ответов.
     *
     * @param properties конфигурационные свойства с текстами ошибок.
     * @return фабрика, настроенная согласно properties.
     */
    @Bean
    public ErrorResponseFactory errorResponseFactory(ErrorMessagesProperties properties) {
        return new ErrorResponseFactoryImpl(properties);
    }

    /**
     * Создает сервис сбора метрик ошибок (Application Metrics).
     * <p>
     * Аналогично трассировке, использует {@link ObjectProvider} для безопасного
     * получения {@link MeterRegistry}. Это предотвращает падение приложения,
     * если Spring Boot Actuator не подключен.
     *
     * @param registryProvider провайдер опциональной зависимости реестра метрик.
     * @return безопасный экземпляр сервиса метрик.
     */
    @Bean
    public MetricsService metricsService(ObjectProvider<MeterRegistry> registryProvider) {
        return new MicrometerMetricsServiceImpl(registryProvider.getIfAvailable());
    }

    /**
     * Создаёт центральный оркестратор обработки исключений (Facade).
     * <p>
     * Этот метод собирает все сервисные компоненты воедино.
     * {@code applicationName} извлекается из `Environment` здесь, в конфигурации, и передается в конструктор
     * делегата как простая строка. Это позволяет сохранить {@link ExceptionHandlerDelegate}
     * чистым от Spring-аннотаций (`@Value`), упрощая его Unit-тестирование.
     *
     * @param logEnricher        сервис логирования.
     * @param traceEnricher      сервис трассировки.
     * @param responseFactory    фабрика ответов.
     * @param httpStatusResolver резолвер статусов (здесь базовый, но в Runtime прилетит @Primary бин стека).
     * @param metricsService     сервис метрик.
     * @param applicationName    имя приложения (из {@code spring.application.name}), по умолчанию "unknown-service".
     * @return настроенный экземпляр делегата.
     */
    @Bean
    public ExceptionHandlerDelegate exceptionHandlerDelegate(
        ErrorLogEnricher logEnricher,
        ErrorTraceEnricher traceEnricher,
        ErrorResponseFactory responseFactory,
        HttpStatusResolver httpStatusResolver,
        MetricsService metricsService,
        @Value("${spring.application.name:unknown-service}") String applicationName
    ) {
        return new ExceptionHandlerDelegate(
            metricsService,
            logEnricher,
            traceEnricher,
            responseFactory,
            httpStatusResolver,
            applicationName
        );
    }
}
