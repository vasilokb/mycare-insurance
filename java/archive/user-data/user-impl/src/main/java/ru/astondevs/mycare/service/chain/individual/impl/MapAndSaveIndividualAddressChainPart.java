package ru.astondevs.mycare.service.chain.individual.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.address.AddressDto;
import ru.astondevs.mycare.mapper.address.AddressChainIndividualMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.chain.dto.IndividualProcessDto;
import ru.astondevs.mycare.service.chain.individual.IndividualChainPart;

/**
 * Вторая часть {@linkplain IndividualChainPart цепочки} процессов
 *
 * @author Dmitrii Baltashov
 */
@Component
@Slf4j
@Order(2)
@RequiredArgsConstructor
public class MapAndSaveIndividualAddressChainPart implements IndividualChainPart {

    private final AddressChainIndividualMapper mapper;
    private final AddressRepository repository;

    /**
     * Метод для обработки данных физ.лица и сохранения адреса
     *
     * @param previous DTO, содержащий данные физ.лица для обработки
     * @return processDataDto с обновленными данными адреса после сохранения
     */
    @Override
    public IndividualProcessDto process(IndividualProcessDto previous) {
        AddressDto addressDto = previous.getIndividualAddressPhoneDto().getAddress();

        Individual individual = previous.getIndividual();

        Address address = getAddress(addressDto, individual);

        previous.setAddress(address);

        return previous;
    }

    /**
     * Преобразует данные из DTO в сущность Address, устанавливает в неё {@link Individual} и сохраняет её
     *
     * @param addressDto объект AddressDto, содержащий данные для преобразования
     * @param individual объект Individual, который нужно установить в сущность Address
     * @return сохранённый объект Address с установленным объектом Individual
     */
    private Address getAddress(AddressDto addressDto, Individual individual) {
        Address address = mapper.mapToEntityWithIndividual(addressDto, individual);
        address = repository.save(address);

        return address;
    }
}
