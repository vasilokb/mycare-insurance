package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import java.util.UUID;

/**
 * DTO для вывода списка id удаленных вакансий
 *
 * @author AlexeyRbnk
 */
public record DeleteVacanciesDtoResponse(
    @Schema(description = "Id вакансий")
    List<UUID> uuids
) {

}
