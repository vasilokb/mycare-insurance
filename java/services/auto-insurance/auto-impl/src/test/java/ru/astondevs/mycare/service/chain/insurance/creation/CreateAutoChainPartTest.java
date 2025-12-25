package ru.astondevs.mycare.service.chain.insurance.creation;

import static org.junit.jupiter.api.Assertions.assertSame;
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
import ru.astondevs.mycare.mapper.AutoMapper;
import ru.astondevs.mycare.model.entity.Auto;
import ru.astondevs.mycare.repository.AutoRepository;
import ru.astondevs.mycare.service.chain.insurance.creation.dto.AutoInsuranceCreatedProcessDto;
import ru.astondevs.mycare.service.chain.insurance.creation.impl.CreateAutoChainPart;

@ExtendWith(MockitoExtension.class)
class CreateAutoChainPartTest {

    @Mock
    private AutoRepository repository;

    @Mock
    private AutoMapper mapper;

    @InjectMocks
    private CreateAutoChainPart chainPart;

    private AutoInsuranceCreatedProcessDto autoInsuranceCreatedProcessDto;
    private AutoInsuranceCreateRequest createRequest;
    private Auto autoEntity;

    @BeforeEach
    void setUp() {
        // Arrange
        createRequest = new AutoInsuranceCreateRequest(); // Можно заменить на mock, если нужно
        autoInsuranceCreatedProcessDto = AutoInsuranceCreatedProcessDto.builder()
            .autoInsuranceCreateRequest(createRequest)
            .build();
        autoEntity = new Auto();
    }

    @Test
    @DisplayName("Должен преобразовать объект авто, сохранить его в репозитории и вернуть обновлённый DTO")
    void process_mapsAutoSavesAndReturnsUpdatedDto() {
        // Arrange
        when(mapper.mapToEntity(createRequest.getAuto())).thenReturn(autoEntity);

        // Act
        AutoInsuranceCreatedProcessDto result = chainPart.process(autoInsuranceCreatedProcessDto);

        // Assert
        verify(mapper).mapToEntity(createRequest.getAuto());
        verify(repository).save(autoEntity);

        assertSame(autoEntity, result.getAuto(), "Auto в DTO должен быть сохранённым объектом");
        assertSame(autoInsuranceCreatedProcessDto, result, "Метод должен вернуть тот же DTO, что был передан");
    }
}
