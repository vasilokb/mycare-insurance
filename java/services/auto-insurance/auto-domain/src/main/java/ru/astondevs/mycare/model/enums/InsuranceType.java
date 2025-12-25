package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Предоставляет тип страхования
 *
 * @author Victor Vityushov
 */
@Getter
@AllArgsConstructor
public enum InsuranceType {

    OSAGO("ОСАГО",1),
    CASCO("КАСКО",2),
    GREEN("Зелёная карта",3),
    BLUE("Голубая карта",3);

    private final String description;
    private final Integer agreementNumber;
}
