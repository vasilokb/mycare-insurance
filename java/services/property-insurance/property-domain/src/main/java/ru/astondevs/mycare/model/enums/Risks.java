package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Покрываемые страховым полисом риски
 *
 * @author Pavel Zhykhar
 */
@AllArgsConstructor
@Getter
public enum Risks {

    FIRE("Пожар"),
    FLOODING("Затопление"),
    THEFT("Кража"),
    NATURAL_DISASTERS("Стихийные бедствия");

    private final String description;
}
