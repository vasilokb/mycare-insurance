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
import ru.astondevs.mycare.mapper.company.CompanyMapper;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.repository.CompanyRepository;
import ru.astondevs.mycare.service.chain.dto.CompanyProcessDto;

/**
 * Модульные тесты для {@linkplain MapAndSaveCompanyChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class MapAndSaveCompanyChainPartTest {

    private static final int ONCE = 1;

    @Mock
    private CompanyMapper mapper;

    @Mock
    private CompanyRepository repository;

    @InjectMocks
    private MapAndSaveCompanyChainPart chainPart;

    private CompanyDto companyDto;
    private Company company;
    private CompanyProcessDto previousData;

    @BeforeEach
    public void setUp() {
        companyDto = new CompanyDto();
        company = new Company();
        previousData = new CompanyProcessDto();
        previousData.setCompanyDto(companyDto);
    }

    /**
     * Проверяет процесс маппинга и сохранения {@link Company компании}
     * <p>
     * Этот тест выполняет следующие шаги:
     * <ul>
     *   <li>Создает объект {@link CompanyDto}</li>
     *   <li>Создает объект {@link Company}</li>
     *   <li>Создает объект {@link CompanyProcessDto} и устанавливает в него {@link CompanyDto}</li>
     *   <li>Вызывает метод {@link MapAndSaveCompanyChainPart#process(CompanyProcessDto)}
     *   и проверяет результат</li>
     *   <li>Проверяет, что методы маппера и репозитория были вызваны один раз с ожидаемыми параметрами</li>
     * </ul>
     */
    @Test
    public void testProcess() {
        when(mapper.mapToEntity(companyDto)).thenReturn(company);
        when(repository.save(company)).thenReturn(company);

        CompanyProcessDto result = chainPart.process(previousData);

        assertEquals(company, result.getCompany());

        verify(mapper, times(ONCE)).mapToEntity(companyDto);
        verify(repository, times(ONCE)).save(company);
    }
}
