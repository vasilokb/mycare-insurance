package ru.astondevs.mycare.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Предоставляет тип автомобиля
 *
 * @author Victor Vityushov
 */
@Getter
@AllArgsConstructor
public enum Category {

    CAR("Легковой автомобиль"),
    CARGO("Грузовой автомобиль"),
    BUS("Микроавтобус"),
    TRAILER("Прицеп"),
    MOTORBIKE("Мотоцикл");

    private final String description;
}
