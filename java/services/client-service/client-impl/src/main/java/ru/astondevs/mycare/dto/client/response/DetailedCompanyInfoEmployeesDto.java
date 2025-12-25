package ru.astondevs.mycare.dto.client.response;


import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.ClientStatus;

/**
 * DTO для информации о компании, для детальной информации по ЮЛ
 *
 * @author Ivan Sakharov
 * @since 10/22/2025
 */
@Builder
public record DetailedCompanyInfoEmployeesDto(
    UUID employeeId,
    String firstName,
    String middleName,
    String lastName,
    String jobTitle,
    String email,
    String phone,
    ClientStatus status
) {

}
