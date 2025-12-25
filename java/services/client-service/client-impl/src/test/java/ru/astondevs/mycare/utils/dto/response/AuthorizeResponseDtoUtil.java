package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.dto.BaseClientDtoUtil;

@UtilityClass
public class AuthorizeResponseDtoUtil {

    public static AuthorizeResponseDto getCientAuthorizeResponseDto() {
        return AuthorizeResponseDto.builder()
            .client(BaseClientDtoUtil.getClientDto())
            .clientRole(ConstUtil.ROLE_USER)
            .jwtToken(ConstUtil.JWT_TOKEN)
            .tokenLifetime(ConstUtil.TOKEN_LIFETIME)
            .build();
    }
}
