package ru.astondevs.mycare.dto.request.commercial;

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
import ru.astondevs.mycare.model.enums.PropertyType;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

/**
 * Запрос на оформление страхования предприятий (коммерческая недвижимость)
 *
 * <p>Этот класс представляет собой запрос содержащий данные необходимые для оформления
 * страхования предприятия (коммерческая недвижимость) Он включает информацию о адресе предприятия
 * (коммерческая недвижимость), параметры предприятия (коммерческая недвижимость) и параметры
 * страхования</p>
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CommercialInsuranceRequestBody {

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

    @Schema(description = "Площадь коммерческой недвижимости")
    @NotNull(message = "Поле square не может быть null")
    private BigDecimal square;

    @Schema(description = "сумма платежа (в зависимости от выбранной периодичности платежа)")
    @NotNull(message = "Поле paymentSum не может быть null")
    private BigDecimal paymentSum;

    @Schema(description = "страховая сумма")
    @NotNull(message = "Поле sumInsured не может быть null")
    private BigDecimal sumInsured;

    @Schema(description = "Стоимость страховки")
    @NotNull(message = "Поле cost не может быть null")
    private BigDecimal cost;

    @Schema(description = "Стоимость страховки")
    @NotNull(message = "Страховая сумма для движимого имущества")
    private BigDecimal costChattel;

    @Schema(description = "Тип коммерческой недвижимости")
    @NotNull(message = "Поле propertyType не может быть пустым")
    private PropertyType propertyType;

    @Schema(description = "Статус страховки")
    @NotNull(message = "Поле insuranceStatus не может быть пустым")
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

    @Schema(description = "Движимое имущество")
    @NotNull(message = "Поле isChattel не может быть null")
    private Boolean isChattel;
}