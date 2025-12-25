package ru.astondevs.mycare.dto.employee.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.EmployeeRole;

/**
 * DTO для передачи данных сотрудника в другие сервисы
 *
 * @author Pavel Bakanov
 */
@Builder
@Schema(description = "Информация о сотруднике")
public record EmployeeDto(

    @Schema(description = "Идентификатор сотрудника",
        example = "550e8400-e29b-41d4-a716-446655440000")
    UUID id,

    @Schema(description = "Идентификатор пользователя в Keycloak",
        example = "8f14e45f-e29b-41d4-a716-446655440001")
    UUID keycloakId,

    @Schema(description = "Роль сотрудника",
        example = "DOCTOR")
    EmployeeRole employeeRole
) {

}
