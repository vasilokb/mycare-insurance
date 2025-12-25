package ru.astondevs.mycare.service.impl.chain.insurance.impl;


import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.UUID;
import ru.astondevs.mycare.dto.AddressDto;
import ru.astondevs.mycare.mapper.AddressMapper;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.repository.AddressRepository;
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto;

/**
 * Модульные тесты для {@linkplain MapAndSaveAddressChainPart}
 *
 * @author Pavel Zhykhar
 */
@ExtendWith(MockitoExtension.class)
public class MapAndSaveAddressChainPartTest {

    @Mock
    private AddressRepository repository;

    @Mock
    private AddressMapper mapper;

    @InjectMocks
    private MapAndSaveAddressChainPart chainPart;

    private ApartmentInsuranceProcessDto processDto;
    private Address address;

    @BeforeEach
    public void setUp() {
        processDto = ApartmentInsuranceProcessDto.builder()
            .individualId(UUID.randomUUID())
            .address(new AddressDto())
            .build();

        address = new Address();
    }

    /**
     * Успешное преобразование и сохранение адреса
     */
    @DisplayName("Успешное преобразование и сохранение адреса")
    @Test
    public void testProcessSuccess() {
        when(mapper.mapToEntity(any(AddressDto.class))).thenReturn(address);
        when(repository.save(any(Address.class))).thenReturn(address);
        when(mapper.mapToDto(any(Address.class))).thenReturn(new AddressDto());

        ApartmentInsuranceProcessDto result = chainPart.process(processDto);

        verify(mapper, times(1)).mapToEntity(any(AddressDto.class));
        verify(repository, times(1)).save(address);
        verify(mapper, times(1)).mapToDto(address);

        assertNotNull(result.getAddress());
    }
}
