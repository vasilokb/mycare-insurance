package ru.astondevs.mycare.dto.employee.request.update;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Адрес сотрудника.
 *
 * @param country        Страна (обязательное поле, например "Россия")
 * @param region         Регион (необязательное поле, например "Московская область")
 * @param district       Район (необязательное поле, например "Центральный район")
 * @param city           Город (обязательное поле, например "Москва")
 * @param street         Улица (обязательное поле, например "Тверская")
 * @param houseNumber    Номер дома (обязательное поле, например "15")
 * @param buildingNumber Номер корпуса (необязательное поле, например "2")
 * @param porchNumber    Номер подъезда (необязательное поле, например "1")
 * @param flatNumber     Номер квартиры (необязательное поле, например "45")
 * @param roomNumber     Номер комнаты (необязательное поле, например "101")
 * @param postalCode     Почтовый индекс (необязательное поле, например "125009")
 */
public record AddressUpdateRequestDto(

    @NotBlank
    @Size(max = 100)
    @Pattern(regexp = "^[A-Za-zА-Яа-яЁё0-9\\s]+$", message = "Допустимы буквы, цифры и пробелы")
    String country,

    @Size(max = 100)
    @Pattern(regexp = "^[A-Za-zА-Яа-яЁё0-9\\s]+$", message = "Допустимы буквы, цифры и пробелы")
    String region,

    @Size(max = 100)
    @Pattern(regexp = "^[A-Za-zА-Яа-яЁё0-9\\s]+$", message = "Допустимы буквы, цифры и пробелы")
    String district,

    @NotBlank
    @Size(max = 100)
    @Pattern(regexp = "^[A-Za-zА-Яа-яЁё0-9\\s]+$", message = "Допустимы буквы, цифры и пробелы")
    String city,

    @NotBlank
    @Size(max = 100)
    @Pattern(regexp = "^[A-Za-zА-Яа-яЁё0-9\\s]+$", message = "Допустимы буквы, цифры и пробелы")
    String street,

    @NotBlank
    @Size(max = 20)
    @Pattern(regexp = "^[0-9]+$", message = "Допустимы только цифры")
    String houseNumber,

    @Size(max = 20)
    @Pattern(regexp = "^[A-Za-zА-Яа-яЁё0-9]+$", message = "Допустимы только буквы и цифры")
    String buildingNumber,

    @Size(max = 20)
    @Pattern(regexp = "^[0-9]+$", message = "Допустимы только цифры")
    String porchNumber,

    @Size(max = 20)
    @Pattern(regexp = "^[0-9]+$", message = "Допустимы только цифры")
    String flatNumber,

    @Size(max = 20)
    @Pattern(regexp = "^[0-9]+$", message = "Допустимы только цифры")
    String roomNumber,

    @Size(max = 20)
    @Pattern(regexp = "^[0-9]+$", message = "Допустимы только цифры")
    String postalCode
) {

}
