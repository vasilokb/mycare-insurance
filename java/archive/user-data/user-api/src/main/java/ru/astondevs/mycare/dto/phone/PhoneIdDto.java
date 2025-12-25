package ru.astondevs.mycare.dto.phone;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.Phone;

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
@Schema(description = "DTO для возврата Id телефона")
public class PhoneIdDto {

    @NotNull(message = "Id телефона не может быть пустым")
    @Schema(description = "Id телефона")
    private UUID phoneId;
}
