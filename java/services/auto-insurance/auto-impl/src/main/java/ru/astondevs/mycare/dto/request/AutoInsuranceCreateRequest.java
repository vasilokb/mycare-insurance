package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * AuSr 1 - Отправка заявки на оформление страхования авто
 * <p>
 * Этот класс представляет собой запрос, содержащий данные, необходимые для создания заявки на
 * оформление страхования авто. Он включает информацию о заявлении на страхование, характеристиках
 * автомобиля и программе страхования автомобиля
 *
 * @author Victor Vityushov
 */
@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class AutoInsuranceCreateRequest {

    @Schema(description = "Характеристики автомобиля")
    @Valid
    private AutoToCreateDto auto;

    @Schema(description = "Программы страхования автомобиля")
    @Valid
    private AutoProgramToCreateDto autoProgram;

    @Schema(description = "Заявление на страхование")
    @Valid
    private AutoInsuranceToCreateDto autoInsurance;
}
