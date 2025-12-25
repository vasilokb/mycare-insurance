package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

/**
 * DTO для вывода id созданной вакансии
 *
 * @author AlexeyRbnk
 */
public record CreateVacancyDtoResponse(
    @Schema(description = "Id вакансии")
    UUID vacancyId
) {

}
