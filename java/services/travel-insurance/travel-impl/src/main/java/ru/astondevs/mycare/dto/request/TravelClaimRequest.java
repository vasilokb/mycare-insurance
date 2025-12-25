package ru.astondevs.mycare.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import lombok.Builder;

/**
 * DTO для TrSr 3 - Отправить заявление на получение страховой выплаты (Путешествия)
 *
 * @author Nazar Darvesh
 */
@Builder
public record TravelClaimRequest(

    @NotNull(message = "Поле agreementId не может быть пустым")
    @Schema(description = "id полиса страхования", example = "b77964f8-dd47-4b1c-aa66-d825bf6298bc")
    UUID travelAgreementId,

    @NotNull(message = "Поле claimAmount не может быть пустым")
    @Positive(message = "Сумма выплаты должна быть положительным числом")
    @Schema(description = "Сумма выплаты", example = "20000")
    BigDecimal claimAmount,

    @NotBlank(message = "Поле descriptionOfDamage не может быть пустым")
    @Schema(description = "Описание повреждений", example = "Повреждение спортивного оборудования")
    String descriptionOfDamage,

    @NotNull(message = "Поле dateOfIncident не может быть пустым")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @PastOrPresent(message = "Дата инцидента не может быть в будущем")
    @Schema(description = "Дата инцидента", example = "12-11-2024", type = "string")
    LocalDate dateOfIncident,

    @Valid
    @NotNull(message = "Поле documents не может быть пустым")
    List<TravelClaimDocumentRequest> documents
) {
}
