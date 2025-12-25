package ru.astondevs.mycare.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalTime;
import lombok.Builder;
import org.hibernate.validator.constraints.URL;
import ru.astondevs.mycare.model.enums.WorkDays;
import ru.astondevs.mycare.validator.annotation.OfficeValidPhoneNumber;
import ru.astondevs.mycare.validator.annotation.OfficeValidWorkTime;

/**
 * DTO, принимающее информацию об офисе и городе, для
 * InSr - 17 Создание офиса компании
 *
 * @author Zolin Egor
 */
@OfficeValidPhoneNumber
@OfficeValidWorkTime
@Builder
public record OfficeCreationRequestDto(
    @NotBlank(message = "Наименование филиала не может быть пустым")
    @Size(max = 255, message = "Наименование филиала не может превышать 255 символов")
    @Pattern(
        regexp = "^[а-яА-Яa-zA-Z0-9\\s\\-«»\"']+$",
        message = "Для записи наименования филиала допустимы только кириллица, латиница, цифры, пробелы, тире и кавычки"
    )
    @Schema(description = "Наименование филиала", example = "Офис")
    String officeName,

    @NotBlank(message = "Название улицы не может быть пустым")
    @Size(max = 50, message = "Название улицы не может превышать 50 символов")
    @Pattern(
        regexp = "^[а-яА-ЯёЁ0-9\\\\s-]+$",
        message = "Для записи названия улицы допустимы только кириллица, цифры, пробелы и тире"
    )
    @Schema(description = "Улица, на которой расположен офис", example = "Пушкина")
    String street,

    @NotBlank(message = "Номер дома не может быть пустым")
    @Size(max = 10, message = "Номер дома не может превышать 10 символов")
    @Pattern(
        regexp = "^[а-яА-ЯёЁ0-9]+$",
        message = "Для записи номера дома допустимы только кириллица и цифры"
    )
    @Schema(description = "Номер дома", example = "123")
    String houseNumber,

    @Size(max = 10, message = "Номер корпуса не может превышать 10 символов")
    @Pattern(
        regexp = "^[а-яА-ЯёЁ0-9]+$",
        message = "Для записи номера корпуса допустимы только кириллица и цифры"
    )
    @Schema(description = "Номер корпуса и(или) строения", example = "1")
    String buildNumber,

    @Size(max = 3, message = "Номер этажа не может превышать 3 символов")
    @Pattern(
        regexp = "^[0-9\\\\s-]+$",
        message = "Для записи номера этажа допустимы только цифры, тире и пробел"
    )
    @Schema(description = "Этаж, на котором находится офис", example = "4")
    String floor,

    @Size(max = 10, message = "Номер офиса не может превышать 10 символов")
    @Pattern(
        regexp = "^[а-яА-ЯёЁ0-9-]+$",
        message = "Для записи номера дома допустимы только кириллица, цифры и тире"
    )
    @Schema(description = "Номер офиса (если применимо)", example = "3")
    String apartmentNumber,

    @DecimalMin(value = "-90.0000000", message = "Широта не может быть меньше -90")
    @DecimalMax(value = "90.0000000", message = "Широта не может быть больше 90")
    @Digits(integer = 2, fraction = 7, message = "Некорректный формат широты")
    @NotNull(message = "Географическая широта не может быть null")
    @Schema(description = "Географическая широта для геолокации офиса", example = "50.000123")
    Double geoLat,

    @DecimalMin(value = "-180.0000000", message = "Долгота не может быть меньше -180")
    @DecimalMax(value = "180.0000000", message = "Долгота не может быть больше 180")
    @Digits(integer = 3, fraction = 7, message = "Некорректный формат Долготы")
    @NotNull(message = "Географическая долгота не может быть null")
    @Schema(description = "Географическая долгота для геолокации офиса", example = "100.3214")
    Double geoLon,

    @NotNull(message = "Код страны не может быть null")
    @Schema(description = "Код страны", example = "+7")
    String countryCode,

    @Pattern(regexp = "^[0-9]+$", message = "Номер должен содержать только цифры")
    @NotNull(message = "Контактный номер не может быть null")
    @Schema(description = "Контактный номер телефона офиса", example = "1233214323")
    String phoneNumber,

    @Size(max = 50, message = "Email не может превышать 50 символов")
    @Pattern(
        regexp = "^[a-zA-Z0-9._-]{2,64}@[a-zA-Z0-9.-]{2,63}\\.[a-zA-Z]{2,}$",
        message = "Неверный формат email"
    )
    @NotNull(message = "Email не может быть null")
    @Schema(description = "Контактный email почты офиса", example = "asd@dsa.ru")
    String email,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @NotNull(message = "Время начала работы в будние дни не может быть null")
    @Schema(description = "Время начала работы в будние дни в формате UTC",
        type = "string", pattern = "HH:mm", example = "08:00")
    LocalTime startTimeWeekday,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @NotNull(message = "Время окончания работы в будние дни не может быть null")
    @Schema(description = "Время окончания работы в будние дни в формате UTC",
        type = "string", pattern = "HH:mm", example = "18:00")
    LocalTime endTimeWeekday,

    @NotNull(message = "Дни работы офиса не может быть null")
    @Schema(description = "Дни работы офиса", example = "FIVE_TWO")
    WorkDays workDays,

    @URL(message = "Ссылка на фото офиса должна быть корректным URL")
    @Schema(description = "Ссылка на фото офиса", example = "https://photo.ru/photo.jpg")
    String photoUrl,

    @NotBlank(message = "Название города не может быть пустым")
    @Size(max = 50, message = "Название города должно быть до 50 символов")
    @Pattern(
        regexp = "^[а-яА-ЯёЁ\\- ]+$",
        message = "В названии города допустимы только кириллица, тире и пробел"
    )
    @Schema(description = "Название города", example = "Самара")
    String cityName,

    @NotBlank(message = "Название страны не может быть пустым")
    @Size(max = 50, message = "Название страны должно быть до 50 символов")
    @Pattern(
        regexp = "^[а-яА-ЯёЁ\\- ]+$",
        message = "В названии страны допустимы только кириллица, тире и пробел"
    )
    @Schema(description = "Страна", example = "Россия")
    String country,

    @Size(min = 1, max = 100, message = "Название региона должно быть от 1 до 100 символов")
    @Pattern(regexp = "^[а-яА-ЯёЁ0-9\\- ]+$", message = "Допустимы только кириллица, цифры, тире и пробел")
    @Schema(description = "Регион", example = "Самарская область")
    String region,

    @Size(min = 1, max = 100, message = "Название района должно быть от 1 до 100 символов")
    @Pattern(regexp = "^[а-яА-ЯёЁ0-9\\- ]+$", message = "Допустимы только кириллица, цифры, тире и пробел")
    @Schema(description = "Район", example = "Октябрьский")
    String district,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "Время начала обеденного перерыва в будние дни в формате UTC",
        type = "string", pattern = "HH:mm", example = "12:00")
    LocalTime lunchStartWeekday,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "Время окончания обеденного перерыва в будние дни в формате UTC",
        type = "string", pattern = "HH:mm", example = "13:00")
    LocalTime lunchEndWeekday,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "Время начала работы в выходные дни в формате UTC",
        type = "string", pattern = "HH:mm", example = "09:00")
    LocalTime startTimeWeekend,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "Время окончания работы в выходные дни в формате UTC",
        type = "string", pattern = "HH:mm", example = "16:00")
    LocalTime endTimeWeekend,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "Время начала обеденного перерыва в выходные дни в формате UTC",
        type = "string", pattern = "HH:mm", example = "12:00")
    LocalTime lunchStartWeekend,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    @Schema(description = "Время начала обеденного перерыва в выходные дни в формате UTC",
        type = "string", pattern = "HH:mm", example = "13:00")
    LocalTime lunchEndWeekend
) {

}
