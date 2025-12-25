package ru.astondevs.mycare.dto.auth.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import ru.astondevs.mycare.util.ConstantsUtil;


@Schema(description = "Информация для входа")
@Builder
public record AuthorizeRequestDto(
    @Schema(description = "Почта", type = "string", format = "email", maxLength = 128, minLength = 5)
    @NotNull(message = "Почта не может быть пустой") @Email(message = "Почта должна иметь правильный формат")
    String email,
    @Schema(
        description = "Пароль",
        type = "string",
        pattern = ConstantsUtil.PASSWORD_PATTERN,
        minLength = 8,
        maxLength = 50
    )
    @NotNull(message = "Пароль не может быть пустым")
    String password
) {

}
