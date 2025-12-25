package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


/**
 * Форма заявки для получения страховой выплаты по страховке дома или квартиры
 * Страница документации: PrSr 3 - Отправить заявление на получение страховой выплаты (Дом и Квартира)
 *
 * @author Pavel Zhykhar
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsuranceClaimRequest {

    @NotNull(message = "Идентификатор страхового договора не может быть null")
    @Schema(description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f")
    private UUID propertyAgreementId;

    @Schema(description = "Сумма требования", example = "550.5")
    @NotNull(message = "Поле claimAmount не может быть пустым")
    private BigDecimal claimAmount;

    @Schema(description = "Описание повреждений, связанных с требованием", example = "Затопили соседи сверху")
    @NotBlank(message = "Поле descriptionOfDamage не может быть пустым")
    private String descriptionOfDamage;

    @Schema(description = "Дата инцидента, по которому сделано требование")
    @NotNull(message = "Поле dateOfIncident не может быть пустым")
    private LocalDate dateOfIncident;

    @Schema(description = "Список документов физ. лица")
    @NotNull(message = "Поле documents не может быть пустым")
    private ClaimDocumentRequest documents;
}
