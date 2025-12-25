package ru.astondevs.mycare.dto.address.response;

import java.util.UUID;
import lombok.Builder;

/**
 * DTO для вывода информаций об адресе
 *
 * @author Averin Vladislave
 */
@Builder
public record AddressResponseDto(
    UUID id,
    String country,
    String district,
    String city,
    String street,
    String house,
    String porch,
    int apartment
) {

}