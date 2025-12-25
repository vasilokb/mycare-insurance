package ru.astondevs.mycare.dto.employee.response;

import java.time.LocalDate;
import ru.astondevs.mycare.model.enums.Gender;
import ru.astondevs.mycare.model.enums.OperatingMode;

public record PersonalDataDto(
    String firstName,
    String lastName,
    String middleName,
    LocalDate birthDate,
    Gender gender,
    String position,
    OperatingMode operatingMode,
    String managerName,
    String departmentName
) {

}
