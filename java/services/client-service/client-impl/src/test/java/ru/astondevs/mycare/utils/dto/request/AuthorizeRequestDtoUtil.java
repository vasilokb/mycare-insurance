package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.request.AuthorizeRequestDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class AuthorizeRequestDtoUtil {
    public static AuthorizeRequestDto getValidDto() {
        return AuthorizeRequestDto.builder()
            .email(ConstUtil.EMAIL)
            .password(ConstUtil.PASSWORD)
            .build();
    }

}
