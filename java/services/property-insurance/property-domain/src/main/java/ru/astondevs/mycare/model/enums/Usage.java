package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Использование объекта
 *
 * @author Alexandr Vasilev
 */
@AllArgsConstructor
@Getter
public enum Usage {
    SELF("СОБСТВЕННОЕ ПРОЖИВАНИЕ"),
    FOR_RENT("СДАЧА В АРЕНДУ"),
    PERSONAL_NON_RESIDENTIAL("ЛИЧНОЕ НЕЖИЛОЕ СТРОЕНИЕ"),
    OFFICE("ОФИС"),
    RETAIL("ТОРГОВЫЕ ПОМЕЩЕНИЯ  (МАГАЗИНЫ)"),
    PRODUCTION("ПРОИЗВОДСТВЕННЫЕ ПОМЕЩЕНИЯ"),
    STOCK("СКЛАД"),
    ENTERTAINMENT("ПОМЕЩЕНИЯ ДЛЯ ДОСУГА (БАРЫ, РЕСТОРАНЫ, КАФЕ, КАРАОКЕ И ТД)");
    private final String description;
}