package ru.astondevs.mycare.kafkastarter.properties.validator;

import jakarta.validation.groups.Default;

/**
 * Маркерный интерфейс для группы валидации, применяемой к свойствам MDC.
 * <p>
 * Используется в {@link ConditionalValidator} для запуска проверок,
 * только если {@code starter.kafka.mdc.enabled = true}.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface MdcValidationGroup extends Default {
}
