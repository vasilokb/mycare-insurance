package ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.PropertyType;

/**
 * DTO для
 * {@linkplain PropertyAgreementResponseDto PropertyResponseDto представляет иформацию
 * об типе помещения}
 *
 * @author Ruslan Radevich
 */
@Builder
public record PropertyResponseDto(

    @Schema(description = "Тип помещения", example = "APARTMENT_PROPERTY")
    PropertyType propertyType

) {

}
