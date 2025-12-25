package ru.astondevs.mycare.utils.dto.request;

import java.time.LocalDate;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.request.RegisterEmployeeRequestDto;
import ru.astondevs.mycare.model.enums.UserType;

@UtilityClass
public class RegisterEmployeeRequestDtoUtil {
  public static RegisterEmployeeRequestDto getValidEmployeeRequest() {
    return getEmployeeBuilder()
        .userType(UserType.EMPLOYEE)
        .build();
  }

  public static RegisterEmployeeRequestDto getNotValidEmployeeRequest() {
    return getEmployeeBuilder()
        .userType(UserType.INDIVIDUAL)
        .build();
  }

  private static RegisterEmployeeRequestDto.RegisterEmployeeRequestDtoBuilder getEmployeeBuilder() {
    return RegisterEmployeeRequestDto.builder()
        .email("test@mail.com")
        .password("Pass123@")
        .phone("+71234567890")
        .firstName("Иван")
        .lastName("Иванов")
        .middleName("Иванович")
        .birthDate(LocalDate.of(1990, 1, 1))
        .department("Отдел продаж")
        .position("Менеджер");
  }
}
