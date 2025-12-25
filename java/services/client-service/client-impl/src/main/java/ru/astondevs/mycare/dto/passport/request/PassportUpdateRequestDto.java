package ru.astondevs.mycare.dto.passport.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.Builder;

@Schema(description = "Информация для пасспорта")
@Builder
public record PassportUpdateRequestDto(
    @Schema(description = "Идентификатор клиента лица", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
    @NotNull(message = "Идентификатор клиента лица не должен быть null")
    UUID clientId,
    @NotNull
    @Valid
    PassportRequestDto passport
) {

}