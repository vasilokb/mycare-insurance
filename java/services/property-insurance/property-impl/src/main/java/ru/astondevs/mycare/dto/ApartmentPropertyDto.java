package ru.astondevs.mycare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.enums.PropertyType;
import ru.astondevs.mycare.model.enums.Usage;
import ru.astondevs.mycare.model.enums.WallMaterial;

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
@Schema(description = "Сущность разновидности недвижимости для квартир")
public class ApartmentPropertyDto implements Serializable {

    @NotNull(message = "UUID apartmentPropertyId не может быть пустым")
    @Schema(description = "Уникальный id набора параметров при страховании квартиры")
    private UUID apartmentPropertyId;

    @NotNull(message = "Поле square не может быть null")
    private Integer square;

    @NotNull(message = "Поле costOfProperty не может быть null")
    private Integer costOfProperty;

    @NotNull(message = "Поле costOfFinishing не может быть null")
    private Integer costOfFinishing;

    @NotNull(message = "Поле yearBuild не может быть null")
    private Integer yearBuild;

    @NotNull(message = "Поле usage не может быть пустым")
    Usage usage;

    @NotNull(message = "Поле thirdLiability не может быть пустым")
    Boolean thirdLiability;

    @NotNull(message = "Поле wallMaterial не может быть пустым")
    WallMaterial wallMaterial;

    @NotNull(message = "Поле propertyTypes не может быть пустым")
    PropertyType propertyType;
}
