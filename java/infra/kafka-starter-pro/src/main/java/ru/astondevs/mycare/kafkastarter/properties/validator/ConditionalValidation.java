package ru.astondevs.mycare.kafkastarter.properties.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

/**
 * Кастомная аннотация валидации на уровне класса для запуска условной проверки
 * конфигурационных свойств Kafka-стартера.
 * <p>
 * Эта аннотация активирует {@link ConditionalValidator}, который, в свою очередь,
 * запускает валидацию для вложенных объектов свойств (продюсеров, консьюмеров)
 * только в том случае, если они явно включены в конфигурации.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ConditionalValidator.class)
@Documented
public @interface ConditionalValidation {

    /**
     * Сообщение об ошибке, которое будет отображаться, если валидация не пройдена.
     * (В нашей реализации переопределяется более точными сообщениями из дочерних проверок).
     *
     * @return Сообщение об ошибке по умолчанию.
     */
    String message() default "Conditional validation failed on one or more components";

    /**
     * Позволяет группировать валидации. Обязательный атрибут по спецификации.
     * <p>
     * Не используется напрямую, так как логика групп определяется внутри {@link ConditionalValidator}.
     *
     * @return Массив классов-групп.
     */
    Class<?>[] groups() default {};

    /**
     * Позволяет прикреплять к аннотации дополнительную мета-информацию. Обязательный атрибут по спецификации.
     * <p>
     * Не используется в данном стартере.
     *
     * @return Массив классов-payload'ов.
     */
    Class<? extends Payload>[] payload() default {};
}
