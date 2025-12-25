package ru.astondevs.mycare.dto.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;


/**
 * ДТО для обновления офиса по ID
 *
 * @author Ruslan Radevich
 */

@Builder
public record UpdateOfficeDto(

        @Schema(description = "Название офиса", example = "Офис на Немиге")
        @NotBlank(message = "Поле officeName не равна null, не пустая и не состоит только из пробелов")
        String officeName,

        @Schema(description = "улица, где находится офис", example = "Немига")
        @NotBlank(message = "Поле street не равна null, не пустая и не состоит только из пробелов")
        String street,

        @Schema(maxLength = 10, description = "номер дома, где находится офис", example = "10")
        @NotBlank(message = "Поле houseNumber не равна null, не пустая и не состоит только из пробелов")
        String houseNumber,

        @Schema(maxLength = 10, description = "номер корпуса, где находится офис", example = "к4")
        String buildNumber,

        @Schema(maxLength = 10, description = "этаж", example = "22")
        String floor,

        @Schema(maxLength = 10, description = "номер офиса", example = "85")
        String apartmentNumber,

        @Schema(maxLength = 10, description = "координаты офиса, ш.с.", example = "55.751244")
        @NotNull(message = "Поле geoLat не равна null, не пустая и не состоит только из пробелов")
        Double geoLat,

        @Schema(maxLength = 10, description = "координаты офиса в.д.", example = "37.618423")
        @NotNull(message = "Поле geoLon не равна null, не пустая и не состоит только из пробелов")
        Double geoLon,

        @Schema(description = "номер телефона", example = "3238966")
        @NotBlank(message = "Поле phoneNumber не равна null, не пустая и не состоит только из пробелов")
        String phoneNumber,

        @Schema(description = "адрес электронной почты офиса", example = "mycare@mail.ru")
        @NotBlank(message = "Поле email не равна null, не пустая и не состоит только из пробелов")
        @Email
        String email,

        @Schema(description = "офис работает с", example = "09:00:00")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        String startTimeWeekday,

        @Schema(description = "офис работает до", example = "18:00:00")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        String endTimeWeekday,

        @Schema(description = "обед с", example = "12:00:00")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        String lunchStartWeekday,

        @Schema(description = "обед до", example = "13:00:00")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        String lunchEndWeekday,

        @Schema(description = "офис работает в выходные с", example = "10:00:00")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        String startTimeWeekend,

        @Schema(description = "офис работает в выходные до", example = "17:00:00")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        String endTimeWeekend,

        @Schema(description = "обед в выходные с", example = "12:00:00")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        String lunchStartWeekend,

        @Schema(description = "обед в выходные до", example = "13:00:00")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        String lunchEndWeekend,

        @Schema(description = "рабочие дни", example = "SIX_ONE")
        String workDays,

        @Schema(description = "дата обновления офиса")
        LocalDateTime updatedAt,

        @Schema(description = "ссылка на фото офиса", example = "http://example.com/photo.jpg")
        String photoUrl,

        @Valid
        UpdateCityDto updateCityDto
) {
}
