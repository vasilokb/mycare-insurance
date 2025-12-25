package ru.astondevs.mycare.service.chain.company;

import ru.astondevs.mycare.service.chain.company.impl.MapAndSaveCompanyChainPart;
import ru.astondevs.mycare.service.chain.company.impl.MapAndSavePersonForContactChainPart;
import ru.astondevs.mycare.service.chain.company.impl.MapAndSaveAuthorityChainPart;
import ru.astondevs.mycare.service.chain.company.impl.MapAndSaveAddressChainPart;
import ru.astondevs.mycare.service.chain.company.impl.MapAndSavePhoneChainPart;
import ru.astondevs.mycare.service.chain.dto.CompanyProcessDto;

/**
 * Интерфейс, который представляет собой часть цепи обработки компании
 *
 * @author Egor Chagorov
 * @see MapAndSaveCompanyChainPart - 1 шаг
 * @see MapAndSavePersonForContactChainPart - 2 шаг
 * @see MapAndSaveAuthorityChainPart - 3 шаг
 * @see MapAndSaveAddressChainPart - 4 шаг
 * @see MapAndSavePhoneChainPart - 5 шаг
 */
public interface CompanyChainPart {

    /**
     * Обрабатывает данные компании
     *
     * @param processDataDto объект, содержащий данные компании
     * @return объект, содержащий обработанные данные компании
     */
    CompanyProcessDto process(CompanyProcessDto processDataDto);
}
