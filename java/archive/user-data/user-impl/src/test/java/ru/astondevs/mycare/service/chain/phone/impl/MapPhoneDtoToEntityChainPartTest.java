package ru.astondevs.mycare.service.chain.phone.impl;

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
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;
import ru.astondevs.mycare.mapper.phone.PhoneMapper;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.Phone;
import ru.astondevs.mycare.service.chain.dto.PhoneProcessDto;

/**
 * Модульные тесты для {@linkplain MapPhoneDtoToEntityChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class MapPhoneDtoToEntityChainPartTest {

    private static final int ONCE = 1;

    @Mock
    private PhoneMapper mapper;

    @InjectMocks
    private MapPhoneDtoToEntityChainPart chainPart;

    private PhoneToCreateDto phoneToCreateDto;
    private Individual individual;
    private Phone phone;
    private PhoneProcessDto previousData;

    @BeforeEach
    public void setUp() {
        phoneToCreateDto = new PhoneToCreateDto();
        individual = new Individual();
        phone = new Phone();
        previousData = new PhoneProcessDto();
        previousData.setPhoneToCreateDto(phoneToCreateDto);
        previousData.setIndividual(individual);
    }

    /**
     * Проверяет маппинг {@link PhoneToCreateDto} в {@link Phone}
     * <p>
     * Этот тест выполняет следующие шаги:
     * <ul>
     *   <li>Создает объект {@link PhoneToCreateDto}</li>
     *   <li>Создает объект {@link Individual}</li>
     *   <li>Создает объект {@link Phone}</li>
     *   <li>Создает объект {@link PhoneProcessDto} и устанавливает в него PhoneToCreateDto и Individual</li>
     *   <li>Настраивает моки для метода {@link PhoneMapper#mapToEntity(PhoneToCreateDto)}</li>
     *   <li>Вызывает метод {@link MapPhoneDtoToEntityChainPart#process(PhoneProcessDto)}
     *   и проверяет результат</li>
     *   <li>Проверяет, что метод маппера был вызван один раз с ожидаемым параметром</li>
     * </ul>
     */
    @Test
    public void testProcess() {
        when(mapper.mapToEntity(phoneToCreateDto)).thenReturn(phone);

        PhoneProcessDto result = chainPart.process(previousData);

        assertEquals(phone, result.getPhone());
        assertEquals(individual, phone.getIndividual());

        verify(mapper, times(ONCE)).mapToEntity(phoneToCreateDto);
    }
}
