package ru.astondevs.mycare.service.chain.address.impl.add;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.address.AddressToCreateDto;
import ru.astondevs.mycare.mapper.address.AddressMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.service.chain.dto.AddressCreateProcessDto;

/**
 * Модульные тесты для {@linkplain MapAddressCreateDtoToEntityChainPart}
 *
 * @author Filipp Stavcev
 */
@ExtendWith(MockitoExtension.class)
public class MapAddressCreateDtoToEntityChainPartTest {

    @Mock
    private AddressMapper mapper;

    @InjectMocks
    private MapAddressCreateDtoToEntityChainPart chainPart;

    private AddressCreateProcessDto processDto;
    private Address address;

    @BeforeEach
    public void setUp() {
        AddressToCreateDto addressToCreateDto = new AddressToCreateDto();
        processDto = new AddressCreateProcessDto();
        processDto.setAddressToCreateDto(addressToCreateDto);
        address = new Address();
    }

    /**
     * Успешное преобразование {@link AddressToCreateDto} в сущность
     */
    @Test
    public void testProcessSuccess() {
        when(mapper.mapToCreateEntity(any(AddressToCreateDto.class))).thenReturn(address);

        AddressCreateProcessDto result = chainPart.process(processDto);

        assertEquals(address, result.getAddress());
    }
}
