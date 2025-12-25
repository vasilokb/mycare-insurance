package ru.astondevs.mycare.utils.dto.response;


import java.util.UUID;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.client.response.DetailedCompanyInfoEmployeesDto;
import ru.astondevs.mycare.model.enums.ClientStatus;

/**
 * @author Ivan Sakharov
 * @since 10/27/2025
 */
@UtilityClass
public class EmployeeResponceDtoUtil {

    public static DetailedCompanyInfoEmployeesDto getDetailedCompanyInfoEmployees() {
        return DetailedCompanyInfoEmployeesDto.builder()
                .employeeId(UUID.randomUUID())
                .firstName("First Name")
                .middleName("Middle Name")
                .lastName("Last Name")
                .jobTitle("Job Title")
                .email("employee@test.com")
                .phone("123654789")
                .status(ClientStatus.ACTIVE)
                .build();
    }
}
