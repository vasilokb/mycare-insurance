package ru.astondevs.mycare.service.chain.company.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.company.CompanyDto;
import ru.astondevs.mycare.dto.authority.AuthorityCreateDto;
import ru.astondevs.mycare.mapper.authority.AuthorityChainMapper;
import ru.astondevs.mycare.model.entity.Authority;
import ru.astondevs.mycare.model.entity.PersonForContact;
import ru.astondevs.mycare.repository.AuthorityRepository;
import ru.astondevs.mycare.service.chain.dto.CompanyProcessDto;

/**
 * Модульные тесты для {@linkplain MapAndSaveAuthorityChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
class MapAndSaveAuthorityChainPartTest {

    private static final int ONCE = 1;

    @Mock
    private AuthorityChainMapper mapper;

    @Mock
    private AuthorityRepository repository;

    @InjectMocks
    private MapAndSaveAuthorityChainPart chainPart;

    private AuthorityCreateDto authorityDto;
    private PersonForContact personForContact;
    private Authority authority;
    private CompanyProcessDto previousData;

    @BeforeEach
    public void setUp() {
        authorityDto = new AuthorityCreateDto();
        authorityDto.setStartDate(LocalDate.MIN);
        authorityDto.setExpirationDate(LocalDate.MAX);
        personForContact = new PersonForContact();
        authority = new Authority();
        CompanyDto companyDto = new CompanyDto();
        companyDto.setAuthority(authorityDto);
        previousData = new CompanyProcessDto();
        previousData.setCompanyDto(companyDto);
        previousData.setPersonForContact(personForContact);
    }

    /**
     * Тест для проверки процесса маппинга и сохранения {@link Authority}
     * <p>
     * Этот тест выполняет следующие шаги:
     * <ul>
     *   <li>Создает объект {@link AuthorityCreateDto} и устанавливает даты начала и окончания полномочий</li>
     *   <li>Создает объект {@link PersonForContact} и {@link Authority}</li>
     *   <li>Создает объект {@link CompanyDto} и устанавливает в него {@link AuthorityCreateDto}.</li>
     *   <li>Создает объект {@link CompanyProcessDto} и устанавливает в него {@link CompanyDto} и {@link PersonForContact}</li>
     *   <li>Настраивает моки для методов {@link AuthorityChainMapper#mapToChainEntity(AuthorityCreateDto)}
     *   и {@link AuthorityChainMapper#setAdditionalFields(Authority, PersonForContact, LocalDate, LocalDate)}</li>
     *   <li>Вызывает метод {@link MapAndSaveAuthorityChainPart#process(CompanyProcessDto)} и проверяет результат</li>
     *   <li>Проверяет, что методы маппера и репозитория были вызваны один раз с ожидаемыми параметрами</li>
     * </ul>
     */
    @Test
    public void testProcess() {
        when(mapper.mapToChainEntity(authorityDto)).thenReturn(authority);
        when(mapper.setAdditionalFields(authority, personForContact, authorityDto.getStartDate(),
            authorityDto.getExpirationDate())).thenReturn(authority);
        when(repository.save(authority)).thenReturn(authority);

        CompanyProcessDto result = chainPart.process(previousData);

        assertEquals(authority, result.getAuthority());

        verify(mapper, times(ONCE)).mapToChainEntity(authorityDto);
        verify(mapper, times(ONCE)).setAdditionalFields(authority, personForContact,
            authorityDto.getStartDate(), authorityDto.getExpirationDate());
        verify(repository, times(ONCE)).save(authority);
    }
}
