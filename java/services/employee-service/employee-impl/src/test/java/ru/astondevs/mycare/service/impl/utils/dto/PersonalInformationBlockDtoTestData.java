package ru.astondevs.mycare.service.impl.utils.dto;

import java.util.List;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.employee.response.PersonalInformationBlockDto;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.model.enums.Status;
import ru.astondevs.mycare.security.model.CurrentUser;
import util.UuidCreator;

@UtilityClass
public final class PersonalInformationBlockDtoTestData {

    public PersonalInformationBlockDto validDto() {
        return new PersonalInformationBlockDto(
            "Тестер", "Тестеров", "Начальник отдела по работе с физ.лицами",
            Status.ACTIVE);
    }

    public static CurrentUser buildMockCurrentUser(UUID userId) {
        return new CurrentUser(
            userId,
            UuidCreator.timeBasedRandomUUID(),
            List.of("ROLE_USER")
        );
    }

    public static Employee buildValidEmployee(UUID userId) {
        return Employee.builder()
            .id(userId)
            .firstName("Тестер")
            .lastName("Тестеров")
            .position("Начальник отдела по работе с физ.лицами")
            .status(Status.ACTIVE)
            .build();
    }
}
