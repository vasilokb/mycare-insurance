package ru.astondevs.mycare.service.chain.address.impl.search;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Collections;
import java.util.UUID;;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessForSearchDto;

/**
 * Модульные тесты для {@linkplain GetAddressByIndividualIdForResponseChainPart}
 *
 * @author Pave Zhykhar
 */
@ExtendWith(MockitoExtension.class)
public class GetAddressByIndividualIdForResponseChainPartTest {

    @Mock
    private AddressRepository repository;

    @InjectMocks
    private GetAddressByIndividualIdForResponseChainPart chainPart;

    private Address address;
    private AddressCreateProcessForSearchDto previousData;
    private List<Address> addresses;
    private UUID individualId;

    @BeforeEach
    public void setUp() {
        individualId = UUID.randomUUID();
        address = new Address();
        addresses = Collections.singletonList(address);

        previousData = new AddressCreateProcessForSearchDto();
        previousData.setIndividualId(individualId);

        when(repository.findAddressByIndividualId(individualId)).thenReturn(addresses);
    }

    /**
     * Проверяет метод на корректное получение адресов по id. физ. лица.
     * Убеждается, что метод {@link AddressRepository#findAddressByIndividualId(UUID)} был вызван с правильным идентификатором
     * и что возвращаемый объект {@link AddressCreateProcessForSearchDto} содержит ожидаемый список адресов физ. лица
     */
    @Test
    public void testProcess() {
        AddressCreateProcessForSearchDto result = chainPart.process(previousData);

        verify(repository).findAddressByIndividualId(individualId);
        assertEquals(addresses, result.getAddresses());
    }
}
