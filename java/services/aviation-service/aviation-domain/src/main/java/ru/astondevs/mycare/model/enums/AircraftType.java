package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Представляет тип самолета.
 *
 * @author Ruslan Radevich
 */
@Getter
@AllArgsConstructor
public enum AircraftType {

    SLA("сверхлёгкое ВС", 4),
    LA("лёгкое ВС", 5),
    OTHER("другое ВС", 6);

    private final String description;
    private final Integer agreementNumber;
}
