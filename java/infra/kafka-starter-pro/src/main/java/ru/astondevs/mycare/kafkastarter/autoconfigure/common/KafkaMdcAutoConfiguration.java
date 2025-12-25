package ru.astondevs.mycare.kafkastarter.autoconfigure.common;

import io.micrometer.tracing.Tracer;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.lang.NonNull;
import ru.astondevs.mycare.kafkastarter.interceptor.GenericMdcRecordInterceptor;
import ru.astondevs.mycare.kafkastarter.interceptor.MdcContextTransformer;
import ru.astondevs.mycare.kafkastarter.processor.KafkaErrorProcessor;
import ru.astondevs.mycare.kafkastarter.properties.common.MdcProperties;

/**
 * Автоконфигурация для настройки сквозной трассировки (MDC + Baggage)
 * для входящих сообщений (Консьюмеров).
 * <p>
 * <b>Архитектурные особенности:</b>
 * <ul>
 * <li><b>Lazy Binding:</b> Использует {@link Binder} для "ленивого" чтения свойств из {@link Environment}.
 * Это критически важно для разрыва циклической зависимости, которая возникает при использовании
 * {@link BeanPostProcessor} (который создается очень рано) вместе с {@code @ConfigurationProperties} бинами.</li>
 * <li><b>Consumer-Only:</b> Данная конфигурация настраивает интерцепторы только для Консьюмеров.
 * Для Продюсеров (исходящие сообщения) стартер полагается на автоматическую инструментацию
 * {@code micrometer-tracing} (для {@code KafkaTemplate}) или ручную обработку в {@code OutboxService}
 * (для Debezium).</li>
 * <li><b>Hybrid Tracing:</b> Поддерживает гибридный режим, заполняя одновременно и {@link org.slf4j.MDC}
 * (для логов), и {@link io.micrometer.tracing.BaggageInScope} (для распределенной трассировки).</li>
 * </ul>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@AutoConfiguration
@ConditionalOnProperty(
    prefix = "starter.kafka.mdc",
    name = "enabled",
    havingValue = "true"
)
public class KafkaMdcAutoConfiguration {

    /**
     * Вспомогательный метод для "ленивого" получения свойств MDC.
     * <p>
     * Позволяет получить экземпляр {@link MdcProperties} без необходимости
     * инжектировать его как бин, что предотвращает раннюю инициализацию
     * конфигурационных свойств и разрывает цикл зависимостей в {@code BeanPostProcessor}.
     *
     * @param environment Окружение Spring.
     * @return Сконфигурированный объект свойств.
     */
    private MdcProperties getMdcProperties(Environment environment) {

        return Binder.get(environment)
            .bind("starter.kafka.mdc", MdcProperties.class)
            .orElseGet(MdcProperties::new);
    }

    /**
     * Создает бин {@link GenericMdcRecordInterceptor} для императивных (SERVLET) приложений.
     * <p>
     * Этот интерцептор будет внедрен в контейнер слушателей для перехвата
     * каждого сообщения и извлечения контекста перед вызовом бизнес-логики.
     *
     * @param environment    Окружение для ленивого связывания свойств.
     * @param tracerProvider Провайдер для {@link Tracer}. Если трассировка отключена
     * или не настроена, {@code Tracer} будет {@code null},
     * и интерцептор будет работать только с MDC.
     * @return Экземпляр перехватчика.
     */
    @Bean
    @ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
    public GenericMdcRecordInterceptor<?, ?> mdcRecordInterceptor(
        Environment environment,
        ObjectProvider<Tracer> tracerProvider
    ) {
        return new GenericMdcRecordInterceptor<>(
            getMdcProperties(environment),
            tracerProvider.getIfAvailable()
        );
    }

    /**
     * Создает статический {@link BeanPostProcessor} для настройки фабрики контейнеров.
     * <p>
     * <b>Почему static?</b> Метод обязан быть статическим, чтобы бин пост-процессора
     * мог быть создан на самых ранних этапах жизненного цикла контекста,
     * не вызывая преждевременной инициализации конфигурационного класса.
     * <p>
     * Пост-процессор находит бин {@link ConcurrentKafkaListenerContainerFactory}
     * и регистрирует в нем созданный ранее {@link GenericMdcRecordInterceptor}.
     *
     * @param environment         Окружение Spring.
     * @param interceptorProvider Провайдер для получения бина интерцептора (lazy).
     * @return Экземпляр пост-процессора.
     */
    @Bean
    @ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
    public static BeanPostProcessor kafkaMdcBeanPostProcessor(
        Environment environment,
        ObjectProvider<GenericMdcRecordInterceptor<?, ?>> interceptorProvider
    ) {
        return new BeanPostProcessor() {

            @SuppressWarnings({"rawtypes", "unchecked"})
            @Override
            public Object postProcessAfterInitialization(
                @NonNull Object bean,
                @NonNull String beanName) throws BeansException {

                if (bean instanceof ConcurrentKafkaListenerContainerFactory listenerContainerFactory) {

                    GenericMdcRecordInterceptor<?, ?> interceptor = interceptorProvider.getIfAvailable();
                    if (interceptor != null) {
                        listenerContainerFactory.setRecordInterceptor(interceptor);
                    }
                }
                return bean;
            }
        };
    }

    /**
     * Создает бин {@link MdcContextTransformer} для реактивных (REACTIVE) приложений.
     * <p>
     * В реактивном стеке нет {@code BeanPostProcessor} для фабрик. Вместо этого
     * разработчик должен использовать этот трансформер явно в своем реактивном потоке
     * ({@code .transform(mdcContextTransformer)}).
     *
     * @param environment            Окружение для ленивого связывания свойств.
     * @param errorProcessorProvider Провайдер для {@link KafkaErrorProcessor} (обработка ошибок в потоке).
     * @param tracerProvider         Провайдер для {@link Tracer} (Baggage).
     * @return Экземпляр трансформера для использования в WebFlux.
     */
    @Bean
    @ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.REACTIVE)
    public MdcContextTransformer<?, ?> mdcContextTransformer(
        Environment environment,
        ObjectProvider<KafkaErrorProcessor> errorProcessorProvider,
        ObjectProvider<Tracer> tracerProvider
    ) {
        return new MdcContextTransformer<>(
            getMdcProperties(environment),
            errorProcessorProvider.getIfAvailable(),
            tracerProvider.getIfAvailable()
        );
    }
}
