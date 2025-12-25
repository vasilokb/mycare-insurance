package ru.astondevs.mycare.config.mail;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

/**
 * Конфигурационные свойства для интеграции с MailerSend API.
 * <p>
 * Использует {@link ConfigurationProperties} для биндинга из {@code application.yml}
 * (префикс: {@code app.integration.mailersend}).
 * <p>
 * Аннотация {@link Validated} гарантирует, что приложение
 * не запустится, если обязательные поля (e.g., api-token)
 * не предоставлены.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Component
@ConfigurationProperties(prefix = "app.integration.mailersend")
@Validated
@Getter
@Setter
public class MailersendProperties {

    /**
     * API токен для аутентификации в MailerSend.
     * (e.g., {@code app.integration.mailersend.api-token})
     */
    @NotBlank(message = "API токен MailerSend (app.integration.mailersend.api-token) обязателен")
    private String apiToken;

    /**
     * Email-адрес "От" (e.g., "no-reply@mycare.ru").
     * (e.g., {@code app.integration.mailersend.from-email})
     */
    @NotBlank
    @Email
    private String fromEmail;

    /**
     * Имя "От" (e.g., "MyCare Notifications").
     * (e.g., {@code app.integration.mailersend.from-name})
     */
    @NotBlank
    private String fromName;
}
