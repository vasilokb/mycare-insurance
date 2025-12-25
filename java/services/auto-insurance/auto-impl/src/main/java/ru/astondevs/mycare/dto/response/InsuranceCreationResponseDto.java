package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

/**
 * Dto для ответа на запрос создания заявления о приобретении полиса автострахования
 *
 * @author Mikhail Snikhovskii
 */
public record InsuranceCreationResponseDto(

    @Schema(description = "Идентификатор созданного заявления",
        example = "a655e41b-7195-488b-899b-9c3f443876c6")
    UUID autoInsuranceId
) {}
