package ru.astondevs.mycare.kafkastarter.properties.validator; // Создай новый пакет

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Кастомная аннотация валидации на уровне класса для проверки консистентности SSL-конфигурации.
 * <p>
 * Эта аннотация используется для проверки сложных правил, которые не могут быть выражены
 * стандартными аннотациями на уровне полей. Например, она проверяет, что пароль для
 * keystore/truststore указан, если указан путь к соответствующему файлу.
 * <p>
 * Логика валидации реализована в классе {@link SslConfigValidator}.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = SslConfigValidator.class)
public @interface ValidSslConfig {

    /**
     * Сообщение об ошибке, которое будет отображаться, если валидация не пройдена.
     *
     * @return Сообщение об ошибке по умолчанию.
     */
    String message() default "Invalid SSL configuration";

    /**
     * Позволяет группировать валидации. Обязательный атрибут по спецификации.
     * <p>
     * Не используется напрямую, так как логика групп определяется внутри {@link SslConfigValidator}.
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
