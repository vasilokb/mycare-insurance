package ru.astondevs.mycare.service.chain.address.impl.search;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.address.AddressCreateDto;
import ru.astondevs.mycare.mapper.address.AddressMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessForSearchDto;

/**
 * Модульные тесты для {@linkplain MapAddressDtoToEntityForResponseChainPart}
 *
 * @author Pave Zhykhar
 */
@ExtendWith(MockitoExtension.class)
public class MapAddressDtoToEntityForResponseChainPartTest {

    @Mock
    private AddressMapper mapper;

    @InjectMocks
    private MapAddressDtoToEntityForResponseChainPart chainPart;

    private Address address;
    private AddressCreateDto addressCreateDto;
    private AddressCreateProcessForSearchDto previousData;

    @BeforeEach
    public void setUp() {
        address = new Address();
        addressCreateDto = new AddressCreateDto();

        previousData = new AddressCreateProcessForSearchDto();
        previousData.setAddresses(Collections.singletonList(address));

        when(mapper.mapToDto(address)).thenReturn(addressCreateDto);
    }

    /**
     * Проверяет метод на корректное преобразование списка {@link Address} в список {@link AddressCreateDto}.
     * Осуществляет проверку на ожидаемый список {@link AddressCreateDto}.
     */
    @Test
    public void testProcess() {
        AddressCreateProcessForSearchDto result = chainPart.process(previousData);

        verify(mapper).mapToDto(address);
        assertEquals(Collections.singletonList(addressCreateDto), result.getAddressDto());
    }
}
