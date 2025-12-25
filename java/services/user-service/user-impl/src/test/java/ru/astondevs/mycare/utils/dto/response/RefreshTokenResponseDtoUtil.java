package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.security.response.RefreshTokenResponseDto;

@UtilityClass
public class RefreshTokenResponseDtoUtil {
    public static RefreshTokenResponseDto getValidDto() {
        return RefreshTokenResponseDto.builder()
            .accessToken("new-access-token")
            .refreshToken("new-refresh-token")
            .expiresIn(300)
            .build();
    }

    public static RefreshTokenResponseDto getDtoWithoutRefreshToken() {
        return RefreshTokenResponseDto.builder()
            .accessToken("new-access-token")
            .refreshToken(null)
            .expiresIn(300)
            .build();
    }
}
