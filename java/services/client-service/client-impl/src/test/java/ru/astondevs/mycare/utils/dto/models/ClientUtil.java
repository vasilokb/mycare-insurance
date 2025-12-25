package ru.astondevs.mycare.utils.dto.models;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Client;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class ClientUtil {

    public static Client getClient() {
        return Client.builder()
            .id(ConstUtil.TEST_CLIENT_ID)
            .clientType(ClientType.INDIVIDUAL)
            .email(ConstUtil.EMAIL)
            .phone(ConstUtil.PHONE)
            .birthDate(ConstUtil.BIRTH_DATE).build();
    }
}
