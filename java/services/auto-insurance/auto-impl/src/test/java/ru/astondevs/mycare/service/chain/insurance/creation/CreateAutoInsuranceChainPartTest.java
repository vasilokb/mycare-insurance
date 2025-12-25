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
import ru.astondevs.mycare.dto.request.AutoInsuranceToCreateDto;
import ru.astondevs.mycare.mapper.AutoInsuranceMapper;
import ru.astondevs.mycare.model.entity.Auto;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.model.entity.AutoProgram;
import ru.astondevs.mycare.repository.AutoInsuranceRepository;
import ru.astondevs.mycare.service.chain.insurance.creation.dto.AutoInsuranceCreatedProcessDto;
import ru.astondevs.mycare.service.chain.insurance.creation.impl.CreateAutoInsuranceChainPart;

@ExtendWith(MockitoExtension.class)
class CreateAutoInsuranceChainPartTest {

    @Mock
    private AutoInsuranceRepository repository;

    @Mock
    private AutoInsuranceMapper mapper;

    @InjectMocks
    private CreateAutoInsuranceChainPart chainPart;

    private Auto auto;
    private AutoProgram autoProgram;
    private AutoInsuranceToCreateDto autoInsuranceFromRequest;
    private AutoInsurance mappedAutoInsurance;
    private AutoInsuranceCreatedProcessDto autoInsuranceCreatedProcessDto;

    @BeforeEach
    void setUp() {
        // Arrange: подготовка мока Auto, AutoProgram и DTO
        auto = mock(Auto.class);
        autoProgram = mock(AutoProgram.class);
        AutoInsuranceCreateRequest createRequest = mock(AutoInsuranceCreateRequest.class);
        autoInsuranceFromRequest = mock(AutoInsuranceToCreateDto.class);
        mappedAutoInsurance = mock(AutoInsurance.class);

        when(createRequest.getAutoInsurance()).thenReturn(autoInsuranceFromRequest);

        autoInsuranceCreatedProcessDto = AutoInsuranceCreatedProcessDto.builder()
            .auto(auto)
            .autoProgram(autoProgram)
            .autoInsuranceCreateRequest(createRequest)
            .build();

        when(mapper.mapToEntity(auto, autoProgram, autoInsuranceFromRequest))
            .thenReturn(mappedAutoInsurance);
        when(repository.save(mappedAutoInsurance)).thenReturn(mappedAutoInsurance);
    }

    @Test
    @DisplayName("Должен преобразовать AutoInsurance, сохранить его в репозитории и вернуть обновлённый DTO")
    void process_shouldMapAndSaveAutoInsuranceAndReturnUpdatedDto() {
        // Act
        AutoInsuranceCreatedProcessDto result = chainPart.process(autoInsuranceCreatedProcessDto);

        // Assert
        verify(mapper).mapToEntity(auto, autoProgram, autoInsuranceFromRequest);
        verify(repository).save(mappedAutoInsurance);

        assertSame(mappedAutoInsurance, result.getAutoInsurance(),
            "AutoInsurance в DTO должен быть сохранённым объектом");
        assertSame(autoInsuranceCreatedProcessDto, result,
            "Метод должен вернуть тот же DTO, что был передан");
    }
}
