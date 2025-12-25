package ru.astondevs.mycare.service.chain.phone.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.model.entity.Phone;
import ru.astondevs.mycare.repository.PhoneRepository;
import ru.astondevs.mycare.service.chain.dto.PhoneProcessDto;

/**
 * Модульные тесты для {@linkplain SavePhoneEntityChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class SavePhoneEntityChainPartTest {

    private static final int ONCE = 1;

    @Mock
    private PhoneRepository repository;

    @InjectMocks
    private SavePhoneEntityChainPart chainPart;

    private Phone phone;
    private PhoneProcessDto previousData;

    @BeforeEach
    public void setUp() {
        phone = new Phone();
        previousData = new PhoneProcessDto();
        previousData.setPhone(phone);
    }

    /**
     * Проверяет процесс сохранения {@link Phone}
     * <p>
     * Этот тест выполняет следующие шаги:
     * <ul>
     *   <li>Создает объект {@link Phone}</li>
     *   <li>Создает объект {@link PhoneProcessDto} и устанавливает в него Phone</li>
     *   <li>Вызывает метод {@link SavePhoneEntityChainPart#process(PhoneProcessDto)}
     *   и проверяет результат</li>
     *   <li>Проверяет, что результат выполнения метода process равен исходным данным</li>
     * </ul>
     * </p>
     */
    @Test
    public void testProcess() {
        PhoneProcessDto result = chainPart.process(previousData);

        verify(repository, times(ONCE)).save(phone);

        assertEquals(previousData, result);
    }
}
