package ru.astondevs.mycare.service.chain.office.creation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.mapper.OfficeMapper;
import ru.astondevs.mycare.model.entity.Office;
import ru.astondevs.mycare.repository.InfoOfficeRepository;
import ru.astondevs.mycare.service.chain.office.creation.dto.OfficeCreationProcessDto;
import ru.astondevs.mycare.service.chain.office.creation.impl.CreatingOfficeChainPart;
import ru.astondevs.mycare.util.dto.chain.OfficeCreationProcessDtoUtil;
import ru.astondevs.mycare.util.model.OfficeUtil;

/**
 * Юнит-тесты для {@link CreatingOfficeChainPart}.
 *
 */
@ExtendWith(MockitoExtension.class)
class CreatingOfficeChainPartTest {

    @Mock
    private InfoOfficeRepository infoOfficeRepository;

    @Mock
    private OfficeMapper officeMapper;

    @InjectMocks
    private CreatingOfficeChainPart creatingOfficeChainPart;

    private OfficeCreationProcessDto processDto;
    private OfficeCreationProcessDto expectedDto;
    private Office office;

    @BeforeEach
    void setUp() {
        processDto = OfficeCreationProcessDtoUtil.getDtoAfterFirstStep();
        expectedDto = OfficeCreationProcessDtoUtil.getCompleteDto();
        office = OfficeUtil.getOfficeBeforeSaving();
    }

    @Test
    void process_WhenSaveSuccessful_ShouldReturnUpdatedDto() {
        when(officeMapper.mapToEntity(processDto.getRequestDto()))
            .thenReturn(office);
        when(infoOfficeRepository.save(office))
            .thenReturn(OfficeUtil.getOffice());

        OfficeCreationProcessDto resultDto = creatingOfficeChainPart.process(processDto);

        assertEquals(expectedDto.getOffice(), resultDto.getOffice());
        verify(infoOfficeRepository, times(1)).save(office);
    }

    @Test
    void process_WhenSaveFails_ShouldThrowException() {
        when(officeMapper.mapToEntity(processDto.getRequestDto()))
            .thenReturn(office);
        when(infoOfficeRepository.save(office))
            .thenThrow(new RuntimeException("DB error"));

        assertThrows(RuntimeException.class,
            () -> creatingOfficeChainPart.process(processDto));

        verify(infoOfficeRepository, times(1)).save(office);
    }
}
