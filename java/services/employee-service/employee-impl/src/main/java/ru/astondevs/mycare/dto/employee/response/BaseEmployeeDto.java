package ru.astondevs.mycare.dto.employee.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.EmployeeRole;
import ru.astondevs.mycare.model.enums.Gender;
import ru.astondevs.mycare.model.enums.OperatingMode;
import ru.astondevs.mycare.model.enums.Status;

/**
 * Базовый класс для создания всех сотрудников
 *
 * @author Igor Borzenkov
 */
@Builder
@Schema(description = "Базовая информация о сотруднике")
public record BaseEmployeeDto(

    @Schema(description = "Идентификатор сотрудника",
        example = "550e8400-e29b-41d4-a716-446655440000")
    UUID id,

    @Schema(description = "Идентификатор пользователя в Keycloak",
        example = "8f14e45f-e29b-41d4-a716-446655440001")
    UUID keycloakId,

    @Schema(description = "Роль сотрудника",
        example = "DOCTOR")
    EmployeeRole employeeRole,

    @Schema(description = "Дата и время создания записи",
        example = "2025-09-17T15:20:30")
    LocalDateTime createdAt,

    @Schema(description = "Дата и время последнего обновления записи",
        example = "2025-09-17T16:45:00")
    LocalDateTime updatedAt,

    @Schema(description = "Идентификатор менеджера сотрудника",
        example = "123e4567-e89b-12d3-a456-426614174000")
    UUID managerId,

    @Schema(description = "Личный Email сотрудника",
        example = "ivan.petrov@example.com")
    String email,

    @Schema(description = " Корпоративный Email сотрудника",
        example = "ivan.petrov@aston.dev")
    String workEmail,

    @Schema(description = "Имя сотрудника",
        example = "Иван")
    String firstName,

    @Schema(description = "Фамилия сотрудника",
        example = "Петров")
    String lastName,

    @Schema(description = "Отчество сотрудника",
        example = "Иванович")
    String middleName,

    @Schema(description = "Пол сотрудника",
        example = "MALE")
    Gender gender,

    @Schema(description = "Дата рождения сотрудника",
        example = "1990-05-15")
    LocalDate birthDate,

    @Schema(description = "Компонент (BANK, INSURANCE, ADMIN)",
        example = "BANK")
    String component,

    @Schema(description = "Должность сотрудника",
        example = "Специалист по работе с физ.лицами")
    String position,

    @Schema(description = "Отдел сотрудника",
        example = "Отделение по страховым выплатам")
    String department,

    @Schema(description = "Статус сотрудника",
        example = "ACTIVE")
    Status status,

    @Schema(description = "Режим работы сотрудника",
        example = "HYBRID")
    OperatingMode operatingMode
) {

}
