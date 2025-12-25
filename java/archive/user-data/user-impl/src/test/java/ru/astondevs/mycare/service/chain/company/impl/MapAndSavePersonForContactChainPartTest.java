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
import ru.astondevs.mycare.dto.person.PersonForContactCreateDto;
import ru.astondevs.mycare.mapper.personforcontact.PersonForContactChainMapper;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.PersonForContact;
import ru.astondevs.mycare.repository.PersonForContactRepository;
import ru.astondevs.mycare.service.chain.dto.CompanyProcessDto;

/**
 * Модульные тесты для {@linkplain MapAndSavePersonForContactChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class MapAndSavePersonForContactChainPartTest {

    private static final int ONCE = 1;

    @Mock
    private PersonForContactChainMapper mapper;

    @Mock
    private PersonForContactRepository repository;

    @InjectMocks
    private MapAndSavePersonForContactChainPart chainPart;

    private PersonForContactCreateDto contactDto;
    private PersonForContact personForContact;
    private Company company;
    private CompanyProcessDto previousData;

    @BeforeEach
    public void setUp() {
        contactDto = new PersonForContactCreateDto();
        personForContact = new PersonForContact();
        company = new Company();
        CompanyDto companyDto = new CompanyDto();
        companyDto.setPersonForContact(personForContact);
        previousData = new CompanyProcessDto();
        previousData.setCompanyDto(companyDto);
        previousData.setCompany(company);
    }

    /**
     * Проверяет процесс маппинга и сохранения {@link PersonForContact}
     * <p>
     * Этот тест выполняет следующие шаги:
     * <ul>
     *   <li>Создает объект {@link PersonForContactCreateDto}</li>
     *   <li>Создает объект {@link PersonForContact}</li>
     *   <li>Создает объект {@link Company}</li>
     *   <li>Создает объект {@link CompanyDto} и устанавливает в него {@link PersonForContactCreateDto}</li>
     *   <li>Создает объект {@link CompanyProcessDto} и устанавливает в него {@link CompanyDto} и {@link Company}</li>
     *   <li>Настраивает моки для методов {@link PersonForContactChainMapper#mapToChainEntity(PersonForContact)} и {@link PersonForContactChainMapper#setAdditionalFields(PersonForContact, Company)}</li>
     *   <li>Вызывает метод {@link MapAndSavePersonForContactChainPart#process(CompanyProcessDto)}
     *   и проверяет результат</li>
     *   <li>Проверяет, что методы маппера и репозитория были вызваны один раз с ожидаемыми параметрами</li>
     * </ul>
     */
    @Test
    public void testProcess() {
        when(mapper.mapToChainEntity(personForContact)).thenReturn(personForContact);
        when(mapper.setAdditionalFields(personForContact, company)).thenReturn(personForContact);
        when(repository.save(personForContact)).thenReturn(personForContact);

        CompanyProcessDto result = chainPart.process(previousData);

        assertEquals(personForContact, result.getPersonForContact());

        verify(mapper, times(ONCE)).mapToChainEntity(personForContact);
        verify(mapper, times(ONCE)).setAdditionalFields(personForContact, company);
        verify(repository, times(ONCE)).save(personForContact);
    }
}
