package ru.astondevs.mycare.kafkastarter.properties.validator;

import jakarta.validation.groups.Default;

/**
 * Маркерный интерфейс для группы валидации, применяемой к свойствам консьюмера.
 * <p>
 * Используется для условного запуска проверок только для тех конфигурационных блоков,
 * которые включены ({@code .enabled = true}). Наследуется от {@link Default},
 * чтобы включать в себя стандартные проверки без указания группы.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface ConsumerValidationGroup extends Default {}
