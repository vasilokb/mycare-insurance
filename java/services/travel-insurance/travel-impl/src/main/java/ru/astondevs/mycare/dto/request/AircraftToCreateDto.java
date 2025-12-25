package ru.astondevs.mycare.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;

/**
 * DTO для TrSr 5 - Отправка заявки на оформление страхования авиации
 *
 * @author Nazar Darvesh
 */
public record AircraftToCreateDto(

    @NotBlank(message = "Поле operatorName не может быть пустым или null")
    @Schema(description = "ФИО пилота", example = "Иванов Иван Иванович")
    String operatorName,

    @NotBlank(message = "Поле registrationNumber не может быть пустым или null")
    @Schema(description = "Регистрационный номер самолета (бортовой номер)", example = "KO-1K3IF")
    @Pattern(regexp = "^[A-Z]{2}-[0-9A-Z]{5}$",
        message = "Номерной знак должен соответствовать формату XX-XXXXX, где XX — латинские буквы,"
                  + " а XXXXX — цифры или латинские буквы.")
    String registrationNumber,

    @NotBlank(message = "Поле certificateNumber не может быть пустым или null")
    @Schema(description = "Номер сертификата летной годности самолета", example = "CA900")
    @Pattern(regexp = "^[A-Z]{2}[0-9]{3,8}$",
        message =
            "Номер должен начинаться с двух латинских букв (A-Z), за которыми следуют от 3 до 8 цифр."
            + "Например CA900, BA8987, SA12345678")
    String certificateNumber,

    @NotNull(message = "Поле certificateValidity не может быть null")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @Schema(description = "Дата окончания действия сертификата летной годности",
        example = "12-11-2024", type = "string")
    LocalDate certificateValidity
) {

}
