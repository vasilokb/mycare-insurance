package ru.astondevs.mycare.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.DocumentType;

/**
 * DTO, содержащее информацию из тела запроса на создание заявки на получение страховой выплаты.
 *
 * @author Mikhail Snikhovskii
 */
@Builder
public record AutoClaimCreationRequestDto(

    @NotNull(message = "Идентификатор не может быть null")
    @Schema(description = "Идентификатор страхового договора",
        example = "2b2e8fef-06f7-4dc4-848b-b26dc5ebf732")
    UUID autoAgreementId,

    @NotNull(message = "Сумма страховой выплаты не может быть null")
    @Schema(description = "Сумма страховой выплаты", example = "1234567.89")
    BigDecimal claimAmount,

    @NotBlank(message = "Описание повреждений не может быть пустой строкой")
    @Schema(description = "Описание повреждений",
        example = "Водитель ВАЗ-2106 (клиент MyCare) в состоянии алкогольного опьянения "
                  + "не справился с управлением и съехал в кювет, повредив ЛКП")
    String descriptionOfDamage,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @NotNull(message = "Дата аварийного события не может быть null")
    @Schema(description = "Дата аварийного события", type = "string", example = "10-12-2024")
    LocalDate dataOfAccident,

    @NotEmpty(message = "Список документов не может быть пустым")
    @Valid
    @Schema(description = "Список документов, подтверждающих наступление страхового случая")
    List<ClaimDocumentCreationRequestDto> documentList

) {

    @Builder
    public record ClaimDocumentCreationRequestDto(

        @Schema(description = "Тип документа", example = "PHOTOGRAPH")
        @NotNull(message = "Поле documentType не может быть null")
        DocumentType documentType,

        @Schema(description = "Название документа", example = "damage_photo_1.jpg")
        @NotBlank(message = "Название документа не может быть пустой строкой")
        String documentName) {

    }
}
