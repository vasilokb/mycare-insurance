package ru.astondevs.mycare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Дто для {@linkplain BuildingPropertyDto}
 *
 * @author Azimov Ruslan
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность здания")
public class BuildingPropertyDto {

    @NotNull(message = "UUID buildingPropertyId не может быть пустым")
    @Schema(description = "Id здания")
    private UUID buildingPropertyId;

    @NotNull(message = "Поле square не может быть пустым")
    @Schema(description = "Площадь здания")
    private BigDecimal square;

    @NotNull(message = "Поле yearBuild не может быть пустым")
    @Schema(description = "Год постройки здания")
    private Integer yearBuildBuilding;
}
