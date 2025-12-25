package ru.astondevs.mycare.dto.employee.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;


/**
 * Краткая информация о сотруднике.
 *
 * @param firstName Имя Сотрудника
 * @param lastName Фамилия Сотрудника
 * @param position Должность Сотрудника
 * @param status Статус аккаунта
 */
@Builder
@Schema(description = "Краткая информация о сотруднике")
public record EmployeeBriefInfoDto(
        @Schema(description = "Имя сотрудника", example = "Иван")
        String firstName,
        @Schema(description = "Фамилия сотрудника", example = "Иванов")
        String lastName,
        @Schema(description = "Должность сотрудника", example = "Сотрудник по работе с физ.лицами")
        String position,
        @Schema(description = "Статус аккаунта", example = "active", allowableValues = {"active", "inactive"})
        String status
) {
}
