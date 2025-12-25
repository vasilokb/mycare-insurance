package ru.astondevs.mycare.dto.individual;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.enums.PhoneType;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PhoneDto {
    
    @NotNull(message = "Поле PhoneType не может быть пустым")
    private PhoneType type;

    @Size(max = 15, message = "Длина номера телефона не может превышать 15 символов")
    private String phone;
}
