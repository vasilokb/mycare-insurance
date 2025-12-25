package ru.astondevs.mycare.dto.request.house;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import ru.astondevs.mycare.model.enums.Geography;
import ru.astondevs.mycare.model.enums.Program;
import ru.astondevs.mycare.model.enums.PropertyType;

public record IndividualHousePropertyInsuranceRequest(

    @NotNull(message = "Поле houseType не может быть пустым")
    @Schema(description = "Тип строения (стены)")
    PropertyType houseType,

    @NotNull(message = "Поле yearBuildHouse не может быть пустым.")
    @Size(max = 10, message = "Поле yearBuildHouse не может превышать 10 символов.")
    @Min(value = 1950, message = "Минимальное значение года: 1950.")
    @Schema(description = "Год постройки")
    Integer yearBuildHouse,

    @NotNull(message = "Поле geography не может быть пустым")
    @Schema(description = "Географическое положение")
    Geography geography,

    @NotNull(message = "Поле program не может быть пустым")
    @Schema(description = "Программа страхования")
    Program program
) { }