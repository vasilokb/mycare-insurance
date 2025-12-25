package ru.astondevs.mycare.dto.response;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.dto.TravelClaimDocumentDto;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.model.enums.PaymentStatus;

/**
 * DTO для предоставления списка всех заявок на получение выплаты по Id пользователя
 *
 * @author Igor Borzenkov
 */
@Builder
public record TravelClaimResponseDto(

    @NotNull(message = "Поле travelClaimId не может быть пустым")
    @Schema(description = "id заявления")
    UUID travelClaimId,

    @NotNull(message = "Поле claimAmount не может быть пустым")
    @Schema(description = "Сумма выплаты")
    BigDecimal claimAmount,

    @NotBlank(message = "Поле descriptionOfDamage не может быть пустым")
    @Schema(description = "Описание повреждений")
    String descriptionOfDamage,

    @NotNull(message = "Поле dateOfIncident не может быть пустым")
    @Schema(description = "Дата инцидента")
    LocalDate dateOfIncident,

    @NotNull(message = "Поле dateOfClaim не может быть пустым")
    @Schema(description = "Дата и время подачи заявки на страховую выплату")
    LocalDateTime dateOfClaim,

    @NotNull(message = "Поле claimStatus не может быть пустым")
    @Schema(description = "Статус заявки")
    InsuranceStatus claimStatus,

    @Schema(description = "Причина отклонения (если статус заявки = REJECTED)")
    String reasonForRejection,

    @NotNull(message = "Заявление на страхование не может быть пустым")
    @Schema(description = "id страхового полиса, по которому подано заявление")
    UUID travelAgreementId,

    @NotNull(message = "Заявление на страхование не может быть пустым")
    @Schema(description = "Заявление на страхование, связанное с полисом")
    UUID travelInsuranceId,

    @NotNull(message = "Дата полиса не может быть пустой")
    @Schema(description = "Дата полиса страхования")
    LocalDate date,

    @NotNull(message = "Поле isActive не может быть пустым")
    @Schema(description = "Является ли полис действующим")
    Boolean isActive,

    @NotNull(message = "Поле paymentStatus не может быть пустым")
    @Schema(description = "Статус оплаты полиса")
    PaymentStatus paymentStatus,

    @NotBlank(message = "Поле agreementNumber не может быть пустым")
    @Schema(description = "Номер договора страхования")
    String agreementNumber,

    @NotNull(message = "Поле travelProgramType не может быть пустым")
    @Schema(description = "Тип программы страхования")
    InsuranceType travelProgramType,

    @Schema(description = "Список документов")
    List<TravelClaimDocumentDto> documents
) {
}