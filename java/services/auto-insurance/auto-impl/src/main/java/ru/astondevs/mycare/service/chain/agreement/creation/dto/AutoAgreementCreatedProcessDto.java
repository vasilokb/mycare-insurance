package ru.astondevs.mycare.service.chain.agreement.creation.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.AutoAgreement;

/**
 * DTO для AuSr 2 - Создание договора страхования авто, используется в AutoAgreementServiceImpl
 *
 * @author Victor Vityushov
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AutoAgreementCreatedProcessDto {

    @Schema(description = "id заявления")
    private UUID autoInsuranceId;

    @Schema(description = "Договор страхования автомобиля")
    private AutoAgreement autoAgreement;
}
