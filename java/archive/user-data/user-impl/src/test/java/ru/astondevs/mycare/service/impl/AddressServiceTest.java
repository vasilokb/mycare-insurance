package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.address.AddressAddDto;
import ru.astondevs.mycare.dto.client.ClientAddressCreateDto;
import ru.astondevs.mycare.dto.id.ClientAddressIdDto;
import ru.astondevs.mycare.enums.AddressType;
import ru.astondevs.mycare.repository.AddressRepository;

/**
 * Модульные тесты для {@linkplain AddressService}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class AddressServiceTest {

    @Mock
    private AddressRepository repository;

    @InjectMocks
    private AddressService service;

    private UUID companyId;
    private AddressAddDto addressAddDto;
    private ClientAddressCreateDto clientAddressCreateDto;
    private UUID addressId;

    @BeforeEach
    public void setUp() {
        companyId = UUID.randomUUID();
        addressAddDto = new AddressAddDto(
            AddressType.LEGAL,
            "string",
            "string",
            "string",
            "string",
            "Street",
            "string",
            "string",
            "string"
        );

        clientAddressCreateDto = new ClientAddressCreateDto(
            UUID.randomUUID(),
            AddressType.LEGAL,
            "string",
            "string",
            "string",
            "string",
            "Street",
            "string",
            "string",
            "string"
        );

        addressId = UUID.randomUUID();
    }

    /**
     * Тест для проверки процесса создания адреса
     * <p>
     * Выполняет следующие шаги:
     * <ul>
     *   <li>Создает случайный UUID для companyId</li>
     *   <li>Создает объект {@link AddressAddDto} с тестовыми данными</li>
     *   <li>Настраивает mock-объект {@link AddressRepository} для
     *   выполнения метода createAddress без действий</li>
     *   <li>Вызывает метод {@link AddressService#create(UUID, AddressAddDto)} и проверяет результат</li>
     *   <li>Проверяет, что метод репозитория {@link AddressRepository#createAddress(UUID, AddressAddDto)}
     *   был вызван один раз с ожидаемыми параметрами</li>
     * </ul>
     * </p>
     */
    @Test
    void testCreateAddress() {
        doNothing().when(repository).createAddress(companyId, addressAddDto);

        service.create(companyId, addressAddDto);

        verify(repository).createAddress(companyId, addressAddDto);
    }

    /**
     * Тест для проверки процесса создания адреса для клиента
     * <p>
     * Выполняет следующие шаги:
     * <ul>
     *   <li>Создает объект {@link ClientAddressCreateDto} с тестовыми данными</li>
     *   <li>Создает случайный UUID для addressId</li>
     *   <li>Настраивает mock-объект {@link AddressRepository} для возврата addressId
     *   при вызове метода createAddressForClient</li>
     *   <li>Вызывает метод {@link AddressService#createAddressForClient(ClientAddressCreateDto)}
     *   и проверяет результат</li>
     *   <li>Проверяет, что метод репозитория {@link AddressRepository#createAddressForClient(ClientAddressCreateDto)}
     *   был вызван один раз с ожидаемыми параметрами</li>
     *   <li>Проверяет, что результат выполнения метода createAddressForClient равен ожидаемому addressId</li>
     * </ul>
     * </p>
     */
    @Test
    void testCreateAddressForClient() {
        when(repository.createAddressForClient(clientAddressCreateDto)).thenReturn(addressId);

        ClientAddressIdDto result = service.createAddressForClient(clientAddressCreateDto);

        verify(repository).createAddressForClient(clientAddressCreateDto);
        assertEquals(addressId, result.getClientAddressId());
    }
}
