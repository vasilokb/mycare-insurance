package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalTime;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.WorkDays;
import java.util.UUID;

/**
 * DTO для запроса офисов в городе
 *
 * @author Igor Borzenkov
 */
@Builder
public record OfficeDto (

        @Schema(description = "Id офиса", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
        UUID officeId,

        @Schema(description = "Название офиса", example = "Офис на Арбате")
        String officeName,

        @Schema(description = "Город, где находится офис", example = "Москва")
        UUID cityId,

        @Schema(description = "улица, где находится офис", example = "Арбат")
        String street,

        @Schema(maxLength = 10, description = "номер дома, где находится офис", example = "4A")
        String houseNumber,

        @Schema(maxLength = 10, description = "номер корпуса, где находится офис", example = "к5с3")
        String buildNumber,

        @Schema(maxLength = 10, description = "номер офиса", example = "85")
        String apartmentNumber,

        @Schema(maxLength = 10, description = "номер телефона офиса", example = "+7(952) 752-36-39")
        String phoneNumber,

        @Schema(description = "адрес электронной почты офиса", example = "mycare@mail.ru")
        String email,

        @Schema(maxLength = 10, description = "координаты офиса, ш.с.", example = "55.751244")
        Double geoLat,

        @Schema(maxLength = 10, description = "координаты офиса в.д.", example = "37.618423")
        Double geoLon,

        @Schema(description = "офис работает с", example = "09:00:00")
        LocalTime startTimeWeekday,

        @Schema(description = "офис работает до", example = "18:00:00")
        LocalTime endTimeWeekday,

        @Schema(description = "рабочие дни", example = "SIX_ONE")
        WorkDays workDays
){
}









