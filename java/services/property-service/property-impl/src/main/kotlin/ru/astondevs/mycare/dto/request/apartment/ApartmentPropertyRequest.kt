package ru.astondevs.mycare.dto.request.apartment

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.enums.PropertyType
import ru.astondevs.mycare.model.enums.Usage
import ru.astondevs.mycare.model.enums.WallMaterial

data class ApartmentPropertyRequest(
    @field:Schema(
        description = "Площадь объекта",
        example = "55"
    )
    @field:NotNull(message = "Поле square не может быть null")
    val square: Int?,

    @field:Schema(
        description = "Стоимость внутреннего имущества",
        example = "200000"
    )
    @field:NotNull(message = "Поле costOfProperty не может быть null")
    val costOfProperty: Int?,

    @field:Schema(
        description = "Стоимость отделки",
        example = "300000"
    )
    @field:NotNull(message = "Поле costOfFinishing не может быть null")
    val costOfFinishing: Int?,

    @field:Schema(
        description = "Год постройки объекта недвижимости",
        example = "2010"
    )
    @field:NotNull(message = "Поле yearBuild не может быть null")
    val yearBuild: Int?,

    @field:Schema(
        description = "Использование объекта",
        example = "SELF"
    )
    @field:NotNull(message = "Поле usage не может быть пустым")
    val usage: Usage?,

    @field:Schema(
        description = "Ответственность перед третьими лицами (соседи)",
        example = "false"
    )
    @field:NotNull(message = "Поле thirdLiability не может быть пустым")
    val thirdLiability: Boolean?,

    @field:Schema(
        description = "Материал из которого преимущественно стостоит объект недвижимости",
        example = "MIXED"
    )
    @field:NotNull(message = "Поле wallMaterial не может быть пустым")
    val wallMaterial: WallMaterial?,

    @field:Schema(
        description = "Тип недвижимости",
        example = "HOUSE_PROPERTY"
    )
    @field:NotNull(message = "Поле propertyTypes не может быть пустым")
    val propertyType: PropertyType?
)
