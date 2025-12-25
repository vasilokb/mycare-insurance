package ru.astondevs.mycare.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.ClaimStatus;
import ru.astondevs.mycare.model.enums.DocumentType;

/**
 * Dto для отображения подробной информации о заявлении на страховую выплату
 *
 * @author Mikhail Snikhovskii
 */
@Builder
public record AutoClaimInfoResponseDto(

    @Schema(description = "Сумма страховой выплаты", example = "1234567.89")
    BigDecimal claimAmount,

    @Schema(description = "Номер страхового договора", example = "AUT-124090001")
    String autoAgreementNumber,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @Schema(description = "Дата аварийного события", type = "string", example = "10-12-2024")
    LocalDate dataOfAccident,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @Schema(description = "Дата и время подачи заявки на получение страховой выплаты",
        example = "12-09-2024 15:25:33")
    LocalDateTime dataOfClaim,

    @Schema(description = "Статус заявки", example = "APPROVED")
    ClaimStatus claimStatus,

    @Schema(description = "Причина отклонения, если заявка отклонена",
        example = "Недостаточно доказательств повреждений", nullable = true)
    String reasonForRejection,

    @Schema(description = "Описание повреждений",
        example = "Водитель автомобиля ВАЗ-2106 (виновник ДТП) в состоянии алкогольного опьянения "
                  + "не справился с управлением, выехал на полосу встречного движения, "
                  + "и допустил лобовое столкновение с Лада Приора (пострадавший, клиент MyCare)")
    String descriptionOfDamage,

    @Schema(description = "Список документов, связанных с заявлением")
    List<ClaimInfoResponseDocumentDto> documents
) {
    @Builder
    public record ClaimInfoResponseDocumentDto(
        @Schema(description = "Тип документа", example = "PHOTOGRAPH")
        DocumentType documentType,

        @Schema(description = "Название документа", example = "photo1.jpg")
        String documentName,

        @Schema(description = "Дата и время загрузки документа", example = "12-09-2024 15:25:33")
        LocalDateTime uploadDate,

        @Schema(description = "Уникальный идентификатор документа",
            example = "tyu5544-sd5ft-kl565-sr74rtt-zsdf45v1dcf")
        UUID documentId) {}
}
