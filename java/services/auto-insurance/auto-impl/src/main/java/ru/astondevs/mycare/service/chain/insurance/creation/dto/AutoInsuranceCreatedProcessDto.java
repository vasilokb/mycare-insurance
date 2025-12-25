package ru.astondevs.mycare.service.chain.insurance.creation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.dto.request.AutoInsuranceCreateRequest;
import ru.astondevs.mycare.model.entity.Auto;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.model.entity.AutoProgram;

/**
 * DTO для AuSr 1 - Отправка заявки на оформление страхования авто, используется в
 * AutoInsuranceServiceImpl
 * <p>
 * Этот класс содержит сущности, которые используются для создания заявления на страхование
 * авто, включая характеристики автомобиля и программы страхования автомобиля
 *
 * @author Victor Vityushov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AutoInsuranceCreatedProcessDto {

    private AutoInsuranceCreateRequest autoInsuranceCreateRequest;

    /**
     * Характеристики автомобиля
     */
    private Auto auto;

    /**
     * Программы страхования автомобиля
     */
    private AutoProgram autoProgram;

    /**
     * Заявление на страхование
     */
    private AutoInsurance autoInsurance;
}
