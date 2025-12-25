package ru.astondevs.mycare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.Agreement;
import ru.astondevs.mycare.model.enums.PaymentStatus;

/**
 * DTO для {@linkplain Agreement}
 *
 * @author Filipp Stavcev
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность полиса страхования")
public class AgreementDto implements Serializable {

    @NotNull(message = "UUID agreementId не может быть пустым")
    @Schema(description = "id полиса страхования")
    private UUID propertyAgreementId;

    @NotBlank(message = "Номер полиса не может быть пустым")
    @Schema(description = "номер страхования")
    private String agreementNumber;

    @NotNull(message = "Дата полиса не может быть пустой")
    @Schema(description = "Дата полиса страхования")
    private LocalDate date;

    @Schema(description = "Является ли договор действующим")
    private boolean isActive;

    @NotNull(message = "Поле paymentStatus не может быть пустым")
    @Schema(description = "Статус оплаты полиса")
    private PaymentStatus paymentStatus;
}
