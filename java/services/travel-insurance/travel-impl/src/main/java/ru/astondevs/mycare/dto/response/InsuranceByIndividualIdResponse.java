package ru.astondevs.mycare.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import ru.astondevs.mycare.model.entity.AviationProgram;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.model.entity.TravelProgram;
import ru.astondevs.mycare.model.enums.Instalment;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

/**
 * DTO для
 * {@linkplain TravelInsurance TrSr 4 - Получение списка заявок на страхование путешествия по id
 * пользователя}
 *
 * @author Nazar Darvesh
 */
public record InsuranceByIndividualIdResponse(

        @Schema(description = "id заявки страхования")
        UUID travelInsuranceId,

        @Schema(description = "Дата и время подачи заявления")
        LocalDateTime creationDate,

        @Schema(description = "Статус заявления на полис")
        InsuranceStatus insuranceStatus,

        @Schema(description = "Письмо с причинами отказа")
        String rejectionReport,

        @Schema(description = "Дата начала действия полиса")
        LocalDate startDate,

        @Schema(description = "Дата окончания действия полиса")
        LocalDate endDate,

        @Schema(description = "Является ли заявление удаленным пользователем.")
        Boolean isDeleted,

        @Schema(description = "Страховая сумма")
        BigDecimal sumInsured,

        @Schema(description = "Стоимость полиса(цена, за которую страхователь приобретает полис)")
        BigDecimal cost,

        @Schema(description = "Рассрочка")
        Instalment instalment,

        @Schema(description = "Программа страхования")
        TravelProgram travelProgram,

        @Schema(description = "Программа страхования воздушного судна")
        AviationProgram aviationProgram
) { }
