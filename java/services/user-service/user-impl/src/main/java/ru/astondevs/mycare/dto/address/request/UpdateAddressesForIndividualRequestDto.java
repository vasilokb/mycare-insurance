package ru.astondevs.mycare.dto.address.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Schema(description = "Информация для адресов физ. лица")
@Builder
public record UpdateAddressesForIndividualRequestDto(
    @Schema(maxLength = 50, description = "Адресс регистрации")
    @NotNull(message = "Адрес регистрации не должен быть пустым")
    AddressRequestDto addressRegistration,
    @Schema(maxLength = 50, description = "Адресс проживания")
    @NotNull(message = "Адрес проживания не должен быть пустым")
    AddressRequestDto addressPost
) {

}
