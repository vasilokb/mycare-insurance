package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

/**
 * Класс DTO для представления ответа информации о городах.
 *
 * @author Evgeniy Rusakov
 */
@Builder
public record CityResponseDto(

    @Schema(description = "Название города", example = "Москва")
    String name) {

}
