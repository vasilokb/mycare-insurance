package ru.astondevs.mycare.dto.auth.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import ru.astondevs.mycare.util.ConstantsUtil;

@Getter
@Setter
@Schema(description = "Информация для подтверждения 2FA")
public class Verify2faRequestDto {

    @Schema(description = "Одноразовый код из Google Authenticator", type = "string",
        maxLength = 6, minLength = 6)
    @Size(min = 6, max = 6, message = "Длина должна быть 6 цифр")
    @Pattern(regexp = "\\d+", message = "Должны быть только цифры")
    @NotBlank(message = ConstantsUtil.NOT_BLANK_EXCEPTION_MESSAGE)
    private String totp;
}
