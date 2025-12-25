package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Представляет типы документов, подтверждающие повреждения или потери
 *
 * @author Ruslan Radevich
 */
@Getter
@AllArgsConstructor
public enum DocumentType {

    PHOTOGRAPH("Фотография"),
    INSPECTION_REPORT("Акт осмотра"),
    OTHER("Другое");

    private final String description;
}
