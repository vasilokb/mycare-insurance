package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.request.AuthorizePhoneRequestDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class AuthorizePhoneRequestDtoUtil {
    public static AuthorizePhoneRequestDto getValidDto() {
        return AuthorizePhoneRequestDto.builder()
            .phone(ConstUtil.PHONE)
            .password(ConstUtil.PASSWORD)
            .build();
    }
}
