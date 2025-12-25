package ru.astondevs.mycare.model.enums;

import java.util.Arrays;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Предоставляет виды спорта в путешествии
 *
 * @author Dmitrii Baltashov
 */
@AllArgsConstructor
@Getter
public enum Sport {

    NONE("Нет"),
    CLIMBING("Альпинизм"),
    BASKETBALL("Баскетбол"),
    WAKEBOARDING("Вейкборд"),
    WATER_POLO("Водное поло"),
    VOLLEYBALL("Волейбол"),
    CYCLING("Езда на велосипеде"),
    SKIING("Катание на лыжах"),
    KITING("Кайтинг"),
    SURFING("Серфинг"),
    SNOWBOARDING("Сноубординг"),
    TREKKING("Трекинг"),
    OTHER("Другой вид спорта");

    private final String description;

    public static Sport getSportByDescription(String description) {
        if (description == null) {
            return null;
        }
        return Arrays.stream(Sport.values())
            .filter(sport -> sport.getDescription().equalsIgnoreCase(description))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException(
                "Вид спорта " + description + " не найден в перечислении Sport."));
    }
}
