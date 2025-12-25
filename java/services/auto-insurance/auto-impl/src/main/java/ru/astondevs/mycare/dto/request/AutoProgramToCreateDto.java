package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

/**
 * AuSr 1 - Отправка заявки на оформление страхования авто
 * <p>
 * Этот класс представляет собой запрос, содержащий данные, необходимые для создания заявки на
 * оформление страхования авто. Он включает информацию о программе страхования
 *
 * @author Victor Vityushov
 */
@Builder
public record AutoProgramToCreateDto(

    @NotNull(message = "Поле trafficAccident не может быть null")
    @Schema(description = "ДТП")
    Boolean trafficAccident,

    @NotNull(message = "Поле autoTheft не может быть null")
    @Schema(description = "Угон")
    Boolean autoTheft,

    @NotNull(message = "Поле vandalism не может быть null")
    @Schema(description = "Вандализм")
    Boolean vandalism,

    @NotNull(message = "Поле fire не может быть null")
    @Schema(description = "Возгорание")
    Boolean fire,

    @NotNull(message = "Поле disaster не может быть null")
    @Schema(description = "Природные катаклизмы")
    Boolean disaster,

    @NotNull(message = "Поле fallingObjects не может быть null")
    @Schema(description = "Падение деревьев и пр.")
    Boolean fallingObjects,

    @NotNull(message = "Поле animalCollision не может быть null")
    @Schema(description = "Столкновение с животными")
    Boolean animalCollision,

    @NotNull(message = "Поле responsibility не может быть null")
    @Schema(description = "Ответственность")
    Boolean responsibility
) {

}
