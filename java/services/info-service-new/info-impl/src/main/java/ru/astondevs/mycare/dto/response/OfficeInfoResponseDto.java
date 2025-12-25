package ru.astondevs.mycare.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalTime;
import lombok.Builder;


import java.time.LocalDateTime;
import java.util.UUID;
import ru.astondevs.mycare.model.entity.City;
import ru.astondevs.mycare.model.enums.WorkDays;

/**
 * ДТО для вывода всех офисов
 *
 * @author Ruslan Radevich
 */

@Builder
public record OfficeInfoResponseDto(

    @Schema(description = "Id офиса", example = "10111681-d18f-4830-ac25-c1f3460d6311")
    UUID officeId,

    @Schema(description = "Наименование филиала", example = "Офис")
    String officeName,

    @Schema(description = "Контактный email почты офиса", example = "asd@dsa.ru")
    String email,

    @Schema(description = "Код страны", example = "+7")
    String countryCode,

    @Schema(description = "Контактный номер телефона офиса", example = "1233214323")
    String phoneNumber,

    @Schema(description = "Улица, на которой расположен офис", example = "Пушкина")
    String street,

    @Schema(description = "Номер дома", example = "123")
    String houseNumber,

    @Schema(description = "Номер корпуса и(или) строения", example = "1")
    String buildNumber,

    @Schema(description = "Этаж, на котором находится офис", example = "4")
    String floor,

    @Schema(description = "Номер офиса (если применимо)", example = "3")
    String apartmentNumber,

    @Schema(description = "Географическая широта для геолокации офиса", example = "50.000123")
    double geoLat,

    @Schema(description = "Географическая долгота для геолокации офиса", example = "100.3214")
    double geoLon,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    @Schema(description = "Время начала работы в будние дни в формате UTC",
        type = "string", pattern = "HH:mm:ss", example = "08:00:00")
    LocalTime startTimeWeekday,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    @Schema(description = "Время окончания работы в будние дни в формате UTC",
        type = "string", pattern = "HH:mm:ss", example = "18:00:00")
    LocalTime endTimeWeekday,

    @Schema(description = "Дни работы офиса", example = "FIVE_TWO")
    WorkDays workDays,

    @Schema(description = "Ссылка на фото офиса", example = "https://photo.ru/photo.jpg")
    String photoUrl,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    @Schema(description = "Время начала обеденного перерыва в будние дни в формате UTC",
        type = "string", pattern = "HH:mm:ss", example = "12:00:00")
    LocalTime lunchStartWeekday,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    @Schema(description = "Время окончания обеденного перерыва в будние дни в формате UTC",
        type = "string", pattern = "HH:mm:ss", example = "13:00:00")
    LocalTime lunchEndWeekday,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    @Schema(description = "Время начала работы в выходные дни в формате UTC",
        type = "string", pattern = "HH:mm:ss", example = "09:00:00")
    LocalTime startTimeWeekend,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    @Schema(description = "Время окончания работы в выходные дни в формате UTC",
        type = "string", pattern = "HH:mm:ss", example = "16:00:00")
    LocalTime endTimeWeekend,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    @Schema(description = "Время начала обеденного перерыва в выходные дни в формате UTC",
        type = "string", pattern = "HH:mm:ss", example = "12:00:00")
    LocalTime lunchStartWeekend,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    @Schema(description = "Время начала обеденного перерыва в выходные дни в формате UTC",
        type = "string", pattern = "HH:mm:ss", example = "13:00:00")
    LocalTime lunchEndWeekend,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "дата и время создания офиса", type = "string",
        example = "2025-03-14 15:25:33")
    LocalDateTime createdAt,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "дата и время последнего обновления офиса", type = "string",
        example = "2025-03-14 15:25:33")
    LocalDateTime updatedAt,

    @Schema(description = "Город офисов")
    City city
) { }