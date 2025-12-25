package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * DTO для TrSr 5 - Отправка заявки на оформление страхования авиации
 *
 * @author Nazar Darvesh
 */
public record AviationInsuranceRequest(

    @NotNull(message = "Поле travelInsurance не может быть null")
    @Schema(description = "Заявление на страхование авиации")
    @Valid
    TravelAviationToCreateDto travelInsurance,

    @NotNull(message = "Поле aviationProgramDto не может быть null")
    @Schema(description = "Программа страхования воздушного судна")
    @Valid
    AviationProgramToCreateDto aviationProgram,

    @NotNull(message = "Поле aircraftDto не может быть null")
    @Schema(description = "Страхуемое воздушное судно")
    @Valid
    AircraftToCreateDto aircraft,

    @NotNull(message = "Поле peopleOnBoardDto не может быть null")
    @Schema(description = "Люди на борту")
    @Valid
    PeopleOnBoardToCreateDto peopleOnBoard
) {

}
