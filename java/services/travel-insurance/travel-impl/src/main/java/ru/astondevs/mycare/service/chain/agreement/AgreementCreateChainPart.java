package ru.astondevs.mycare.service.chain.agreement;

import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.service.chain.agreement.impl.create.TravelInsuranceChainPart;
import ru.astondevs.mycare.service.chain.agreement.impl.create.SaveAgreementChainPart;
import ru.astondevs.mycare.service.chain.agreement.impl.create.SetAgreementNumberChainPart;
import ru.astondevs.mycare.service.chain.dto.AgreementCreateProcessDto;

/**
 * Интерфейс цепочки обработки данных для создания
 * {@linkplain TravelAgreement договора страхования}.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания договора.
 * </p>
 *
 * @author Nazar Darvesh
 * @see TravelInsuranceChainPart - 1 шаг
 * @see SetAgreementNumberChainPart - 2 шаг
 * @see SaveAgreementChainPart - 3 шаг
 */
public interface AgreementCreateChainPart {

    /**
     * Обрабатывает данные для создания договора на текущем шаге цепочки
     *
     * @param previousData Данные, полученные на предыдущем шаге цепочки
     * @return Обновленные данные для следующего шага цепочки
     */
    AgreementCreateProcessDto process(AgreementCreateProcessDto previousData);
}
