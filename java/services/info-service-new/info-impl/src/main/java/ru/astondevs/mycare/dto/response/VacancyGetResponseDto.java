package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import ru.astondevs.mycare.model.entity.Contact;
import ru.astondevs.mycare.model.entity.Vacancy;

import java.time.LocalDate;
import java.util.UUID;

/**
 * DTO для {@linkplain Vacancy InSr - 8 Просмотр вакансий пользователем на полис ДМС по id}
 *
 * @author Zolin Egor
 */
public record VacancyGetResponseDto(
    @Schema(description = "Id вакансии")
    UUID vacancyId,

    @Schema(description = "Название вакансии")
    String title,

    @Schema(description = "Описание вакансии")
    String descriptionShort,

    @Schema(description = "Зарплата")
    String salary,

    @Schema(description = "Задачи")
    String tasks,

    @Schema(description = "Условия")
    String offers,

    @Schema(description = "Требования")
    String requirements,

    @Schema(description = "Дата публикации")
    LocalDate publicationDate,

    @Schema(description = "Контакт, ответственный за вакансию")
    Contact contact
) {

}
