package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.request.RegisterCompanyUserRequestDto;
import ru.astondevs.mycare.model.enums.Gender;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class RegisterCompanyUserRequestDtoUtil {
    public RegisterCompanyUserRequestDto getValidDto() {
        return RegisterCompanyUserRequestDto.builder()
            .email(ConstUtil.LOGIN)
            .phone(ConstUtil.PHONE)
            .birthDate(ConstUtil.BIRTH_DATE)
            .gender(Gender.MALE)
            .firstName(ConstUtil.FIRST_NAME)
            .lastName(ConstUtil.LAST_NAME)
            .middleName(ConstUtil.MIDDLE_NAME)
            .password(ConstUtil.PASSWORD)
            .inn(ConstUtil.INN)
            .companyName(ConstUtil.COMPANY_NAME)
            .build();
    }
}
