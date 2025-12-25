package ru.astondevs.mycare.dto.request.house;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.request.house.IndividualHouseAddressRequest;
import ru.astondevs.mycare.dto.request.house.IndividualHousePropertyInsuranceRequest;
import ru.astondevs.mycare.dto.request.house.IndividualHousePropertyRequest;

/**
 * Запрос на оформление страхования дома
 *
 * <p>Этот класс представляет собой запрос, содержащий данные, необходимые для оформления
 * страхования дома
 * Он включает информацию о адресе дома, параметры дома и параметры страхования</p>
 */
@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class IndividualHouseInsuranceRequestBody {

    /**
     * id физ лица оформляющего страхование квартиры
     */
    @Schema(description = "id физ лица")
    private UUID individualId;

    /**
     * Адрес дома
     *
     * <p>Содержит данные о местоположении дома, такие как улица, номер и другие детали</p>
     */
    @Schema(description = "Адрес дома")
    private IndividualHouseAddressRequest address;

    /**
     * Параметры дома
     *
     * <p>Содержит информацию о характеристиках дома, таких как площадь, тип отделки и другие
     * параметры</p>
     */
    @Schema(description = "Параметры квартиры")
    private IndividualHousePropertyRequest houseProperty;

    /**
     * Параметры страхования
     *
     * <p>Содержит данные о страховании дома, такие как сумма страхования, условия и другие
     * параметры страхования</p>
     */
    @Schema(description = "Параметры страхования")
    private IndividualHousePropertyInsuranceRequest propertyInsurance;
}
