package ru.astondevs.mycare.kafkastarter.properties.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.util.StringUtils;
import ru.astondevs.mycare.kafkastarter.properties.common.SslProperties;

/**
 * Класс-валидатор, содержащий логику для аннотации {@link ValidSslConfig}.
 * <p>
 * Проверяет, что для указанных {@code keystore-location} и {@code truststore-location}
 * также предоставлены все необходимые пароли. Это обеспечивает отказоустойчивость
 * конфигурации и предоставляет пользователю понятные сообщения об ошибках при запуске
 * приложения.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public class SslConfigValidator implements ConstraintValidator<ValidSslConfig, SslProperties> {

    /**
     * Основной метод, выполняющий логику валидации объекта {@link SslProperties}.
     * <p>
     * Делегирует проверку keystore и truststore специализированным приватным методам.
     *
     * @param sslProperties Объект со свойствами SSL, который необходимо проверить.
     * @param context       Контекст, в рамках которого происходит валидация.
     * @return {@code true}, если конфигурация валидна, иначе {@code false}.
     */
    @Override
    public boolean isValid(SslProperties sslProperties, ConstraintValidatorContext context) {

        if (sslProperties == null || !StringUtils.hasText(sslProperties.getProtocol())) {
            return true;
        }

        boolean isKeystoreValid = validateKeystore(context, sslProperties);
        boolean isTruststoreValid = validateTruststore(context, sslProperties);

        return isKeystoreValid && isTruststoreValid;
    }

    /**
     * Проверяет консистентность конфигурации Keystore.
     * <p>
     * Если указан {@code keystore-location}, то также должны быть указаны
     * {@code keystore-password} и {@code key-password}.
     *
     * @param context Контекст валидации для регистрации нарушений.
     * @param sslProperties   Объект со свойствами SSL.
     * @return {@code true}, если конфигурация Keystore валидна.
     */
    private boolean validateKeystore(
        ConstraintValidatorContext context,
        SslProperties sslProperties
    ) {
        if (StringUtils.hasText(sslProperties.getKeystoreLocation())) {
            boolean valid = true;

            if (!StringUtils.hasText(sslProperties.getKeystorePassword())) {
                addViolation(
                    context,
                    "keystorePassword",
                    "keystore-password must be provided when keystore-location is set"
                );
                valid = false;
            }

            if (!StringUtils.hasText(sslProperties.getKeyPassword())) {
                addViolation(
                    context,
                    "keyPassword",
                    "key-password must be provided when keystore-location is set"
                );
                valid = false;
            }
            return valid;
        }
        return true;
    }

    /**
     * Проверяет консистентность конфигурации Truststore.
     * <p>
     * Если указан {@code truststore-location}, то также должен быть указан
     * {@code truststore-password}.
     *
     * @param context Контекст валидации для регистрации нарушений.
     * @param sslProperties   Объект со свойствами SSL.
     * @return {@code true}, если конфигурация Truststore валидна.
     */
    private boolean validateTruststore(
        ConstraintValidatorContext context,
        SslProperties sslProperties
    ) {
        if (StringUtils.hasText(sslProperties.getTruststoreLocation())
            && !StringUtils.hasText(sslProperties.getTruststorePassword())) {

            addViolation(context,
                "truststorePassword",
                "truststore-password must be provided when truststore-location is set"
            );
            return false;
        }
        return true;
    }

    /**
     * Вспомогательный метод-конструктор для создания и регистрации кастомного нарушения валидации.
     *
     * @param context Контекст валидации.
     * @param node    Имя поля, к которому относится ошибка.
     * @param message Текст сообщения об ошибке.
     */
    private void addViolation(
        ConstraintValidatorContext context,
        String node,
        String message
    ) {
        context.disableDefaultConstraintViolation();

        context.buildConstraintViolationWithTemplate(message)
            .addPropertyNode(node)
            .addConstraintViolation();
    }
}
