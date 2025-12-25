package ru.astondevs.mycare.model.enums;

import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Предоставляет короткие коды списка стран.
 *
 * @author Nazar Darvesh
 */
@AllArgsConstructor
@Getter
public enum Country {

    EUR(Set.of(
        "Азербайджан", "Албания", "Андорра", "Армения", "Беларусь", "Болгария",
        "Венгрия", "Греция", "Грузия", "Дания", "Ирландия", "Исландия", "Испания",
        "Италия", "Кипр", "Люксембург", "Македония", "Мальта", "Нидерланды",
        "Норвегия", "Португалия", "Россия", "Румыния", "Словакия", "Словения",
        "Финляндия", "Франция", "Хорватия", "Черногория", "Чехия"
    )),
    AS(Set.of(
        "Абхазия", "Бахрейн", "Вьетнам", "Израиль", "Индия", "Индонезия",
        "Иордания", "Казахстан", "Камбоджа", "Катар", "Китай", "Лаос",
        "Малайзия", "Мальдивы", "Мьянма", "Непал", "ОАЭ", "Сингапур",
        "Тайланд", "Турция", "Узбекистан", "Филиппины", "Шри-Ланка",
        "Южная Корея", "Япония"
    )),
    AFR(Set.of(
        "Египет", "Кения", "Маврикий", "Марокко", "Сейшелы", "Танзания", "Тунис"
    )),
    AM(Set.of(
        "Доминикана", "Коста-Рика", "Куба", "Мексика", "Панама", "Ямайка",
        "Венесуэла", "Чили"
    ));

    private final Set<String> countries;

    public static Country getCountryByName(String countryName) {
        return Set.of(values()).stream()
            .filter(country -> country.getCountries().stream()
                .anyMatch(c -> c.equalsIgnoreCase(countryName)))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException(
                "Страна " + countryName + " не найдена в перечислении Country."
            ));
    }
}
