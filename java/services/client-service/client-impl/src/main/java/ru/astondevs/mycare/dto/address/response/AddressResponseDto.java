package ru.astondevs.mycare.dto.address.response;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;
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

    String region,

    String district,

    String city,

    String street,

    String houseNumber,

    String buildingNumber,

    String porchNumber,

    String flatNumber,

    String roomNumber,

    String postalCode,

    LocalDateTime createdAt,

    LocalDateTime updatedAt
) {

}