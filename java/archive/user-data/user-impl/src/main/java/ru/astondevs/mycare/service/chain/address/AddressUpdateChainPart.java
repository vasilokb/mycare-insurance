package ru.astondevs.mycare.service.chain.address;

import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.service.chain.address.impl.update.GetIndividualForAddressUpdateChainPart;
import ru.astondevs.mycare.service.chain.address.impl.update.MapAddressDtoToEntityUpdateChainPart;
import ru.astondevs.mycare.service.chain.address.impl.update.SaveAddressEntityUpdateChainPart;
import ru.astondevs.mycare.service.chain.dto.AddressUpdateProcessDto;

/**
 * Интерфейс цепочки обработки данных об {@linkplain Address адресах}
 *
 * @author Filipp Stavcev
 * @see GetIndividualForAddressUpdateChainPart - 1 шаг
 * @see MapAddressDtoToEntityUpdateChainPart - 2 шаг
 * @see SaveAddressEntityUpdateChainPart - 3 шаг
 */
public interface AddressUpdateChainPart {

    /**
     * Обрабатывает данные на основе предыдущих данных
     *
     * @param previousData Предыдущие данные для обработки
     * @return {@link AddressUpdateProcessDto} с обновленными данными об адресе
     */
    AddressUpdateProcessDto process(AddressUpdateProcessDto previousData);
}
