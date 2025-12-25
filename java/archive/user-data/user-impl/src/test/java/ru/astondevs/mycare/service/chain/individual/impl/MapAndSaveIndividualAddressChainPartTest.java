package ru.astondevs.mycare.service.chain.individual.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.address.AddressDto;
import ru.astondevs.mycare.dto.individual.IndividualAddressPhoneDto;
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;
import ru.astondevs.mycare.enums.GenderType;
import ru.astondevs.mycare.mapper.address.AddressChainIndividualMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.chain.dto.IndividualProcessDto;

/**
 * Модульные тесты для {@linkplain MapAndSaveIndividualAddressChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class MapAndSaveIndividualAddressChainPartTest {

    private static final int ONCE = 1;

    @Mock
    private AddressChainIndividualMapper mapper;

    @Mock
    private AddressRepository repository;

    @InjectMocks
    private MapAndSaveIndividualAddressChainPart chainPart;

    private AddressDto addressDto;
    private Address address;
    private Individual individual;
    private IndividualProcessDto previousData;

    @BeforeEach
    public void setUp() {
        addressDto = new AddressDto();
        address = new Address();
        individual = new Individual();

        IndividualAddressPhoneDto individualAddressPhoneDto = new IndividualAddressPhoneDto(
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
            addressDto,
            new PhoneToCreateDto()
        );

        previousData = new IndividualProcessDto();
        previousData.setIndividualAddressPhoneDto(individualAddressPhoneDto);
        previousData.setIndividual(individual);
    }

    /**
     * Проверяет процесс маппинга и сохранения адреса для {@link Individual физ.лица}
     * <p>
     * Этот тест выполняет следующие шаги:
     * <ul>
     *   <li>Создает объект {@link AddressDto}</li>
     *   <li>Создает объект {@link Address}</li>
     *   <li>Создает объект {@link Individual}</li>
     *   <li>Создает объект {@link IndividualAddressPhoneDto} с различными параметрами, включая {@link AddressDto}</li>
     *   <li>Создает объект {@link IndividualProcessDto} и устанавливает в него
     *   {@link IndividualAddressPhoneDto} и {@link Individual}</li>
     *   <li>Вызывает метод {@link MapAndSaveIndividualAddressChainPart#process(IndividualProcessDto)}
     *   и проверяет результат</li>
     *   <li>Проверяет, что методы маппера и репозитория были вызваны один раз с ожидаемыми параметрами</li>
     * </ul>
     */
    @Test
    public void testProcess() {
        when(mapper.mapToEntityWithIndividual(addressDto, individual)).thenReturn(address);
        when(repository.save(address)).thenReturn(address);

        IndividualProcessDto result = chainPart.process(previousData);

        assertEquals(address, result.getAddress());

        verify(mapper, times(ONCE)).mapToEntityWithIndividual(addressDto, individual);
        verify(repository, times(ONCE)).save(address);
    }
}
