package ru.astondevs.mycare.service.chain.insurance;

import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.service.chain.dto.InsuranceCreateProcessDto;
import ru.astondevs.mycare.service.chain.insurance.impl.create.CreateOptionsChainPart;
import ru.astondevs.mycare.service.chain.insurance.impl.create.CreateTravelInsuranceChainPart;
import ru.astondevs.mycare.service.chain.insurance.impl.create.CreateTravelProgramChainPart;

/**
 * Интерфейс цепочки обработки данных для создания {@linkplain TravelInsurance заявлений на страхование}.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания заявления.
 * </p>
 *
 * @author Nazar Darvesh
 * @see CreateOptionsChainPart - 1 шаг
 * @see CreateTravelProgramChainPart - 2 шаг
 * @see CreateTravelInsuranceChainPart - 3 шаг
 */
public interface InsuranceCreateChainPart {

    /**
     * Обрабатывает данные для создания заявления на текущем шаге цепочки
     *
     * @param previousData Данные, полученные на предыдущем шаге цепочки
     * @return Обновленные данные для следующего шага цепочки
     */
    InsuranceCreateProcessDto process(InsuranceCreateProcessDto previousData);
}
