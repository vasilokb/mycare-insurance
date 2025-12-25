package ru.astondevs.mycare.dto.response;



import java.util.UUID;

/**
 * ДТО для вывода обновленной вакансий
 *
 * @author Ruslan Radevich
 */

public record UpdateVacancyResponseDto(
        UUID vacancyId
) {
}
