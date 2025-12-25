package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import ru.astondevs.mycare.model.entity.Vacancy;
import ru.astondevs.mycare.model.enums.EmploymentType;
import ru.astondevs.mycare.model.enums.ScheduleType;
import ru.astondevs.mycare.model.enums.VacancyStatus;

/**
 * DTO для {@linkplain Vacancy InSr - 27 Управление списком вакансий компании}
 *
 * @author Zolin Egor
 */
public record VacancyListGetResponseDto(
    @Schema(description = "Список вакансий")
    List<VacancyListElementDto> vacancyList,

    @Schema(description = "Общее количество элементов")
    Integer totalElementNumber
) {

    public record VacancyListElementDto(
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

        @Schema(description = "Активна ли заявка")
        Boolean isActive,

        @Schema(description = "Образование")
        String education,

        @Schema(description = "Опыт работы")
        String experience,

        @Schema(description = "Навыки")
        String skills,

        @Schema(description = "Тип занятости")
        EmploymentType employmentType,

        @Schema(description = "Тип графика")
        ScheduleType scheduleType,

        @Schema(description = "Имя контакта, ответственного за вакансию")
        String contactName,

        @Schema(description = "Контакт, ответственный за вакансию")
        UUID contactId,

        @Schema(description = "Название места работы (офиса)")
        String officeName,

        @Schema(description = "Название места работы (офиса)")
        UUID officeId,

        @Schema(description = "Статус вакансии")
        VacancyStatus status,

        @Schema(description = "Дата публикации")
        LocalDateTime createdAt,

        @Schema(description = "Дата последнего обновления")
        LocalDateTime updatedAt
    ) {

    }
}
