package ru.astondevs.mycare.service.impl.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.AddressDto;
import ru.astondevs.mycare.dto.ApartmentPropertyDto;
import ru.astondevs.mycare.dto.PropertyInsuranceDto;

import java.util.UUID;

/**
 * DTO для процесса оформления страхования квартиры
 *
 * <p>Этот класс представляет данные, которые используются для оформления страхования квартиры,
 * включая информацию о собственнике,
 * адресе, квартире и страховании имущества</p>
 *
 */
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApartmentInsuranceProcessDto {

    /**
     * Уникальный идентификатор страхования.
     */
    private UUID individualId;

    /**
     * Информация об адресе квартиры.
     */
    private AddressDto address;

    /**
     * Информация о квартире.
     */
    private ApartmentPropertyDto apartmentParameters;

    /**
     * Информация о страховании имущества.
     */
    private PropertyInsuranceDto propertyInsurance;
}
