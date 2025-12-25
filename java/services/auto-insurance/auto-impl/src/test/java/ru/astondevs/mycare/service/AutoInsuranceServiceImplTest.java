package ru.astondevs.mycare.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.text.MessageFormat;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.request.AutoInsuranceCreateRequest;
import ru.astondevs.mycare.dto.response.InsuranceByIndividualIdResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceCreationResponseDto;
import ru.astondevs.mycare.exception.InsuranceNotFoundException;
import ru.astondevs.mycare.mapper.AutoInsuranceMapper;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.repository.AutoInsuranceRepository;
import ru.astondevs.mycare.service.chain.insurance.creation.InsuranceCreateChainPart;
import ru.astondevs.mycare.service.chain.insurance.creation.dto.AutoInsuranceCreatedProcessDto;
import ru.astondevs.mycare.service.impl.AutoInsuranceServiceImpl;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.dto.response.InsuranceByIndividualIdResponseDtoUtil;
import ru.astondevs.mycare.util.model.AutoInsuranceUtil;

@ExtendWith(MockitoExtension.class)
class AutoInsuranceServiceImplTest {

    @Mock
    private AutoInsuranceRepository insuranceRepository;
    @Mock
    private AutoInsuranceMapper insuranceMapper;
    @Mock
    private InsuranceCreateChainPart chainPart1;
    @Mock
    private InsuranceCreateChainPart chainPart2;

    @InjectMocks
    private AutoInsuranceServiceImpl insuranceService;

    private static UUID individualId;
    private static List<AutoInsurance> autoInsuranceToGetting;
    private static List<InsuranceByIndividualIdResponseDto> autoInsuranceGot;

    private AutoInsuranceCreateRequest request;
    private AutoInsurance autoInsurance;

    @BeforeAll
    static void initStatic() {
        individualId = ConstantUtil.INDIVIDUAL_ID;
        autoInsuranceToGetting = List.of(AutoInsuranceUtil.getAutoInsuranceWithoutIndividualId());
        autoInsuranceGot = InsuranceByIndividualIdResponseDtoUtil.getValidList();
    }

    @BeforeEach
    void init() {
        request = mock(AutoInsuranceCreateRequest.class);
        autoInsurance = AutoInsuranceUtil.getAutoInsurance();
        insuranceService = new AutoInsuranceServiceImpl(
            List.of(chainPart1, chainPart2), insuranceRepository, insuranceMapper
        );
    }

    private void mockInsuranceByIndividualIdExists() {
        when(insuranceRepository.findInsuranceByIndividualId(individualId))
            .thenReturn(autoInsuranceToGetting);
        when(insuranceMapper.toIndividualIdResponse(autoInsuranceToGetting))
            .thenReturn(autoInsuranceGot);
    }

    private void mockInsuranceByIndividualIdNotExists() {
        when(insuranceRepository.findInsuranceByIndividualId(individualId))
            .thenReturn(Collections.emptyList());
    }

    private void mockChainPart1SetsInsurance() {
        doAnswer(invocation -> {
            AutoInsuranceCreatedProcessDto dto = invocation.getArgument(0);
            dto.setAutoInsurance(autoInsurance);
            return null;
        }).when(chainPart1).process(any(AutoInsuranceCreatedProcessDto.class));
    }

    @Test
    @DisplayName("Возвращает список страховок по individualId, если они найдены")
    void shouldReturnInsuranceListWhenExists() {
        // Arrange
        mockInsuranceByIndividualIdExists();

        // Act
        List<InsuranceByIndividualIdResponseDto> result =
            insuranceService.getInsuranceByIndividualId(individualId);

        // Assert
        assertEquals(autoInsuranceGot, result);
        verify(insuranceRepository).findInsuranceByIndividualId(individualId);
    }

    @Test
    @DisplayName("Бросает InsuranceNotFoundException, если страховки по individualId не найдены")
    void shouldThrowNotFoundWhenInsuranceNotExists() {
        // Arrange
        mockInsuranceByIndividualIdNotExists();

        // Act & Assert
        InsuranceNotFoundException ex = assertThrows(
            InsuranceNotFoundException.class,
            () -> insuranceService.getInsuranceByIndividualId(individualId)
        );

        assertEquals(
            MessageFormat.format(ExceptionMessage.INSURANCE_NOT_FOUND_BY_INDIVIDUAL_ID, individualId),
            ex.getMessage()
        );
        verify(insuranceRepository).findInsuranceByIndividualId(individualId);
    }

    @Test
    @DisplayName("Создание страховки проходит через все chainPart и возвращает response")
    void shouldCreateInsuranceThroughChainAndReturnResponse() {
        // Arrange
        mockChainPart1SetsInsurance();

        // Act
        InsuranceCreationResponseDto response = insuranceService.create(request);

        // Assert
        assertEquals(autoInsurance.getAutoInsuranceId(), response.autoInsuranceId());
        verify(chainPart1).process(any(AutoInsuranceCreatedProcessDto.class));
        verify(chainPart2).process(any());
    }


}
