package ru.astondevs.mycare.dto.passport.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record PassportUpdateRequestDto(
    @Schema(description = "Идентификатор физического лица", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
    @NotNull(message = "Идентификатор физического лица не должен быть null")
    UUID individualId,
    @NotNull
    @Valid
    PassportRequestDto passports
) {

}