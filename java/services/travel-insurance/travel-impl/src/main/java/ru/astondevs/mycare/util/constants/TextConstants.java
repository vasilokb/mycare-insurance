package ru.astondevs.mycare.util.constants;

import lombok.AllArgsConstructor;

/**
 * Перечисление с текстовыми константами.
 *
 * @author Filipp Stavcev
 */
@AllArgsConstructor
public enum TextConstants {

    TRAVEL_INSURANCE_NOT_FOUND("""
        Список заявок страхования путешественников не найден
        """),
    AGREEMENT_NOT_FOUND("Полис страхования не найден");

    private final String description;

    public String get() {
        return description;
    }
}
