package ru.astondevs.mycare.service.chain.company.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.company.CompanyDto;
import ru.astondevs.mycare.dto.address.AddressCreateDto;
import ru.astondevs.mycare.mapper.address.AddressChainCompanyMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.chain.dto.CompanyProcessDto;

/**
 * Модульные тесты для {@linkplain MapAndSaveAddressChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class MapAndSaveAddressChainPartTest {

    private static final int ONCE = 1;

    @Mock
    private AddressChainCompanyMapper mapper;

    @Mock
    private AddressRepository repository;

    @InjectMocks
    private MapAndSaveAddressChainPart chainPart;

    private AddressCreateDto addressDto;
    private Company company;
    private Address address;
    private CompanyProcessDto previousData;

    @BeforeEach
    public void setUp() {
        addressDto = new AddressCreateDto();
        company = new Company();
        address = new Address();
        CompanyDto companyDto = new CompanyDto();
        previousData = new CompanyProcessDto();
        previousData.setCompanyDto(companyDto);
        previousData.getCompanyDto().setAddress(addressDto);
        previousData.setCompany(company);
    }

    /**
     * Проверяет процесс маппинга и сохранения {@link Address адреса}
     * <p>
     * Этот тест выполняет следующие шаги:
     * <ul>
     *   <li>Создает объект {@link AddressCreateDto}</li>
     *   <li>Создает объект {@link Company}</li>
     *   <li>Создает объект {@link Address}</li>
     *   <li>Создает объект {@link CompanyDto}</li>
     *   <li>Создает объект {@link CompanyProcessDto} и устанавливает в него {@link CompanyDto}
     *   и {@link AddressCreateDto}</li>
     *   <li>Вызывает метод {@link MapAndSaveAddressChainPart#process(CompanyProcessDto)}
     *   и проверяет результат</li>
     *   <li>Проверяет, что методы маппера и репозитория были вызваны один раз с ожидаемыми параметрами</li>
     * </ul>
     */
    @Test
    public void testProcess() {
        when(mapper.mapToEntityWithCompany(addressDto, company)).thenReturn(address);
        when(repository.save(address)).thenReturn(address);

        CompanyProcessDto result = chainPart.process(previousData);

        assertEquals(address, result.getAddress());

        verify(mapper, times(ONCE)).mapToEntityWithCompany(addressDto, company);
        verify(repository, times(ONCE)).save(address);
    }
}
