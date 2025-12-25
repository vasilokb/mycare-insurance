package ru.astondevs.mycare.dto.security.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "обновление токена для авторизованного пользователя")
public class RefreshTokenResponseDto {

    private String accessToken;
    private long expiresIn;
    private String tokenType;
    @JsonIgnore
    private String refreshToken;

    @Override
    public String toString() {
        return "RefreshTokenResponseDto(" +
               "accessToken=" + accessToken +
               ", expiresIn=" + expiresIn +
               ", tokenType=" + tokenType +
               ")";
    }
}
