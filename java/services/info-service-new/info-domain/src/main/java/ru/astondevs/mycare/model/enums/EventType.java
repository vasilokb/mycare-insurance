package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EventType {
    BLOCK_CREATED_EVENT("BLOCK_CREATED_EVENT"),
    VACANCY_UPDATED_EVENT("VACANCY_UPDATED_EVENT");


    private final String value;
}
