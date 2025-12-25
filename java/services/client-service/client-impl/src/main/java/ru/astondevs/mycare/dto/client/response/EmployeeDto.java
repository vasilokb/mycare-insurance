package ru.astondevs.mycare.dto.client.response;

import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.EmployeeRole;

/**
 * DTO для пользователя типа "сотрудник"
 *
 * @author Mikhail Snikhovskii
 */
@Builder
public record EmployeeDto(
    UUID id,
    UUID keycloakId,
    EmployeeRole employeeRole
) {

}