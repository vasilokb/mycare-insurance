package ru.astondevs.mycare.service.chain.insurance.creation;

import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.service.chain.insurance.creation.dto.AutoInsuranceCreatedProcessDto;
import ru.astondevs.mycare.service.chain.insurance.creation.impl.CreateAutoChainPart;
import ru.astondevs.mycare.service.chain.insurance.creation.impl.CreateAutoInsuranceChainPart;
import ru.astondevs.mycare.service.chain.insurance.creation.impl.CreateAutoProgramChainPart;

/**
 * Интерфейс цепочки обработки данных для создания
 * {@linkplain AutoInsurance заявлений на страхование}.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания заявления.
 * </p>
 *
 * @author Victor Vityushov
 * @see CreateAutoChainPart - 1 шаг
 * @see CreateAutoProgramChainPart - 2 шаг
 * @see CreateAutoInsuranceChainPart - 3 шаг
 */
public interface InsuranceCreateChainPart {

    /**
     * Обрабатывает данные для создания заявления на текущем шаге цепочки
     *
     * @param previousData Данные, полученные на предыдущем шаге цепочки
     * @return Обновленные данные для следующего шага цепочки
     */
    AutoInsuranceCreatedProcessDto process(AutoInsuranceCreatedProcessDto previousData);
}
