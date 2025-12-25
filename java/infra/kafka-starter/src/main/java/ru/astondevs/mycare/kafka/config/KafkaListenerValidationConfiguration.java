package ru.astondevs.mycare.kafka.config;

import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListenerConfigurer;
import org.springframework.kafka.config.KafkaListenerEndpointRegistrar;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

/**
 * Конфигурация слушателей Kafka с поддержкой валидации входящих сообщений.
 * <p>
 * Если в класспасе присутствует {@link LocalValidatorFactoryBean}, регистрирует его как валидатор
 * для всех KafkaListener-методов, где используется аннотация {@code @Valid}.
 *
 * @author Mikhail Snikhovskii
 */

@Configuration
@ConditionalOnClass({KafkaConfiguration.class, LocalValidatorFactoryBean.class})
@RequiredArgsConstructor
public class KafkaListenerValidationConfiguration implements KafkaListenerConfigurer {

    private final Optional<LocalValidatorFactoryBean> validator;

    /**
     * Устанавливает валидатор для всех KafkaListener-методов.
     * <p>
     * Это позволяет использовать аннотацию {@code @Valid} в аргументах методов-слушателей и
     * автоматически валидировать входящие сообщения.
     *
     * @param registrar регистратор слушателей Kafka, через который устанавливается валидатор
     */
    @Override
    public void configureKafkaListeners(KafkaListenerEndpointRegistrar registrar) {
        validator.ifPresent(registrar::setValidator);
    }
}
