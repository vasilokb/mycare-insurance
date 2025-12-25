package ru.astondevs.mycare.service.chain.agreement.creation;

import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.service.chain.agreement.creation.impl.CreateAgreementNumberChainPart;
import ru.astondevs.mycare.service.chain.agreement.creation.impl.SaveAutoAgreementChainPart;
import ru.astondevs.mycare.service.chain.agreement.creation.impl.SetAutoInsuranceChainPart;
import ru.astondevs.mycare.service.chain.agreement.creation.dto.AutoAgreementCreatedProcessDto;

/**
 * Интерфейс цепочки обработки данных для создания
 * {@linkplain AutoAgreement} договора страхования.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания заявления.
 *
 * @author Victor Vityushov
 * @see SetAutoInsuranceChainPart - 1 шаг
 * @see CreateAgreementNumberChainPart - 2 шаг
 * @see SaveAutoAgreementChainPart - 3 шаг
 */
public interface AgreementCreateChainPart {

    /**
     * Обрабатывает данные для создания договора на текущем шаге цепочки
     *
     * @param previousData Данные, полученные на предыдущем шаге цепочки
     * @return Обновленные данные для следующего шага цепочки
     */
    AutoAgreementCreatedProcessDto process(AutoAgreementCreatedProcessDto previousData);
}
