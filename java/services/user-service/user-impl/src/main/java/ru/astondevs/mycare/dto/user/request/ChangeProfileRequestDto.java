package ru.astondevs.mycare.dto.user.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.Gender;

@Schema(description = "Информация для изменения профиля Физ. лица")
public record ChangeProfileRequestDto(
    @Schema(description = "Имя")
    @NotBlank(message = "Имя обязательно для заполнения")
    @Size(max = 40, message = "Имя должно быть не длиннее 40 символов")
    String firstName,

    @Schema(description = "Фамилия")
    @NotBlank(message = "Фамилия обязательна для заполнения")
    @Size(max = 40, message = "Фамилия должна быть не длиннее 40 символов")
    String lastName,

    @Schema(description = "Отчество")
    @Size(max = 40, message = "Отчество должно быть не длиннее 40 символов")
    String middleName,

    @Schema(description = "Дата рождения")
    @Past(message = "Дата рождения должна быть в прошлом")
    LocalDate birthDate,

    @Schema(description = "Пол")
    @NotNull(message = "Пол должен быть указан")
    Gender gender,

    @Schema(description = "FCM токен")
    @Size(max = 255, message = "FCM токен должен быть не длиннее 255 символов")
    String fcmToken
) {
    @Builder
    public ChangeProfileRequestDto {}
}
