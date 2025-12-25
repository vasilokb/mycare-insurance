package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * DTO для TrSr 5 - Отправка заявки на оформление страхования авиации
 *
 * @author Nazar Darvesh
 */
public record AviationProgramToCreateDto(

    @NotBlank(message = "Поле aircraftType не может быть пустым или null")
    @Schema(description = "Тип самолета", example = "SLA")
    String aircraftType,

    @NotBlank(message = "Поле flightPurpose не может быть пустым или null")
    @Schema(description = "Цель полета", example = "AON")
    String flightPurpose,

    @NotNull(message = "Поле amountCivilLiability не может быть null")
    @Schema(description = "Сумма гражданской ответственности", example = "1000000")
    BigDecimal amountCivilLiability,

    @NotNull(message = "Поле pilotQualification не может быть null")
    @Schema(description = "Соответствие квалификации пилота требованиям", example = "true")
    Boolean pilotQualification
) {

}
