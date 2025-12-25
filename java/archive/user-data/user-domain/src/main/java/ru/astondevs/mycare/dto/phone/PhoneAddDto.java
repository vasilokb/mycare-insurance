package ru.astondevs.mycare.dto.phone;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;
import ru.astondevs.mycare.enums.PhoneType;

/**
 * DTO для создания Phone
 */
public record PhoneAddDto(

    UUID clientId,

    @NotNull(message = "Поле PhoneType не может быть пустым")
    PhoneType type,

    @NotBlank(message = "Номер телефона не может быть пустым")
    @Size(max = 15, message = "Длина номера телефона не может превышать 15 символов")
    String phone
) {

}
