package ru.astondevs.mycare.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import ru.astondevs.mycare.model.entity.Address
import java.util.UUID

/**
 * DTO для [Address]
 *
 * @author Vladislav Averin
 */

@Schema(description = "Сущность адреса объекта страхования")
data class AddressDto(
    @Schema(description = "Уникальный id адреса")
    @field:NotNull(message = "UUID addressId не может быть пустым")
    var addressId: UUID? = null,

    @Schema(description = "Название страны", example = "Москва")
    @field:Size(
        max = 50,
        message = "Название страны не может превышать 50 символов"
    )
    @field:NotBlank(message = "Поле country не может быть пустым")
    var country: String? = null,

    @Schema(description = "Название региона", example = "Ленинградская область")
    @field:Size(
        max = 50,
        message = "Название региона не может превышать 50 символов"
    )
    var region: String? = null,

    @Schema(description = "Название района", example = "Всеволожский район")
    @field:Size(
        max = 50,
        message = "Название района не может превышать 50 символов"
    )
    var district: String? = null,

    @Schema(description = "Название города", example = "Всеволожск")
    @field:NotBlank(message = "Поле city не может быть пустым")
    @field:Size(
        max = 50,
        message = "Название города не может превышать 50 символов"
    )
    var city: String? = null,

    @Schema(description = "Название улицы", example = "Центральная")
    @field:NotBlank(message = "Поле street не может быть пустым")
    @field:Size(
        max = 50,
        message = "Название улицы не может превышать 50 символов"
    )
    var street: String? = null,

    @Schema(description = "Номер дома", example = "7")
    @field:NotBlank(message = "Поле houseNumber не может быть пустым")
    @field:Size(
        max = 10,
        message = "Номер дома не может превышать 10 символов"
    )
    var houseNumber: String? = null,

    @Schema(description = "Номер корпуса", example = "1")
    @field:Size(
        max = 10,
        message = "Номер корпуса не может быть превышать 10 символа"
    )
    var buildNumber: String? = null,

    @Schema(description = "Номер квартиры", example = "101")
    @field:Size(
        max = 10,
        message = "Номер квартиры не может превышать 10 символа"
    )
    var apartmentNumber: String? = null
)
