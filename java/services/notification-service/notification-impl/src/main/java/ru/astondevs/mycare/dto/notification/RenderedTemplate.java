package ru.astondevs.mycare.dto.notification;

/**
 * DTO, содержащий финальный, готовый к отправке контент.
 * <p>
 * Является контрактом возвращаемого значения для
 * {@link ru.astondevs.mycare.service.notification.rule.TemplateRenderingService}.
 *
 * @param subject Готовая строка для темы письма.
 * @param body    Готовая строка для тела письма (HTML/Text).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public record RenderedTemplate(
    String subject,
    String body
) {}
