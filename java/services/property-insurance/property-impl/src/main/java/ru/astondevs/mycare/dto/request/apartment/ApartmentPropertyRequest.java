package ru.astondevs.mycare.dto.request.apartment;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import ru.astondevs.mycare.model.enums.PropertyType;
import ru.astondevs.mycare.model.enums.Usage;
import ru.astondevs.mycare.model.enums.WallMaterial;

public record ApartmentPropertyRequest(
    @NotNull(message = "Поле square не может быть null")
    @Schema(description = "Площадь объекта", example = "55")
    Integer square,

    @NotNull(message = "Поле costOfProperty не может быть null")
    @Schema(description = "Стоимость внутреннего имущества", example = "200000")
    Integer costOfProperty,

    @NotNull(message = "Поле costOfFinishing не может быть null")
    @Schema(description = "Стоимость отделки", example = "300000")
    Integer costOfFinishing,

    @NotNull(message = "Поле yearBuild не может быть null")
    @Schema(description = "Год постройки объекта недвижимости", example = "2010")
    Integer yearBuild,

    @NotNull(message = "Поле usage не может быть пустым")
    @Schema(description = "Использование объекта", example = "SELF")
    Usage usage,

    @NotNull(message = "Поле thirdLiability не может быть пустым")
    @Schema(description = "Ответственность перед третьими лицами (соседи)", example = "false")
    Boolean thirdLiability,

    @NotNull(message = "Поле wallMaterial не может быть пустым")
    @Schema(description = "Материал из которого преимущественно стостоит объект недвижимости", example = "MIXED")
    WallMaterial wallMaterial,

    @NotNull(message = "Поле propertyTypes не может быть пустым")
    @Schema(description = "Тип недвижимости", example = "HOUSE_PROPERTY")
    PropertyType propertyType
) {}
