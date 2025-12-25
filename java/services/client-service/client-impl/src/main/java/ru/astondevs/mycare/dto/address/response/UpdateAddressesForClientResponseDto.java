package ru.astondevs.mycare.dto.address.response;

import java.util.UUID;
import lombok.Builder;

/**
 * DTO для вывода информаций об успешном изменений адреса физ. лица
 *
 * @author Averin Vladislave
 */
@Builder
public record UpdateAddressesForClientResponseDto(
    UUID registrationAddressId,
    UUID postAddressId,
    String message
) {

}