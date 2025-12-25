package ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto

import io.swagger.v3.oas.annotations.media.Schema

/**
 * DTO для
 * [AddressResponseDto представляет иформацию об адресе][PropertyAgreementResponseDto]
 *
 * @author Ruslan Radevich
 */
data class AddressResponseDto(
    @field:Schema(
        description = "Название города",
        example = "Екатеринбург"
    )
    val city: String?,

    @field:Schema(
        description = "Название улицы",
        example = "Блюхера"
    )
    val street: String?,

    @field:Schema(
        description = "Номер дома",
        example = "348"
    )
    val houseNumber: String?
)
