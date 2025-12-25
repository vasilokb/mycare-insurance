package ru.astondevs.mycare.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import ru.astondevs.mycare.model.entity.Auto;
import ru.astondevs.mycare.model.entity.AutoProgram;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Dto для ответа на запрос о получении списка заявок на создание заявки по id пользователя
 *
 * @author Artyom Karpuk
 */
@Builder
public record InsuranceByIndividualIdResponseDto(

        @Schema(description = "Идентификатор созданного заявления",
                example = "a655e41b-7195-488b-899b-9c3f443876c6")
        UUID autoInsuranceId,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        @Schema(description = "Дата и время подачи заявления", type = "string",
                example = "2025-03-14 15:25:33")
        LocalDateTime creationDate,

        @Schema(description = "Статус заявления на полис", type = "string", example = "PENDING")
        InsuranceStatus insuranceStatus,

        @Schema(description = "Письмо с причинами отказа (приходит от страховой компании," +
                " если insurance_status='REJECTED'")
        String rejectionReport,

        @Schema(description = "Отметка, является ли заявление удаленным пользователем",
                example = "false")
        Boolean isDeleted,

        @Schema(description = "Сумма страхового покрытия", example = "1234567.89")
        BigDecimal sumInsured,

        @Schema(description = "Стоимость полиса (цена, за которую страхователь приобретает полис)",
                example = "12345.67")
        BigDecimal cost,

        @Schema(description = "Тип страхования", example = "OSAGO")
        InsuranceType insuranceType,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        @Schema(description = "Дата начала действия полиса", type = "string", example = "2025-03-15")
        LocalDate startDate,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        @Schema(description = "Дата окончания действия полиса", type = "string", example = "2025-05-14")
        LocalDate endDate,

        @Schema(description = "Периодичность  платежей по полису", example = "ONCE_IN_TWELVE_MONTHS")
        PaymentFrequency paymentFrequency,

        @Schema(description = "Сумма платежа", example = "98765.43")
        BigDecimal paymentSum,

        @Schema(description = "Программы страхования автомобиля")
        AutoProgram autoProgram,

        @Schema(description = "Характеристики автомобиля")
        Auto auto
) {
}
