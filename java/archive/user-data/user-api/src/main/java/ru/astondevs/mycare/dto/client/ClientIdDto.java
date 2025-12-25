package ru.astondevs.mycare.dto.client;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author Azimov Ruslan
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "ДТО для возврата Id созданного клиента")
public class ClientIdDto {

    @NotNull(message = "Id не может быть пустым")
    @Schema(description = "Id созданного клиента")
    private UUID clientId;
}
