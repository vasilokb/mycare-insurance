package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.request.RegisterClientRequestDto;
import ru.astondevs.mycare.model.enums.Gender;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class RegisterClientRequestDtoUtil {
    public static RegisterClientRequestDto getValidDto() {
        return RegisterClientRequestDto.builder()
            .email(ConstUtil.EMAIL)
            .phone(ConstUtil.PHONE)
            .birthDate(ConstUtil.BIRTH_DATE)
            .gender(Gender.MALE)
            .firstName(ConstUtil.FIRST_NAME)
            .lastName(ConstUtil.LAST_NAME)
            .middleName(ConstUtil.MIDDLE_NAME)
            .password(ConstUtil.PASSWORD)
            .snils(ConstUtil.SNILS)
            .build();
    }

    public static RegisterClientRequestDto getInvalidDto() {
        return RegisterClientRequestDto.builder()
            .email("")
            .phone("")
            .birthDate(null)
            .gender(null)
            .firstName(null)
            .lastName(null)
            .middleName(null)
            .password(null)
            .build();
    }


}
