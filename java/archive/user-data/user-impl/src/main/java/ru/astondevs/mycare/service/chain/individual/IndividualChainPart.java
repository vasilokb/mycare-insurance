package ru.astondevs.mycare.service.chain.individual;

import ru.astondevs.mycare.service.chain.individual.impl.MapAndSaveIndividualChainPart;
import ru.astondevs.mycare.service.chain.individual.impl.MapAndSaveIndividualAddressChainPart;
import ru.astondevs.mycare.service.chain.individual.impl.MapAndSaveIndividualPhoneChainPart;
import ru.astondevs.mycare.service.chain.dto.IndividualProcessDto;

/**
 * Интерфейс, который представляет собой часть цепи обработки физ.лица
 *
 * @author Dmitrii Baltashov
 * @see MapAndSaveIndividualChainPart - 1 шаг
 * @see MapAndSaveIndividualAddressChainPart - 2 шаг
 * @see MapAndSaveIndividualPhoneChainPart - 3 шаг
 */
public interface IndividualChainPart {

    /**
     * Обрабатывает данные физ.лица
     *
     * @param processDataDto объект, содержащий данные физ.лица
     * @return объект, содержащий обработанные данные физ.лица
     */
    IndividualProcessDto process(IndividualProcessDto processDataDto);
}
