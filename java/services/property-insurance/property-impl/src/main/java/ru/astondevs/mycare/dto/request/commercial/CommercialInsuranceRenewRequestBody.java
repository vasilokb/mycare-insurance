package ru.astondevs.mycare.dto.request.commercial;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.enums.PropertyType;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CommercialInsuranceRenewRequestBody {

    @NotNull(message = "Поле propertyId не может быть null.")
    @Schema(description = "Id страхуемого имущества.")
    private Property propertyId;

    @NotNull(message = "Поле parentInsuranceId не может быть null.")
    @Schema(description = "Идентификационный номер продленной заявки.")
    private UUID parentInsuranceId;

    @NotNull(message = "Поле propertyTypeId не может быть null.")
    @Schema(description = "Id типа страхуемого имущества.")
    private UUID propertyTypeId;

    @NotNull(message = "Поле companyId не может быть null.")
    @Schema(description = "company_id из user_service (юр. лицо).")
    private UUID companyId;

    @NotNull(message = "Поле addressId не может быть null.")
    @Schema(description = "Id адреса.")
    private UUID addressId;

    @NotNull(message = "Поле cost не может быть null.")
    @Schema(description = "Стоимость полиса (цена, за которую страхователь приобретает полис).")
    private BigDecimal cost;

    @NotNull(message = "Поле square не может быть null.")
    @Schema(description = "Площадь здания.")
    private BigDecimal square;

    @NotNull(message = "Поле costChattel не может быть null.")
    @Schema(description = "Страховая сумма для движимого имущества.")
    private BigDecimal costChattel;

    @NotNull(message = "Поле sumInsured не может быть null.")
    @Schema(description = "Страховая сумма.")
    private BigDecimal sumInsured;

    @NotNull(message = "Поле paymentSum не может быть null.")
    @Schema(description = "Сумма платежа.")
    private BigDecimal paymentSum;

    @NotNull(message = "Поле propertyType не может быть null.")
    @Schema(description = "Тип коммерческой недвижимости.")
    private PropertyType propertyType;

    @NotNull(message = "Поле insuranceStatus не может быть null.")
    @Schema(description = "статус заявления на полис.")
    private InsuranceStatus insuranceStatus;

    @NotNull(message = "Поле paymentFrequency не может быть null.")
    @Schema(description = "Периодичность  платежей по полису.")
    private PaymentFrequency paymentFrequency;

    @NotNull(message = "Поле startDate не может быть null.")
    @Schema(description = "Дата начала действия полиса.")
    private LocalDate startDate;

    @NotNull(message = "Поле endDate не может быть null.")
    @Schema(description = "Дата окончания действия полиса.")
    private LocalDate endDate;

    @NotNull(message = "Поле isChattel не может быть null.")
    @Schema(description = "Движимое имущество.")
    private Boolean isChattel;

    @NotNull(message = "Поле isDeleted не может быть null.")
    @Schema(description = "Отметка, является ли заявление удаленным пользователем.")
    private Boolean isDeleted;
}