package ru.astondevs.mycare.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.enums.Geography;
import ru.astondevs.mycare.model.enums.Program;

public record IndividualHouseProcedureDto(

    @NotNull
    UUID individualId,

    @NotNull
    String country,

    @NotNull
    String region,

    @NotNull
    String district,

    @NotNull
    String city,

    @NotNull
    String street,

    @NotNull
    String houseNumber,

    @NotNull
    String buildNumber,

    @NotNull
    BigDecimal cost,

    @NotNull
    LocalDate startDate,

    @NotNull
    LocalDate endDate,

    @NotNull
    BigDecimal sumInsured,

    @NotNull
    BigDecimal paymentSum,

    @NotNull
    Property property,

    @NotNull
    int yearBuildHouse,

    @NotNull
    Geography geography,

    @NotNull
    Program program

) {}