package ru.astondevs.mycare.service.chain.address;

import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.service.chain.address.impl.add.GetIndividualForAddressCreateChainPart;
import ru.astondevs.mycare.service.chain.address.impl.add.MapAddressCreateDtoToEntityChainPart;
import ru.astondevs.mycare.service.chain.address.impl.add.SaveAddressCreateEntityChainPart;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessDto;

/**
 * Интерфейс цепочки обработки данных для создания {@linkplain Address адресов}.
 * <p>
 * Этот интерфейс определяет метод для обработки данных на каждом шаге цепочки создания адреса.
 * </p>
 *
 * @author Filipp Stavcev
 * @see GetIndividualForAddressCreateChainPart - 1 шаг
 * @see MapAddressCreateDtoToEntityChainPart - 2 шаг
 * @see SaveAddressCreateEntityChainPart - 3 шаг
 */
public interface AddressCreateChainPart {

    /**
     * Обрабатывает данные для создания адреса на текущем шаге цепочки
     *
     * @param previousData Данные, полученные на предыдущем шаге цепочки
     * @return Обновленные данные для следующего шага цепочки
     */
    AddressCreateProcessDto process(AddressCreateProcessDto previousData);
}
