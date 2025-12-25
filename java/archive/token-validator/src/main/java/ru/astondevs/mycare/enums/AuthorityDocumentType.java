package ru.astondevs.mycare.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Тип документа
 *
 * @author Filipp Stavcev
 */
@Getter
@AllArgsConstructor
public enum AuthorityDocumentType {

    PROXY("Доверенность."),
    CHARTER("Устав.");

    private final String description;
}
