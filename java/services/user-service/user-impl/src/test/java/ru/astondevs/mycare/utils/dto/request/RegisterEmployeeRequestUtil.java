package ru.astondevs.mycare.utils.dto.request;

import java.time.LocalDate;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.model.enums.UserType;

@UtilityClass
public class RegisterEmployeeRequestUtil {
    public RegisterEmployeeRequestDto getValidDto() {
        return RegisterEmployeeRequestDto.builder()
            .email("test@example.com")
            .phone("+79998887766")
            .userType(UserType.EMPLOYEE)
            .firstName("Иван")
            .lastName("Иванов")
            .middleName("Иванович")
            .birthDate(LocalDate.of(1990, 1, 1))
            .department("IT")
            .position("Dev")
            .password("Qwerty1!")
            .build();
    }

}
