package ru.astondevs.mycare.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Статус заявления на страховой полис.
 * <p>
 * Используется для десериализации событий и в правилах выбора шаблона.
 * </p>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@RequiredArgsConstructor
public enum InsuranceApplicationStatus {

    /**
     * Заявление ожидает рассмотрения.
     */
    PENDING("в ожидании"),

    /**
     * Заявление одобрено.
     */
    APPROVED("одобрено"),

    /**
     * Заявление отменено (вероятно, клиентом).
     */
    CANCELLED("отменено"),

    /**
     * Заявление отклонено (вероятно, страховой компанией).
     */
    REJECTED("отклонено");

    /**
     * Описание статуса.
     */

    private final String description;
}
