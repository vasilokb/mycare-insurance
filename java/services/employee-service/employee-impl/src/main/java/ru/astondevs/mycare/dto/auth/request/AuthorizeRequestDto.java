package ru.astondevs.mycare.dto.auth.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import ru.astondevs.mycare.util.ConstantsUtil;

@Schema(description = "Информация для входа")
@Builder
public record AuthorizeRequestDto(
    @Schema(description = "Почта", type = "string", format = "email", maxLength = 128, minLength = 5)
    @NotBlank(message = ConstantsUtil.NOT_BLANK_EXCEPTION_MESSAGE)
    @Email(regexp = ConstantsUtil.EMAIL_PATTERN, message = "Неверный формат email")
    String email,

    @Schema(description = "Пароль", type = "string",
        pattern = ConstantsUtil.PASSWORD_PATTERN,
        minLength = 8,
        maxLength = 50
    )
    @NotBlank(message = ConstantsUtil.NOT_BLANK_EXCEPTION_MESSAGE)
    @Pattern(regexp = ConstantsUtil.PASSWORD_PATTERN, message =
        "Пароль должен иметь хотя бы одну букву в верхнем и нижнем регистре, цифру и символ")
    String password
) {

}
