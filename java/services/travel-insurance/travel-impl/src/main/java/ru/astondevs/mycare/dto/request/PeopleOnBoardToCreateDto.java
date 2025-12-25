package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * DTO для TrSr 5 - Отправка заявки на оформление страхования авиации
 *
 * @author Nazar Darvesh
 */
public record PeopleOnBoardToCreateDto(

    @NotNull(message = "Поле crewCount не может быть null")
    @Schema(description = "Количество членов экипажа на борту", example = "5")
    Integer crewCount,

    @NotNull(message = "Поле amountOneCrew не может быть null")
    @Schema(description = "Страховая сумма, приходящая на 1 члена экипажа", example = "1000000")
    BigDecimal amountOneCrew,

    @NotNull(message = "Поле passengersCount не может быть null")
    @Schema(description = "Колличество пассажирских мест", example = "150")
    Integer passengersCount,

    @NotNull(message = "Поле amountOnePass не может быть null")
    @Schema(description = "Сумма страхового покрытия для членов экипажа", example = "1000000")
    BigDecimal amountOnePass,

    @Schema(description = "Страхование личных вещей", example = "false")
    Boolean personalItems,

    @Schema(description = "Страхование расходов на неотложную медицинскую помощь", example = "false")
    Boolean medicalExpenses
) {

}
