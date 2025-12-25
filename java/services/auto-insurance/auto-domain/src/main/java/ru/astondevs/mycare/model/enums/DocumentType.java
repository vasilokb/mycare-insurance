package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Предоставляет тип документа
 *
 * @author Victor Vityushov
 */
@Getter
@AllArgsConstructor
public enum DocumentType {

    PHOTOGRAPH("Фотография"),
    INSPECTION_REPORT("Акт осмотра"),
    OTHER("Другое");

    private final String description;
}
