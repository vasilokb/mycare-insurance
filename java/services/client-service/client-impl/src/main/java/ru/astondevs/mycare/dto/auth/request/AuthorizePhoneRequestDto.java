package ru.astondevs.mycare.dto.auth.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import ru.astondevs.mycare.util.ConstantsUtil;

@Schema(description = "Информация для входа")
@Builder
public record AuthorizePhoneRequestDto(
    @Schema(description = "Телефон", type = "string", format = "phone",
        maxLength = 128, minLength = 5)
    @NotNull(message = "Телефон не может быть пустой")
    @Pattern(regexp = ConstantsUtil.PHONE_PATTERN, message = "Формат телефона не верен")
    String phone,
    @Schema(
        description = "Пароль",
        type = "string",
        pattern = ConstantsUtil.PASSWORD_PATTERN,
        minLength = 8,
        maxLength = 50
    )
    @NotNull(
        message = "Пароль не может быть пустым") @Pattern(regexp = ConstantsUtil.PASSWORD_PATTERN,
        message = "Пароль должен иметь хотя бы одну букву в верхнем и нижнем регистре, цифру и символ"
    )
    String password
) {

}
