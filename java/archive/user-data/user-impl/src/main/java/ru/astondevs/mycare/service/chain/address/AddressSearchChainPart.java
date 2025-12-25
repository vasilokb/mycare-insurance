package ru.astondevs.mycare.service.chain.address;

import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.service.chain.address.impl.search.GetAddressByIndividualIdForResponseChainPart;
import ru.astondevs.mycare.service.chain.address.impl.search.MapAddressDtoToEntityForResponseChainPart;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessForSearchDto;

/**
 * Интерфейс цепочки обработки данных для поиска {@linkplain Address адресов} физ. лица
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания адреса
 * </p>
 *
 * @author Pavel Zhykhar
 * @see GetAddressByIndividualIdForResponseChainPart - 1 шаг
 * @see MapAddressDtoToEntityForResponseChainPart - 2 шаг
 */
public interface AddressSearchChainPart {

    /**
     * Обрабатывает данные для поиска адреса на текущем шаге цепочки
     *
     * @param previousData Данные, полученные на предыдущем шаге цепочки
     * @return Обновленные данные для следующего шага цепочки
     */
    AddressCreateProcessForSearchDto process(AddressCreateProcessForSearchDto previousData);
}

