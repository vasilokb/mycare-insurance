package ru.astondevs.mycare.dto.address.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Schema(description = "Информация для адреса")
@Builder
public record UpdateRegistrationAddressForIndividualRequestDto(
    @Schema(maxLength = 50, description = "Адресс")
    @NotNull(message = "Адрес не должен быть пустым")
    @Valid
    PostAddressRequestDto addressPost,

    @Schema(description = "Флаг, указывающий, следует ли обновить адрес проживания")
    Boolean updateLivingAddress
) {

}
