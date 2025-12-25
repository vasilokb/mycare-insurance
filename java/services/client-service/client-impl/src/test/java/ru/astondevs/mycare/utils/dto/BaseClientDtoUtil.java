package ru.astondevs.mycare.utils.dto;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.client.response.BaseClientDto;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class BaseClientDtoUtil {
    public static BaseClientDto getClientDto() {
        return BaseClientDto.builder()
            .id(ConstUtil.TEST_CLIENT_ID)
            .keycloakId(ConstUtil.KEYCLOAK_ID)
            .email(ConstUtil.EMAIL)
            .phone(ConstUtil.PHONE)
            .snils(ConstUtil.SNILS)
            .firstName(ConstUtil.FIRST_NAME)
            .lastName(ConstUtil.LAST_NAME)
            .middleName(ConstUtil.MIDDLE_NAME)
            .status(ConstUtil.CLIENT_STATUS)
            .createdAt(ConstUtil.CREATION_TIME)
            .updatedAt(ConstUtil.UPDATE_TIME)
            .birthDate(ConstUtil.BIRTH_DATE)
            .clientType(ClientType.INDIVIDUAL)
            .gender(ConstUtil.GENDER)
            .firstName(ConstUtil.FIRST_NAME)
            .lastName(ConstUtil.LAST_NAME)
            .build();
    }
}
