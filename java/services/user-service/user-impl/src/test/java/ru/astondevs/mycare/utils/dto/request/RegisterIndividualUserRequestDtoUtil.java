package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.request.RegisterIndividualUserRequestDto;
import ru.astondevs.mycare.model.enums.Gender;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class RegisterIndividualUserRequestDtoUtil {
    public RegisterIndividualUserRequestDto getValidDto() {
        return RegisterIndividualUserRequestDto.builder()
            .email(ConstUtil.LOGIN)
            .phone(ConstUtil.PHONE)
            .birthDate(ConstUtil.BIRTH_DATE)
            .gender(Gender.MALE)
            .firstName(ConstUtil.FIRST_NAME)
            .lastName(ConstUtil.LAST_NAME)
            .middleName(ConstUtil.MIDDLE_NAME)
            .password(ConstUtil.PASSWORD)
            .build();
    }

    public RegisterIndividualUserRequestDto getInvalidDto() {
        return RegisterIndividualUserRequestDto.builder()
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
