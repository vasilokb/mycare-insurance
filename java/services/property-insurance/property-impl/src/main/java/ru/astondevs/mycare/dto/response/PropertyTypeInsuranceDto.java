package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentFrequency;
import ru.astondevs.mycare.model.enums.PropertyType;
import ru.astondevs.mycare.model.enums.WallMaterial;

/**
 * DTO для заявок на страхование имущества ФЛ при запросе по id пользователя и типу недвижимости.
 *
 * @author Evgeniy Rusakov
 */
@Builder
public record PropertyTypeInsuranceDto(

    @Schema(description = "Страна", example = "Россия")
    String country,

    @Schema(description = "Область", example = "Московская область")
    String region,

    @Schema(description = "Район", example = "Восточный")
    String district,

    @Schema(description = "Город", example = "Москва")
    String city,

    @Schema(description = "Улица", example = "Восточная")
    String street,

    @Schema(description = "Номер дома", example = "100")
    String houseNumber,

    @Schema(description = "Номер корпуса", example = "1")
    String buildNumber,

    @Schema(description = "Номер квартиры", example = "120")
    String apartmentNumber,

    @Schema(description = "Год постройки объекта недвижимости", example = "1980")
    Integer yearBuild,

    @Schema(description = "Материал из которого преимущественно стостоит объект недвижимости", example = "WOODEN")
    WallMaterial wallMaterial,

    @Schema(description = "Тип недвижимости", example = "APARTMENT_PROPERTY")
    PropertyType propertyType,

    @Schema(description = "Стоимость полиса", example = "20000")
    BigDecimal cost,

    @Schema(description = "Дата и время подачи завки", example = "2025-02-21 07:31:49.960808")
    LocalDateTime creationDate,

    @Schema(description = "Дата начала действия полиса", example = "2025-05-15")
    LocalDate startDate,

    @Schema(description = "Дата окончания действия полиса", example = "2025-12-15")
    LocalDate endDate,

    @Schema(description = "Статус заявления на полис", example = "REJECTED")
    InsuranceStatus insuranceStatus,

    @Schema(description = "Страховая сумма", example = "1200000.00")
    BigDecimal sumInsured,

    @Schema(description = "Периодичность платежей по полису", example = "ONCE_IN_MONTH")
    PaymentFrequency paymentFrequency
) {

}