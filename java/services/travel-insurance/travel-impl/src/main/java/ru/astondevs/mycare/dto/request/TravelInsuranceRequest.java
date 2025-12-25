package ru.astondevs.mycare.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.InsuranceType;

/**
 * DTO для
 * {@linkplain TravelInsurance TrSr 1 - Отправка заявки на оформление туристической страховки}
 *
 * @author Nazar Darvesh
 */
@Builder
public record TravelInsuranceRequest(

    @NotNull(message = "Поле cancellation не может быть пустым")
    @Schema(description = "Отмена поездки", example = "false", type = "boolean")
    Boolean cancellation,

    @NotNull(message = "Поле accident не может быть пустым")
    @Schema(description = "Страхование от несчастного случая", example = "false", type = "boolean")
    Boolean accident,

    @NotNull(message = "Поле personalItem не может быть пустым")
    @Schema(description = "Страхование личных вещей", example = "false", type = "boolean")
    Boolean personalItem,

    @NotNull(message = "Поле apartment не может быть пустым")
    @Schema(description = "Страхование квартиры на время путешествия", example = "false", type = "boolean")
    Boolean apartment,

    @NotNull(message = "Поле pregnancyComplication не может быть пустым")
    @Schema(description = "Страхование на случай осложнения беременности", example = "false", type = "boolean")
    Boolean pregnancyComplication,

    @NotNull(message = "Поле  birthdate не может быть пустым")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @Schema(description = "Дата рождения страхуемой персоны", example = "11-08-2002", type = "string")
    LocalDate birthdate,

    @NotBlank(message = "Поле country не может быть пустым")
    @Schema(description = "Страна посещения", example = "Россия")
    String country,

    @Schema(description = "Виды спорта в путешествии", example = "Катание на лыжах")
    String sport,

    @NotNull(message = "Поле travelProgramType не может быть пустым")
    @Schema(description = "Тип программы страхования", example = "BASIC")
    InsuranceType travelProgramType,

    @NotNull(message = "Поле medicalCost не может быть пустым")
    @Schema(description = "Медицинские расходы", example = "false", type = "boolean")
    Boolean medicalCost,

    @NotNull(message = "Поле medicalTransportation не может быть пустым")
    @Schema(description = "Медицинская транспортировка", example = "true", type = "boolean")
    Boolean medicalTransportation,

    @NotNull(message = "Поле deathRepatriation не может быть пустым")
    @Schema(description = "Репатриация в случае смерти", example = "true", type = "boolean")
    Boolean deathRepatriation,

    @NotNull(message = "Поле emergStomatology не может быть пустым")
    @Schema(description = "Экстренная стоматология", example = "false", type = "boolean")
    Boolean emergStomatology,

    @NotNull(message = "Поле transportCost не может быть пустым")
    @Schema(description = "Транспортные расходы", example = "true", type = "boolean")
    Boolean transportCost,

    @NotNull(message = "Поле urgentMessages не может быть пустым")
    @Schema(description = "Оплата срочных сообщений", example = "true", type = "boolean")
    Boolean urgentMessages,

    @NotNull(message = "Поле lostDocuments не может быть пустым")
    @Schema(description = "Потеря и похищение документов", example = "false", type = "boolean")
    Boolean lostDocuments,

    @NotNull(message = "Поле legalSupport не может быть пустым")
    @Schema(description = "Юридическая помощь", example = "true", type = "boolean")
    Boolean legalSupport,

    @NotNull(message = "Поле baggage не может быть пустым")
    @Schema(description = "Страхование багажа", example = "false", type = "boolean")
    Boolean baggage,

    @NotNull(message = "Поле thirdLiability не может быть пустым")
    @Schema(description = "Ответственность перед третьими лицами", example = "false", type = "boolean")
    Boolean thirdLiability,

    @NotNull(message = "Поле observation не может быть пустым")
    @Schema(description = "Обсервация", example = "false", type = "boolean")
    Boolean observation,

    @NotNull(message = "Поле  individualId не может быть пустым")
    @Schema(description = "id пользователя", example = "10111681-d18f-4830-ac25-c1f3460d6311")
    UUID individualId,

    @NotNull(message = "Поле insuranceStatus не может быть пустым")
    @Schema(description = "Статус заявления на полис", example = "PENDING")
    InsuranceStatus insuranceStatus,

    @NotNull(message = "Дата начала действия полиса не может быть пустой")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @Schema(description = "Дата начала действия полиса", example = "11-11-2024", type = "string")
    LocalDate startDate,

    @NotNull(message = "Дата окончания действия полиса не может быть пустой")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @Schema(description = "Дата окончания действия полиса", example = "10-11-2025", type = "string")
    LocalDate endDate,

    @Schema(description = "Страховая сумма", example = "30550")
    BigDecimal sumInsured,

    @Schema(description = "Стоимость полиса(цена, за которую страхователь приобретает полис)", example = "200")
    BigDecimal cost,

    @NotBlank(message = "Поле instalment не может быть пустым")
    @Schema(description = "Рассрочка", example = "3 платежа в течение 3х месяцев")
    String instalment
) {

}
