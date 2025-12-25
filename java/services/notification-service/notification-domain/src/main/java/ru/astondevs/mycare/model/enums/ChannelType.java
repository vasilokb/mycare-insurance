package ru.astondevs.mycare.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Тип канала, по которому может быть отправлено уведомление.
 * <p>
 * Используется для выбора:
 * <ol>
 * <li>Адреса доставки (см. {@link ru.astondevs.mycare.model.entity.ClientChannelPreference}).</li>
 * <li>Шаблона (см. {@link ru.astondevs.mycare.model.entity.NotificationTemplate}).</li>
 * <li>Стратегии отправки (см. {@code NotificationChannelFactory}).</li>
 * </ol>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@RequiredArgsConstructor
public enum ChannelType {

    /**
     * Электронная почта.
     */
    EMAIL("Электронная почта"),

    /**
     * Личный кабинет (внутренняя система).
     */
    PERSONAL_WORK("Личный кабинет");

    /**
     Описание канала.
     */
    private final String description;
}
