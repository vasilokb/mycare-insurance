package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.DocumentType;
import ru.astondevs.mycare.model.enums.InsuranceStatus;



/**
 * "Рассмотрение сотрудником СК заявки на выплату страхового возмещения отношении квартиры
 * Страница документации: PrSr 4 - (Ф/л) Рассмотрение страхового случая сотрудником компании
 *
 * @author Ruslan Radevich
 */

@Builder
public record ConsiderationOfTheInsuranceEventRequestDto(

    @NotNull(message = "Идентификатор страхового договора не может быть null")
    @Schema(description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f")
    UUID propertyAgreementId,

    @NotNull(message = "Идентификатор требования не может быть null")
    @Schema(description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f")
    UUID claimId,

    @NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    @Schema(description = "Сумма выплаты по заявлению", example = "150000.00")
    BigDecimal claimAmount,

    @NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    @Schema(description = "Описание повреждений",
        example = "Повреждение крыши из-за града, выбитые окна и т.д.")
    String descriptionOfDamage,

    @NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    @Schema(description = "Дата инцидента", example = "2024-07-15")
    LocalDate dateOfIncident,

    @NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    @Schema(description = "Статус заявки", example = "APPROVED")
    InsuranceStatus claimStatus,

    @Schema(description = "Письмо с причинами отказа")
    String reasonForRejection,

    @NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    @Schema(description = "Тип документа", example = "PHOTOGRAPH")
    DocumentType documentType,

    @NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    @Schema(description = "Url документа",
        example = "https://example.com/documents/inspection_report.pdf")
    String documentUrl,

    @NotBlank(message = "Не может быть null, не пустая и не содержит только пробелы")
    @Schema(description = "Название документа", example = "photo1.jpg")
    String documentName
) {

}
