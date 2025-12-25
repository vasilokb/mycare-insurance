package ru.astondevs.mycare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.TravelProgram;
import ru.astondevs.mycare.model.enums.Country;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.model.enums.Sport;

/**
 * DTO для {@linkplain TravelProgram}
 *
 * @author Nazar Darvesh
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO программы страхования")
public class TravelProgramDto implements Serializable {

    @NotNull(message = "Поле travelProgramId не может быть пустым")
    @Schema(description = "id программы страхования")
    private UUID travelProgramId;

    @NotNull(message = "Поле  birthdate не может быть пустым")
    @Schema(description = "Дата рождения страхуемой персоны")
    private LocalDate birthdate;

    @NotNull(message = "Поле country не может быть пустым")
    @Schema(description = "Страна посещения")
    private Country country;

    @Schema(description = "Виды спорта в путешествии")
    private Sport sport;

    @NotNull(message = "Поле travelProgramType не может быть пустым")
    @Schema(description = "Тип программы страхования")
    private InsuranceType travelProgramType;

    @NotNull(message = "Поле medicalCost не может быть пустым")
    @Schema(description = "Медицинские расходы")
    private Boolean medicalCost;

    @NotNull(message = "Поле medicalTransportation не может быть пустым")
    @Schema(description = "Медицинская транспортировка")
    private Boolean medicalTransportation;

    @NotNull(message = "Поле deathRepatriation не может быть пустым")
    @Schema(description = "Репатриация в случае смерти")
    private Boolean deathRepatriation;

    @NotNull(message = "Поле emergStomatology не может быть пустым")
    @Schema(description = "Экстренная стоматология")
    private Boolean emergStomatology;

    @NotNull(message = "Поле transportCost не может быть пустым")
    @Schema(description = "Транспортные расходы")
    private Boolean transportCost;

    @NotNull(message = "Поле urgentMessages не может быть пустым")
    @Schema(description = "Оплата срочных сообщений")
    private Boolean urgentMessages;

    @NotNull(message = "Поле lostDocuments не может быть пустым")
    @Schema(description = "Потеря и похищение документов")
    private Boolean lostDocuments;

    @NotNull(message = "Поле legalSupport не может быть пустым")
    @Schema(description = "Юридическая помощь")
    private Boolean legalSupport;

    @NotNull(message = "Поле baggage не может быть пустым")
    @Schema(description = "Страхование багажа")
    private Boolean baggage;

    @NotNull(message = "Поле thirdLiability не может быть пустым")
    @Schema(description = "Ответственность перед третьими лицами")
    private Boolean thirdLiability;

    @NotNull(message = "Поле observation не может быть пустым")
    @Schema(description = "Обсервация")
    private Boolean observation;

    @Schema(description = "Дополнительный пакета опций")
    private OptionsDto optionsPack;
}
