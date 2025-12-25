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
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.enums.PaymentStatus;

/**
 * DTO для {@linkplain TravelAgreement}
 *
 * @author Nazar Darvesh
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность полиса страхования")
public class TravelAgreementDto implements Serializable {

    @NotNull(message = "Поле agreementId не может быть пустым")
    @Schema(description = "id полиса страхования")
    private UUID travelAgreementId;

    @NotNull(message = "Заявление на страхование не может быть пустым")
    @Schema(description = "Заявление на страхование, связанное с полисом")
    private TravelInsuranceDto travelInsurance;

    @NotNull(message = "Дата полиса не может быть пустой")
    @Schema(description = "Дата полиса страхования")
    private LocalDate date;

    @NotNull(message = "Поле isActive не может быть пустым")
    @Schema(description = "Является ли полис действующим")
    private Boolean isActive;

    @NotNull(message = "Поле paymentStatus не может быть пустым")
    @Schema(description = "Статус оплаты полиса")
    private PaymentStatus paymentStatus;

    @NotBlank(message = "Поле agreementNumber не может быть пустым")
    @Schema(description = "Номер договора страхования")
    private String agreementNumber;
}
