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
import ru.astondevs.mycare.dto.phone.PhoneCreateDto;
import ru.astondevs.mycare.mapper.phone.PhoneCompanyChainMapper;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.Phone;
import ru.astondevs.mycare.repository.PhoneRepository;
import ru.astondevs.mycare.service.chain.dto.CompanyProcessDto;

/**
 * Модульные тесты для {@linkplain MapAndSavePhoneChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class MapAndSavePhoneChainPartTest {

    private static final int ONCE = 1;

    @Mock
    private PhoneCompanyChainMapper mapper;

    @Mock
    private PhoneRepository repository;

    @InjectMocks
    private MapAndSavePhoneChainPart chainPart;

    private PhoneCreateDto phoneDto;
    private Phone phone;
    private Company company;
    private CompanyProcessDto previousData;

    @BeforeEach
    public void setUp() {
        phoneDto = new PhoneCreateDto();
        phone = new Phone();
        company = new Company();
        CompanyDto companyDto = new CompanyDto();
        companyDto.setPhone(phoneDto);
        previousData = new CompanyProcessDto();
        previousData.setCompanyDto(companyDto);
        previousData.setCompany(company);
    }

    /**
     * Проверяет процесс маппинга и сохранения {@link Phone}
     * <p>
     * Этот тест выполняет следующие шаги:
     * <ul>
     *   <li>Создает объект {@link PhoneCreateDto}</li>
     *   <li>Создает объект {@link Phone}</li>
     *   <li>Создает объект {@link Company}</li>
     *   <li>Создает объект {@link CompanyDto} и устанавливает в него {@link PhoneCreateDto}</li>
     *   <li>Создает объект {@link CompanyProcessDto} и устанавливает в него {@link CompanyDto} и {@link Company}</li>
     *   <li>Настраивает моки для методов {@link PhoneCompanyChainMapper#mapToCompanyChainEntity(PhoneCreateDto)}
     *   и {@link PhoneCompanyChainMapper#setAdditionalFields(Phone, Company)}</li>
     *   <li>Вызывает метод {@link MapAndSavePhoneChainPart#process(CompanyProcessDto)}
     *   и проверяет результат</li>
     *   <li>Проверяет, что методы маппера и репозитория были вызваны один раз с ожидаемыми параметрами</li>
     * </ul>
     */
    @Test
    public void testProcess() {
        when(mapper.mapToCompanyChainEntity(phoneDto)).thenReturn(phone);
        when(mapper.setAdditionalFields(phone, company)).thenReturn(phone);
        when(repository.save(phone)).thenReturn(phone);

        CompanyProcessDto result = chainPart.process(previousData);

        assertEquals(phone, result.getPhone());

        verify(mapper, times(ONCE)).mapToCompanyChainEntity(phoneDto);
        verify(mapper, times(ONCE)).setAdditionalFields(phone, company);
        verify(repository, times(ONCE)).save(phone);
    }
}
