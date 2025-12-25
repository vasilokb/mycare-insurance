package ru.astondevs.mycare.dto.company;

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
 * DTO для {@linkplain Phone}
 *
 * @author Egor Chagorov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PhoneCreateDto implements Serializable {

    @NotNull(message = "Поле PhoneType не может быть пустым")
    private PhoneType type;

    @NotBlank(message = "Номер телефона не может быть пустым")
    @Size(max = 15, message = "Длина номера телефона не может превышать 15 символов")
    private String phone;
}
