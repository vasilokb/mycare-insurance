package ru.astondevs.mycare.dto.auth.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QrResponseDto {
    @Schema(description = "qrCode код для генерации кода в приложении",
        example = "iVBORw0KGgoAAAANSUhEUgAA...")
    private String totpSecretQRCode;

    @Schema(description = "Закодированный секрет для генерации одноразовых паролей",
        example = "iVBORw0KGgoAAAANSUhEUgAA...")
    private String encodedTotpSecret;

    @Schema(description = "JWT-токен",
        example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
    private String accessToken;

    @Schema(description = "keycloakId",
        example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
    private String keycloakId;
}
