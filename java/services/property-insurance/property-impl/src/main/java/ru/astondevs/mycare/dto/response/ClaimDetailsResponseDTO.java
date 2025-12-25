package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import ru.astondevs.mycare.dto.AddressDto;
import ru.astondevs.mycare.model.entity.InsuranceClaim;

/**
 * DTO для
 * {@linkplain InsuranceClaim PrSr 6 - Посмотреть подробную информацию по заявке на выплату
 * (Недвижимость физ. лица)}
 *
 * @author Nazar Darvesh
 */
public record ClaimDetailsResponseDTO(

    @Schema(description = "Уникальный идентификатор заявления на выплату",
        example = "123e4567-e89b-12d3-a456-426614174430")
    UUID claimId,

    @Schema(description = "Тип недвижимости, который может быть \"Здание\" или" +
            " \"Коммерческая недвижимость\" для юр. лица.", example = "COMMERCIAL_PROPERTY")
    String propertyTypeDescription,

    @Schema(description = "Объект, содержащий адрес недвижимости, связанный с заявкой", example = "")
    AddressDto address,

    @Schema(description = "Сумма выплаты по заявлению", example = "150000.00")
    BigDecimal claimAmount,

    @Schema(description = "Номер полиса.", example = "PRP-424010001")
    UUID propertyInsuranceId,

    @Schema(description = "Идентификатор страхового договора", example = "3857c1b5-17f8-4721-9156-3bd5f523155f")
    UUID propertyAgreementId,

    @Schema(description = "Дата инцидента", example = "")
    LocalDate dateOfIncident,

    @Schema(description = "Дата и время подачи заявки", example = "")
    LocalDateTime dateOfClaim,

    @Schema(description = "Статус заявки", example = "APPROVED")
    String claimStatus,

    @Schema(description = "Причина отклонения, если заявка отклонена",
        example = "Недостаточно доказательств повреждений")
    String reasonForRejection,

    @Schema(description = "Описание повреждений", example = "Повреждение крыши из-за града, выбитые окна и т.д.")
    String descriptionOfDamage,

    @Schema(description = "Список документов, связанных с заявлением.", example = "")
    List<DocumentResponse> documents
) {

}
