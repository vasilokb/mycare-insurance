package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OutboxStatus {
    PENDING("в ожидании"),
    SENT("отправлено"),
    FAILED("отклонено");

    private final String description;
}
