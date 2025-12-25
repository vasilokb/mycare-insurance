package ru.astondevs.mycare.dto.notification;

import ru.astondevs.mycare.model.entity.NotificationAttempt;

/**
 * DTO, содержащий все данные, необходимые конкретному
 * каналу ({@link ru.astondevs.mycare.service.notification.channel.NotificationChannel})
 * для выполнения отправки.
 * <p>
 * Является контрактом данных, передаваемых в метод {@code channel.send()}.
 *
 * @param attempt         Сущность-аудит (содержит recipientAddress, channelType и т.д.).
 * @param renderedSubject Готовый, отрендеренный заголовок (тема) сообщения.
 * @param renderedBody    Готовое, отрендеренное тело сообщения (HTML/Text).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public record NotificationPayload(
    NotificationAttempt attempt,
    String renderedSubject,
    String renderedBody
) {}
