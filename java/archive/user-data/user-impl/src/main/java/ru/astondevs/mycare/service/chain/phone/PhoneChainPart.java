package ru.astondevs.mycare.service.chain.phone;

import ru.astondevs.mycare.service.chain.dto.PhoneProcessDto;
import ru.astondevs.mycare.service.chain.phone.impl.GetIndividualForPhoneChainPart;
import ru.astondevs.mycare.service.chain.phone.impl.MapPhoneDtoToEntityChainPart;
import ru.astondevs.mycare.service.chain.phone.impl.SavePhoneEntityChainPart;

/**
 * Интерфейс цепочки обработки данных о телефонах пользователей
 *
 * @author Filipp Stavcev
 * @see GetIndividualForPhoneChainPart - 1 шаг
 * @see MapPhoneDtoToEntityChainPart - 2 шаг
 * @see SavePhoneEntityChainPart - 3 шаг
 */
public interface PhoneChainPart {

    /**
     * Обрабатывает данные на основе предыдущих данных
     *
     * @param previousData Предыдущие данные для обработки
     * @return PhoneProcessDto с обновленными данными о телефоне
     */
    PhoneProcessDto process(PhoneProcessDto previousData);
}
