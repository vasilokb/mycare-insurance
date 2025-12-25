package ru.astondevs.mycare.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.Address;

/**
 * DTO для фильтрации данных страховок недвижимости
 *
 * @author Egor Chagorov
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PropertyInsuranceFilterDto implements Serializable {

    private UUID propertyInsuranceId;

    private LocalDate startDate;

    private LocalDate endDate;

    private Address address;

    private BigDecimal sumInsured;
}
