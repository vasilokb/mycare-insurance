package ru.astondevs.mycare.service.chain.phone.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.service.IndividualService;
import ru.astondevs.mycare.service.chain.dto.PhoneProcessDto;

/**
 * Модульные тесты для {@linkplain GetIndividualForPhoneChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class GetIndividualForPhoneChainPartTest {

    private static final int ONCE = 1;

    @Mock
    private IndividualService service;

    @InjectMocks
    private GetIndividualForPhoneChainPart chainPart;

    private UUID individualId;
    private Individual individual;
    private PhoneProcessDto previousData;

    @BeforeEach
    public void setUp() {
        individualId = UUID.randomUUID();
        individual = new Individual();
        previousData = new PhoneProcessDto();
        previousData.setIndividualID(individualId);
    }

    /**
     * Проверяет процесс получения {@link Individual физ.лица} по id
     * <p>
     * Этот тест выполняет следующие шаги:
     * <ul>
     *   <li>Создает уникальный идентификатор {@link UUID} для индивидуального пользователя</li>
     *   <li>Создает объект {@link Individual}</li>
     *   <li>Создает объект {@link PhoneProcessDto} и устанавливает в него идентификатор индивидуального пользователя</li>
     *   <li>Настраивает моки для метода {@link IndividualService#findById(UUID)}</li>
     *   <li>Вызывает метод {@link GetIndividualForPhoneChainPart#process(PhoneProcessDto)} и проверяет результат</li>
     *   <li>Проверяет, что метод сервиса был вызван один раз с ожидаемым параметром</li>
     * </ul>
     */
    @Test
    public void testProcess() {
        when(service.findById(individualId)).thenReturn(individual);

        PhoneProcessDto result = chainPart.process(previousData);

        assertEquals(individual, result.getIndividual());

        verify(service, times(ONCE)).findById(individualId);
    }
}
