package ru.astondevs.mycare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.enums.PropertyType;

/**
 * DTO для {@linkplain Property}
 *
 * @author Filipp Stavcev
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность разновидности недвижимости для домов")
public class HousePropertyDto implements Serializable {

    @NotNull(message = "UUID housePropertyId не может быть пустым")
    @Schema(description = "Уникальный id набора параметров при страховании дома")
    private UUID housePropertyId;

    @NotNull(message = "Поле houseType не может быть пустым")
    @Schema(description = "Тип строения")
    private PropertyType houseType;

    @NotNull(message = "Поле square не может быть пустым")
    @Schema(description = "Площадь дома")
    private BigDecimal square;

    @NotNull(message = "Поле yearBuildHouse не может быть пустым")
    @Schema(description = "Год постройки дома")
    private Integer yearBuildHouse;
}

