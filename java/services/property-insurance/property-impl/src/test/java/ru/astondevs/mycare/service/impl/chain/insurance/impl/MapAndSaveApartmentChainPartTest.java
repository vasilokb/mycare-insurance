package ru.astondevs.mycare.service.impl.chain.insurance.impl;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.ApartmentPropertyDto;
import ru.astondevs.mycare.mapper.PropertyMapper;
import ru.astondevs.mycare.model.entity.Property;
import ru.astondevs.mycare.repository.PropertyRepository;
import ru.astondevs.mycare.service.impl.dto.ApartmentInsuranceProcessDto;
import org.junit.jupiter.api.BeforeEach;

/**
 * Модульные тесты для {@linkplain MapAndSaveApartmentChainPart}
 *
 * @author Pavel Zhykhar
 */
@ExtendWith(MockitoExtension.class)
public class MapAndSaveApartmentChainPartTest {

    @Mock
    private PropertyRepository repository;

    @Mock
    private PropertyMapper mapper;

    @InjectMocks
    private MapAndSaveApartmentChainPart chainPart;

    private ApartmentInsuranceProcessDto processDto;
    private Property property;

    @BeforeEach
    public void setUp() {
        processDto = ApartmentInsuranceProcessDto.builder()
            .apartmentParameters(new ApartmentPropertyDto())
            .build();

        property = new Property();
    }

    /**
     * Успешное преобразование и сохранение Property
     */
    @DisplayName("Успешное преобразование и сохранение Property")
    @Test
    public void testProcessSuccess() {
        when(mapper.mapToEntity(any(ApartmentPropertyDto.class))).thenReturn(property);
        when(repository.save(any(Property.class))).thenReturn(property);
        when(mapper.mapToApartmentDto(any(Property.class))).thenReturn(new ApartmentPropertyDto());

        ApartmentInsuranceProcessDto result = chainPart.process(processDto);

        verify(mapper, times(1)).mapToEntity(any(ApartmentPropertyDto.class));
        verify(repository, times(1)).save(property);
        verify(mapper, times(1)).mapToApartmentDto(property);

        assertNotNull(result.getApartmentParameters());
    }
}
