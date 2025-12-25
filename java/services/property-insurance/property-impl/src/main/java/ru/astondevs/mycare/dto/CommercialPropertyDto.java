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
 * Дто для {@linkplain Property}
 *
 * @author Azimov Ruslan
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность коммерческого объекта")
public class CommercialPropertyDto implements Serializable {

    @NotNull(message = "UUID commercialPropertyId не может быть пустым")
    @Schema(description = "Id коммерческого объекта")
    private UUID commercialPropertyId;

    @NotNull(message = "Поле propertyType не может быть пустым")
    @Schema(description = "Тип строения")
    private PropertyType propertyType;

    @NotNull(message = "Поле square не может быть пустым")
    @Schema(description = "Площадь объекта")
    private BigDecimal square;

    @Schema(description = "Является ли движимым имуществом")
    private Boolean isChattel;

    @NotNull(message = "Поле costChattel не может быть пустым")
    @Schema(description = "Страховая сумма для движимого имущества")
    private BigDecimal costChattel;
}
