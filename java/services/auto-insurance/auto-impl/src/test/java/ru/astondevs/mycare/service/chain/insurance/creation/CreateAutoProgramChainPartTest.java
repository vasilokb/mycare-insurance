package ru.astondevs.mycare.service.chain.insurance.creation;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.request.AutoInsuranceCreateRequest;
import ru.astondevs.mycare.dto.request.AutoProgramToCreateDto;
import ru.astondevs.mycare.mapper.AutoProgramMapper;
import ru.astondevs.mycare.model.entity.AutoProgram;
import ru.astondevs.mycare.repository.AutoProgramRepository;
import ru.astondevs.mycare.service.chain.insurance.creation.dto.AutoInsuranceCreatedProcessDto;
import ru.astondevs.mycare.service.chain.insurance.creation.impl.CreateAutoProgramChainPart;

@ExtendWith(MockitoExtension.class)
class CreateAutoProgramChainPartTest {

    @Mock
    private AutoProgramRepository repository;

    @Mock
    private AutoProgramMapper mapper;

    @InjectMocks
    private CreateAutoProgramChainPart chainPart;

    private AutoProgramToCreateDto autoProgramToCreateDto;
    private AutoProgram autoProgramEntity;
    private AutoInsuranceCreatedProcessDto autoInsuranceCreatedProcessDto;

    @BeforeEach
    void setUp() {
        // Arrange
        AutoInsuranceCreateRequest createRequest = mock(AutoInsuranceCreateRequest.class);
        autoProgramToCreateDto = mock(AutoProgramToCreateDto.class);
        autoProgramEntity = new AutoProgram();

        when(createRequest.getAutoProgram()).thenReturn(autoProgramToCreateDto);

        autoInsuranceCreatedProcessDto = AutoInsuranceCreatedProcessDto.builder()
            .autoInsuranceCreateRequest(createRequest)
            .build();

        when(mapper.mapToEntity(autoProgramToCreateDto)).thenReturn(autoProgramEntity);
        when(repository.save(autoProgramEntity)).thenReturn(autoProgramEntity);
    }

    @Test
    @DisplayName("Должен преобразовать AutoProgram, сохранить его и вернуть обновлённый DTO")
    void process_shouldMapAutoProgramSaveAndReturnUpdatedDto() {
        // Act
        AutoInsuranceCreatedProcessDto result = chainPart.process(autoInsuranceCreatedProcessDto);

        // Assert
        verify(mapper).mapToEntity(autoProgramToCreateDto);
        verify(repository).save(autoProgramEntity);

        assertSame(autoProgramEntity, result.getAutoProgram(),
            "AutoProgram в DTO должен быть сохранённым объектом");
        assertSame(autoInsuranceCreatedProcessDto, result,
            "Метод должен вернуть тот же DTO, что был передан");
    }
}
