package ru.astondevs.mycare.service.chain.individual.impl;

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
import ru.astondevs.mycare.dto.individual.IndividualAddressPhoneDto;
import ru.astondevs.mycare.enums.GenderType;
import ru.astondevs.mycare.mapper.individual.IndividualMapper;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.IndividualRepository;
import ru.astondevs.mycare.service.chain.dto.IndividualProcessDto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Модульные тесты для {@linkplain MapAndSaveIndividualChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class MapAndSaveIndividualChainPartTest {

    private static final int ONCE = 1;

    @Mock
    private IndividualMapper mapper;

    @Mock
    private IndividualRepository repository;

    @InjectMocks
    private MapAndSaveIndividualChainPart chainPart;

    private IndividualAddressPhoneDto individualAddressPhoneDto;
    private Individual individual;
    private IndividualProcessDto previousData;

    @BeforeEach
    public void setUp() {
        individualAddressPhoneDto = new IndividualAddressPhoneDto(
            UUID.randomUUID(),
            "string",
            "string",
            "string",
            LocalDate.of(1990, 1, 1),
            GenderType.MALE,
            "string",
            "string",
            "string",
            "string",
            LocalDate.of(2010, 1, 1),
            LocalDate.of(2020, 1, 1),
            LocalDateTime.now(),
            true,
            null,
            null
        );

        individual = new Individual();
        previousData = new IndividualProcessDto();
        previousData.setIndividualAddressPhoneDto(individualAddressPhoneDto);
    }

    /**
     * Тест для проверки процесса маппинга и сохранения {@link Individual физ.лица}
     * <p>
     * Этот тест выполняет следующие шаги:
     * <ul>
     *   <li>Создает объект {@link IndividualAddressPhoneDto} с различными параметрами</li>
     *   <li>Создает объект {@link Individual}</li>
     *   <li>Создает объект {@link IndividualProcessDto} и устанавливает в него {@link IndividualAddressPhoneDto}</li>
     *   <li>Вызывает метод {@link MapAndSaveIndividualChainPart#process(IndividualProcessDto)}
     *   и проверяет результат</li>
     *   <li>Проверяет, что методы маппера и репозитория были вызваны один раз с ожидаемыми параметрами</li>
     * </ul>
     */
    @Test
    public void testProcess() {
        when(mapper.mapToEntity(individualAddressPhoneDto)).thenReturn(individual);
        when(repository.save(individual)).thenReturn(individual);

        IndividualProcessDto result = chainPart.process(previousData);

        assertEquals(individual, result.getIndividual());

        verify(mapper, times(ONCE)).mapToEntity(individualAddressPhoneDto);
        verify(repository, times(ONCE)).save(individual);
    }
}
