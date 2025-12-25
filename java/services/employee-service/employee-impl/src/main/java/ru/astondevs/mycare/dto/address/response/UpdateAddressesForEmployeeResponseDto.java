package ru.astondevs.mycare.dto.address.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;
import lombok.Builder;

/**
 * DTO для вывода информации об успешном изменении адреса физ. лица
 *
 * @author Averin Vladislave
 */
@Builder
@Schema(description = "Ответ при обновлении адресов сотрудника")
public record UpdateAddressesForEmployeeResponseDto(

    @Schema(description = "Идентификатор адреса регистрации",
        example = "550e8400-e29b-41d4-a716-446655440000")
    UUID registrationAddressId,

    @Schema(description = "Идентификатор почтового адреса",
        example = "8f14e45f-e29b-41d4-a716-446655440001")
    UUID postAddressId,

    @Schema(description = "Сообщение о результате операции",
        example = "Адреса успешно обновлены")
    String message
) {
}
