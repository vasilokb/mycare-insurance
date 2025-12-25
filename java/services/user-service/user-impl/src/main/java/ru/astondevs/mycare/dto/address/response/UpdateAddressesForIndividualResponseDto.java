package ru.astondevs.mycare.dto.address.response;

import java.util.UUID;
import lombok.Builder;

/**
 * DTO для вывода информаций об успешном изменений адреса физ. лица
 *
 * @author Averin Vladislave
 */
@Builder
public record UpdateAddressesForIndividualResponseDto(
    UUID registrationAddressId,
    UUID postAddressId,
    String message
) {

}