package ru.astondevs.mycare.service.impl.chain.insurance.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
import ru.astondevs.mycare.dto.PropertyInsuranceDto;
import ru.astondevs.mycare.mapper.PropertyInsuranceMapper;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.repository.PropertyInsuranceRepository;
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto;

/**
 * Модульные тесты для {@linkplain MapAndSavePropertyInsuranceChainPart}
 *
 * @author Pavel Zhykhar
 */
@ExtendWith(MockitoExtension.class)
public class MapAndSavePropertyInsuranceChainPartTest {

    @Mock
    private PropertyInsuranceRepository repository;

    @Mock
    private PropertyInsuranceMapper propertyInsuranceMapper;

    @InjectMocks
    private MapAndSavePropertyInsuranceChainPart chainPart;

    private ApartmentInsuranceProcessDto processDto;
    private PropertyInsurance propertyInsurance;

    @BeforeEach
    public void setUp() {
        processDto = ApartmentInsuranceProcessDto.builder()
            .individualId(UUID.randomUUID())
            .propertyInsurance(new PropertyInsuranceDto())
            .build();

        propertyInsurance = new PropertyInsurance();
    }

    @DisplayName("Успешное преобразование и сохранение PropertyInsurance")
    @Test
    public void testProcessSuccess() {
        when(propertyInsuranceMapper.mapToEntity(any(ApartmentInsuranceProcessDto.class)))
            .thenReturn(propertyInsurance);
        when(repository.save(any(PropertyInsurance.class))).thenReturn(propertyInsurance);
        when(propertyInsuranceMapper.mapToDto(any(PropertyInsurance.class)))
            .thenReturn(new PropertyInsuranceDto());

        ApartmentInsuranceProcessDto result = chainPart.process(processDto);

        verify(propertyInsuranceMapper, times(1))
            .mapToEntity(any(ApartmentInsuranceProcessDto.class));
        verify(repository, times(1)).save(propertyInsurance);
        verify(propertyInsuranceMapper, times(1)).mapToDto(propertyInsurance);

        assertNotNull(result.getPropertyInsurance());
        assertEquals(processDto.getIndividualId(), propertyInsurance.getIndividualId());
    }
}
