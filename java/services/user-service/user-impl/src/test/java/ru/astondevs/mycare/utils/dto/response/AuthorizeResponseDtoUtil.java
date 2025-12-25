package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.auth.response.AuthorizeResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;
import ru.astondevs.mycare.utils.dto.BaseUserDtoUtil;

@UtilityClass
public class AuthorizeResponseDtoUtil {

    public static AuthorizeResponseDto getIndividualAuthorizeResponseDto() {
        return AuthorizeResponseDto.builder()
            .user(BaseUserDtoUtil.getValidIndividualDto())
            .userRole(ConstUtil.ROLE_USER)
            .jwtToken(ConstUtil.JWT_TOKEN)
            .tokenLifetime(ConstUtil.TOKEN_LIFETIME)
            .build();
    }
}
