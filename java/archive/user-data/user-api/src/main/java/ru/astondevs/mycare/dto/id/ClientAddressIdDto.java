package ru.astondevs.mycare.dto.id;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Дто с id созданного адресса для клиента
 *
 * @author Azimov Ruslan
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "ДТО для возврата Id созданного адреса клиента")
public class ClientAddressIdDto {

    @NotNull(message = "Id не может быть пустым")
    @Schema(description = "Id созданного адреса клиента")
    private UUID clientAddressId;
}
