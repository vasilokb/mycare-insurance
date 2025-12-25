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
import ru.astondevs.mycare.model.entity.Options;

/**
 * DTO для {@linkplain Options}
 *
 * @author Nazar Darvesh
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO дополнительных опций по страхованию")
public class OptionsDto implements Serializable {

    @NotNull(message = "Поле optionsPackId не может быть пустым")
    @Schema(description = "id дополнительного пакета опций")
    private UUID optionsPackId;

    @NotNull(message = "Поле  cancellation не может быть пустым")
    @Schema(description = "Отмена поездки")
    private Boolean cancellation;

    @NotNull(message = "Поле accident не может быть пустым")
    @Schema(description = "Страхование от несчастного случая")
    private Boolean accident;

    @NotNull(message = "Поле personalItem не может быть пустым")
    @Schema(description = "Страхование личных вещей")
    private Boolean personalItem;

    @NotNull(message = "Поле apartment не может быть пустым")
    @Schema(description = "Страхование квартиры на время путешествия")
    private Boolean apartment;

    @NotNull(message = "Поле pregnancyComplication не может быть пустым")
    @Schema(description = "Страхование на случай осложнения беременности")
    private Boolean pregnancyComplication;
}
