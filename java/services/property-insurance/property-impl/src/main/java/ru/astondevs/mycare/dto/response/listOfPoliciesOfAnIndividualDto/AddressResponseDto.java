package ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

/**
 * DTO для
 * {@linkplain PropertyAgreementResponseDto AddressResponseDto представляет иформацию об адресе}
 *
 * @author Ruslan Radevich
 */
@Builder
public record AddressResponseDto(

    @Schema(description = "Название города", example = "Екатеринбург")
    String city,

    @Schema(description = "Название улицы", example = "Блюхера")
    String street,

    @Schema(description = "Номер дома", example = "348")
    String houseNumber
) {

}
