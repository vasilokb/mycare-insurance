package ru.astondevs.mycare.util.constants;

import lombok.AllArgsConstructor;

/**
 * Перечисление с текстовыми константами
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
@AllArgsConstructor
public enum TextConstants {

    CLIENT_CREATING_OPERATION_NAME("The client is being created");

    private final String description;

    public String get() {
        return description;
    }
}

