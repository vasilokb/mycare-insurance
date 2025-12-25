package ru.astondevs.mycare.dto.phone;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.enums.PhoneType;

/**
 * DTO для Phone
 *
 * @author Egor Chagorov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность телефона")
public class PhoneCreateDto implements Serializable {

    @NotNull(message = "Поле PhoneType не может быть пустым")
    @Schema(description = "Тип телефона")
    private PhoneType type;

    @NotBlank(message = "Номер телефона не может быть пустым")
    @Size(max = 15, message = "Длина номера телефона не может превышать 15 символов")
    @Schema(description = "Номер телефона")
    private String phone;
}
