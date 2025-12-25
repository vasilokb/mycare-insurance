package ru.astondevs.mycare.service.chain.company.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.address.AddressCreateDto;
import ru.astondevs.mycare.mapper.address.AddressChainCompanyMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.chain.company.CompanyChainPart;
import ru.astondevs.mycare.service.chain.dto.CompanyProcessDto;

/**
 * Четвертая часть {@linkplain CompanyChainPart цепочки} процессов
 *
 * @author Egor Chagorov
 */
@Component
@Slf4j
@Order(4)
@RequiredArgsConstructor
public class MapAndSaveAddressChainPart implements CompanyChainPart {

    private final AddressChainCompanyMapper mapper;
    private final AddressRepository repository;

    /**
     * Метод для обработки данных компании и сохранения адреса
     *
     * @param previous DTO, содержащий данные компании для обработки
     * @return processDataDto с обновленными данными адреса после сохранения
     */
    @Override
    public CompanyProcessDto process(CompanyProcessDto previous) {
        AddressCreateDto addressDto = previous.getCompanyDto().getAddress();
        Company company = previous.getCompany();

        Address address = mapper.mapToEntityWithCompany(addressDto, company);
        address = repository.save(address);

        previous.setAddress(address);

        return previous;
    }
}
