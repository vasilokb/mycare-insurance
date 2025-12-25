package ru.astondevs.mycare.utils.dto;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.user.response.CompanyDto;
import ru.astondevs.mycare.dto.user.response.IndividualDto;
import ru.astondevs.mycare.model.enums.UserType;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class BaseUserDtoUtil {
    public static IndividualDto getValidIndividualDto() {
        return IndividualDto.builder()
            .id(ConstUtil.USER_ID)
            .email(ConstUtil.LOGIN)
            .phone(ConstUtil.PHONE)
            .keycloakId(ConstUtil.KEYCLOAK_ID)
            .birthDate(ConstUtil.BIRTH_DATE)
            .userType(UserType.INDIVIDUAL)
            .gender(ConstUtil.GENDER)
            .firstName(ConstUtil.FIRST_NAME)
            .lastName(ConstUtil.LAST_NAME)
            .build();
    }

    public CompanyDto getValidCompanyDto() {
        return CompanyDto.builder()
            .id(ConstUtil.USER_ID)
            .email(ConstUtil.LOGIN)
            .phone(ConstUtil.PHONE)
            .name(ConstUtil.COMPANY_NAME)
            .birthDate(ConstUtil.BIRTH_DATE)
            .userType(UserType.COMPANY)
            .gender(ConstUtil.GENDER)
            .firstName(ConstUtil.FIRST_NAME)
            .lastName(ConstUtil.LAST_NAME)
            .build();
    }
}
