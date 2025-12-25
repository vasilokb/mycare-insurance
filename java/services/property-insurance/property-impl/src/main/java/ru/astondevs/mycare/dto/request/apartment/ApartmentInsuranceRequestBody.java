package ru.astondevs.mycare.dto.request.apartment;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.request.apartment.ApartmentAddressRequest;
import ru.astondevs.mycare.dto.request.apartment.ApartmentPropertyInsuranceRequest;
import ru.astondevs.mycare.dto.request.apartment.ApartmentPropertyRequest;

/**
 * Запрос на оформление страхования квартиры
 *
 * <p>Этот класс представляет собой запрос, содержащий данные, необходимые для оформления страхования квартиры
 * Он включает информацию о адресе квартиры, параметры квартиры и параметры страхования</p>
 */
@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class ApartmentInsuranceRequestBody {

    /**
     * id физ лица оформляющего страхование квартиры
     */
    @NotNull
    @Schema(description = "id физ лица")
    private UUID individualId;

    /**
     * Адрес квартиры
     *
     * <p>Содержит данные о местоположении квартиры, такие как улица, номер дома и другие детали</p>
     */
    @Valid
    @NotNull
    @Schema(description = "Адрес квартиры")
    private ApartmentAddressRequest address;

    /**
     * Параметры квартиры
     *
     * <p>Содержит информацию о характеристиках квартиры, таких как площадь, тип отделки и другие параметры</p>
     */
    @Valid
    @NotNull
    @Schema(description = "Параметры квартиры")
    private ApartmentPropertyRequest apartmentParameters;

    /**
     * Параметры страхования
     *
     * <p>Содержит данные о страховании квартиры, такие как сумма страхования, условия и другие
     * параметры страхования</p>
     */
    @Valid
    @NotNull
    @Schema(description = "Параметры страхования")
    private ApartmentPropertyInsuranceRequest propertyInsurance;
}
