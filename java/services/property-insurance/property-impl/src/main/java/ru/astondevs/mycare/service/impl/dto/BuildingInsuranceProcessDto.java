package ru.astondevs.mycare.service.impl.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BuildingInsuranceProcessDto {

    private UUID propertyInsuranceId;

    private UUID propertyId;

    private UUID propertyTypeId;

    private UUID companyId;

    private UUID addressId;

    private Integer yearBuildBuilding;

    private BigDecimal square;

    private BigDecimal paymentSum;

    private BigDecimal sumInsured;

    private BigDecimal cost;

    private InsuranceStatus insuranceStatus;

    private PaymentFrequency paymentFrequency;

    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean isDeleted;

}
