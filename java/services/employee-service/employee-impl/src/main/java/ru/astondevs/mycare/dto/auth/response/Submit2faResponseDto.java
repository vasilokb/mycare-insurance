package ru.astondevs.mycare.dto.auth.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Submit2faResponseDto {
    @Schema(description = "Флаг, указывающий на необходимость ввода одноразового пароля")
    private final String requires2FA = "true";
}
