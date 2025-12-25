package ru.astondevs.mycare.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import ru.astondevs.mycare.model.enums.EmploymentType;
import ru.astondevs.mycare.model.enums.ScheduleType;
import ru.astondevs.mycare.model.enums.VacancyStatus;

/**
 * DTO для создания вакансии
 *
 * @author AlexeyRbnk
 */
public record CreateVacancyDtoRequest(

    @NotBlank(message = "Название вакансии не должно быть пустым")
    @Schema(defaultValue = "Title of the vacancy", description = "Default Title")
    String title,

    @NotBlank(message = "Краткое описание не должно быть пустым")
    @Schema(defaultValue = "short description of vacancy", description = "Default descriptionShort")
    String descriptionShort,

    @NotBlank(message = "Образование не должно быть пустым")
    @Schema(defaultValue = "some education", description = "Default education")
    String education,

    @NotBlank(message = "Опыт работы обязателен")
    @Schema(defaultValue = "some experience", description = "Default experience")
    String experience,

    @NotBlank(message = "Задачи не должны быть пустыми")
    @Schema(defaultValue = "some tasks", description = "Default tasks")
    String tasks,

    @NotBlank(message = "Предложения не должны быть пустыми")
    @Schema(defaultValue = "some offers", description = "Default offers")
    String offers,

    @NotNull(message = "Дата публикации обязательна")
    @Schema(type = "string", example = "13-12-2025", description = "Default publicationDate")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    LocalDate publicationDate,

    @NotBlank(message = "Рекомендации не должны быть пустыми")
    @Schema(defaultValue = "some requirements", description = "Default requirements")
    String requirements,

    @Valid
    @NotNull(message = "Контакт обязателен")
    CreateContactDtoRequest contactDto,

    @NotNull(message = "Офис обязателен")
    @Schema(defaultValue = "5cf5aa06-c82a-40c8-825f-165cb2e398dc", description = "Default officeId")
    UUID officeId,

    @NotBlank(message = "Навыки не должны быть пустыми")
    @Schema(defaultValue = "some skills", description = "Default skills")
    String skills,

    @NotNull(message = "Статус не должен быть пустым")
    @Schema(defaultValue = "PUBLISHED", description = "Default status")
    VacancyStatus status,

    @NotNull(message = "Тип занятости обязателен")
    @Schema(defaultValue = "FULL_TIME", description = "Default employmentType")
    EmploymentType employmentType,

    @NotNull(message = "График работы обязателен")
    @Schema(defaultValue = "STANDARD", description = "Default scheduleType")
    ScheduleType scheduleType,

    @DecimalMin(value = "0.0", inclusive = false, message = "Зарплата должна быть положительной")
    @Schema(defaultValue = "3000", description = "Default salary")
    BigDecimal salary
) {

}