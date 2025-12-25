package ru.astondevs.mycare.service.chain.company.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.mapper.company.CompanyMapper;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.repository.CompanyRepository;
import ru.astondevs.mycare.service.chain.company.CompanyChainPart;
import ru.astondevs.mycare.service.chain.dto.CompanyProcessDto;

/**
 * Первая часть {@linkplain CompanyChainPart цепочки} процессов
 *
 * @author Egor Chagorov
 */
@Component
@Slf4j
@Order(1)
@RequiredArgsConstructor
public class MapAndSaveCompanyChainPart implements CompanyChainPart {

    private final CompanyMapper mapper;
    private final CompanyRepository repository;

    /**
     * Метод для обработки данных {@link Company} и сохранения их в базе данных
     *
     * @param previous DTO, содержащий данные компании для обработки
     * @return {@link CompanyProcessDto} с обновленными данными компании
     */
    @Override
    public CompanyProcessDto process(CompanyProcessDto previous) {
        Company company = mapper.mapToEntity(previous.getCompanyDto());
        company = repository.save(company);

        previous.setCompany(company);

        return previous;
    }
}
