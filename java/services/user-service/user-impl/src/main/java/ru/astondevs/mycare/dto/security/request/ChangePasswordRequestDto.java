package ru.astondevs.mycare.dto.security.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.util.ConstantsUtil;

@Schema(description = "Информация для смены пароля")
@Builder
public record ChangePasswordRequestDto(@Schema(description = "Идентификатор пользователя",
    example = "3857c1b5-17f8-4721-9156-3bd5f523155f") UUID userId,
                                       @Schema(description = "Старый пароль") String oldPassword,
                                       @Schema(description = "Пароль",
                                           type = "string",
                                           pattern = ConstantsUtil.PASSWORD_PATTERN,
                                           minLength = 8,
                                           maxLength = 50) @NotNull(message = "Пароль не может быть пустым") @Pattern(regexp = ConstantsUtil.PASSWORD_PATTERN,
                                           message = "Пароль должен иметь хотя бы одну букву в верхнем и нижнем регистре, цифру и символ") String newPassword) {

}
