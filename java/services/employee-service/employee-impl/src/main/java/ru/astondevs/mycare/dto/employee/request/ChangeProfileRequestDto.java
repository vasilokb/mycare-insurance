package ru.astondevs.mycare.dto.employee.request;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.Gender;

@Schema(description = "Информация для изменения профиля физ. лица")
@Builder
public record ChangeProfileRequestDto(

    @Schema(description = "Имя")
    String firstName,

    @Schema(description = "Фамилия")
    String lastName,

    @Schema(description = "Отчество")
    String middleName,

    @Schema(description = "Дата рождения")
    LocalDate birthDate,

    @Schema(description = "Пол")
    Gender gender,

    @Schema(description = "FCM токен")
    String fcmToken
) {}
