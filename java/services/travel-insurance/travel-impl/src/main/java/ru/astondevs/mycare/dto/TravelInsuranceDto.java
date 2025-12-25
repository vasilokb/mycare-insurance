package ru.astondevs.mycare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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
import ru.astondevs.mycare.model.entity.AviationProgram;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.model.enums.Instalment;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

/**
 * DTO для {@linkplain TravelInsurance}
 *
 * @author Nazar Darvesh
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO заявления на страхование")
public class TravelInsuranceDto implements Serializable {

    @NotNull(message = "Поле travelInsuranceId не может быть пустым")
    @Schema(description = "id заявления")
    private UUID travelInsuranceId;

    @NotNull(message = "Поле  individualId не может быть пустым")
    @Schema(description = "id пользователя")
    private UUID individualId;

    @NotNull(message = "Дата подачи заявления не может быть пустой")
    @Schema(description = "Дата и время подачи заявления")
    private LocalDateTime creationDate;

    @NotNull(message = "Поле insuranceStatus не может быть пустым")
    @Schema(description = "Статус заявления на полис")
    private InsuranceStatus insuranceStatus;

    @Schema(description = "Письмо с причинами отказа")
    private String rejectionReport;

    @NotNull(message = "Дата начала действия полиса не может быть пустой")
    @Schema(description = "Дата начала действия полиса")
    private LocalDate startDate;

    @NotNull(message = "Дата окончания действия полиса не может быть пустой")
    @Schema(description = "Дата окончания действия полиса")
    private LocalDate endDate;

    @Schema(description = "Является ли заявление удаленным пользователем.")
    private Boolean isDeleted;

    @Schema(description = "Страховая сумма")
    private BigDecimal sumInsured;

    @Schema(description = "Программа страхования")
    private TravelProgramDto travelProgram;

    @NotNull(message = "Поле cost не может быть пустым")
    @Schema(description = "Стоимость полиса(цена, за которую страхователь приобретает полис)")
    private BigDecimal cost;

    @NotNull(message = "Поле instalment не может быть пустым")
    @Schema(description = "Рассрочка")
    private Instalment instalment;

    @Schema(description = "Программа страхования воздушного судна")
    private AviationProgram aviationProgram;
}
