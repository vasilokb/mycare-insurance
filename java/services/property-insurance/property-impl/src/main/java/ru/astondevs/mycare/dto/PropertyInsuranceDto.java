package ru.astondevs.mycare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

/**
 * DTO для {@linkplain PropertyInsurance}
 *
 * @author Filipp Stavcev
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность страховки для недвижимости")
public class PropertyInsuranceDto implements Serializable {

    @NotNull(message = "UUID propertyInsuranceId не может быть пустым")
    @Schema(description = "Уникальный id страховки")
    private UUID propertyInsuranceId;

    @NotNull(message = "UUID физ.лица не может быть пустым")
    @Schema(description = "Уникальный id физ.лица")
    private UUID individualId;

    @NotNull(message = "Адрес не может быть пустым")
    @Schema(description = "Адрес")
    private Address address;

    @NotNull(message = "Стоимость страховки не может быть пустой")
    @Schema(description = "Стоимость страховки")
    private BigDecimal cost;

    @NotNull(message = "Дата создания записи не может быть пустой")
    @Schema(description = "Дата и время подачи заявления")
    private LocalDateTime creationDate;

    @NotNull(message = "Дата начала действия полиса не может быть пустой")
    @Schema(description = "Дата начала действия полиса")
    private LocalDate startDate;

    @NotNull(message = "Дата окончания действия полиса не может быть пустой")
    @Schema(description = "Дата окончания действия полиса")
    private LocalDate endDate;

    @NotNull(message = "Поле InsuranceStatus не может быть пустым")
    @Schema(description = "Статус страховки")
    private InsuranceStatus insuranceStatus;

    @NotNull(message = "UUID продленной заявки не может быть пустым")
    @Schema(description = "id продленной заявки")
    private UUID parentInsuranceId;

    @Schema(description = "Письмо с причинами отказа")
    private String rejectionReport;

    @Schema(description = "Дата отклонения заявки Пользователя Сотрудником СК")
    private LocalDate rejectionDate;

    @Schema(description = "Страховая сумма")
    private BigDecimal sumInsured;

    @NotNull(message = "Поле paymentFrequency не может быть пустым")
    @Schema(description = "Периодичность платежей по полису")
    private PaymentFrequency paymentFrequency;

    @NotNull(message = "Поле paymentSum не может быть пустым")
    @Schema(description = "Сумма платежа")
    private BigDecimal paymentSum;

    @NotNull(message = "Поле companyId не может быть пустым")
    @Schema(description = "ID Юр. лица из User-Service")
    private UUID companyId;

    @NotNull(message = "Поле propertyId не может быть пустым")
    @Schema(description = "ID страхуемого имущества")
    private Property propertyId;

    @NotNull(message = "Поле risksTheft не может быть пустым")
    @Schema(description = "Страховка ли от кражи", example = "true")
    boolean risksTheft;

    @NotNull(message = "Поле risksFire не может быть пустым")
    @Schema(description = "Страховка ли от пожара", example = "false")
    boolean risksFire;

    @NotNull(message = "Поле risksFlooding не может быть пустым")
    @Schema(description = "Страховка ли от затопления", example = "false")
    boolean risksFlooding;

    @NotNull(message = "Поле risksDisasters не может быть пустым")
    @Schema(description = "Страховка ли от стихийных бедствий", example = "true")
    boolean risksDisasters;

    @NotBlank(message = "Поле documents не может быть пустым")
    @Schema(description = "URL документа или путь к документу, который был загружен пользователем.",
            example = "https://example.com/document.jpg")
    String documents;
}
