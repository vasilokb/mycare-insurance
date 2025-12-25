package ru.astondevs.mycare.dto.request.building;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

/**
 * Запрос на оформление страхования предприятий (здание)
 *
 * <p>Этот класс представляет собой запрос содержащий данные необходимые для оформления
 * страхования предприятия (здания) Он включает информацию о адресе предприятия (здания), параметры
 * предприятия (здания) и параметры страхования</p>
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BuildingInsuranceRequestBody {

    @Schema(description = "id страхуемого имущества")
    @NotNull(message = "Поле propertyId не может быть null")
    private Property propertyId;

    @Schema(description = "id типа страхуемого имущества")
    @NotNull(message = "Поле propertyTypeId не может быть null")
    private UUID propertyTypeId;

    @Schema(description = "id юридического лица")
    @NotNull(message = "Поле companyId не может быть null")
    private UUID companyId;

    @Schema(description = "id адреса")
    @NotNull(message = "Поле addressId не может быть null")
    private UUID addressId;

    @Schema(description = "год постройки здания")
    @NotNull(message = "Поле yearBuildBuilding не может быть null")
    private Integer yearBuildBuilding;

    @Schema(description = "площадь здания")
    @NotNull(message = "Поле square не может быть null")
    private BigDecimal square;

    @Schema(description = "сумма платежа (в зависимости от выбранной периодичности платежа)")
    @NotNull(message = "Поле paymentSum не может быть null")
    private BigDecimal paymentSum;

    @Schema(description = "страховая сумма")
    @NotNull(message = "Поле sumInsured не может быть null")
    private BigDecimal sumInsured;

    @Schema(description = "Стоимость страховки")
    @NotNull(message = "Стоимость страховки не может быть пустой")
    private BigDecimal cost;

    @Schema(description = "Статус страховки")
    @NotNull(message = "Поле InsuranceStatus не может быть пустым")
    private InsuranceStatus insuranceStatus;

    @Schema(description = "Периодичность платежей по полису")
    @NotNull(message = "Поле paymentFrequency не может быть пустым")
    private PaymentFrequency paymentFrequency;

    @Schema(description = "Дата начала действия полиса")
    @NotNull(message = "Дата начала действия полиса не может быть пустой")
    private LocalDate startDate;

    @Schema(description = "Дата окончания действия полиса")
    @NotNull(message = "Дата окончания действия полиса не может быть пустой")
    private LocalDate endDate;

    @Schema(description = "Отметка удалена ли заявка на страхование пользователем")
    @NotNull(message = "Поле isDeleted не может быть null")
    private Boolean isDeleted;
}