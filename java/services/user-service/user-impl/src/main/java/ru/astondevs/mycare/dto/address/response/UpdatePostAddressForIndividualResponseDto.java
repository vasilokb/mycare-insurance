package ru.astondevs.mycare.dto.address.response;

import java.util.UUID;
import lombok.Builder;

@Builder
public record UpdatePostAddressForIndividualResponseDto(
    UUID addressId,
    UUID userId,
    String message
) {

}
