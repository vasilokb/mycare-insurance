package ru.astondevs.mycare.service;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.request.AgreementRenewingRequestDto;
import ru.astondevs.mycare.dto.response.AgreementCreationResponseDto;
import ru.astondevs.mycare.dto.response.AutoAgreementInfoResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceCreationResponseDto;
import ru.astondevs.mycare.exception.AgreementNotFoundException;
import ru.astondevs.mycare.mapper.AutoAgreementMapper;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.model.entity.AutoInsurance;
import ru.astondevs.mycare.model.enums.PaymentFrequency;
import ru.astondevs.mycare.repository.AutoAgreementRepository;
import ru.astondevs.mycare.service.chain.agreement.creation.AgreementCreateChainPart;
import ru.astondevs.mycare.service.chain.agreement.creation.dto.AutoAgreementCreatedProcessDto;
import ru.astondevs.mycare.service.chain.agreement.renewing.AgreementRenewingChainPart;
import ru.astondevs.mycare.service.chain.agreement.renewing.dto.AgreementRenewingProcessDto;
import ru.astondevs.mycare.service.impl.AutoAgreementServiceImpl;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.dto.response.AutoAgreementInfoResponseDtoUtil;
import ru.astondevs.mycare.util.model.AutoAgreementUtil;

@ExtendWith(MockitoExtension.class)
class AutoAgreementServiceImplTest {

    private static UUID individualId;
    private static List<AutoAgreement> autoAgreements;
    private static List<AutoAgreementInfoResponseDto> agreementsDtoExpected;

    private UUID autoInsuranceId;
    private UUID autoAgreementId;
    private AgreementRenewingRequestDto renewingRequestDto;
    private AutoAgreement agreement;
    private AutoInsurance mockInsurance;

    @Mock
    private AutoAgreementRepository autoAgreementRepository;
    @Mock
    private AutoAgreementMapper autoAgreementMapper;
    @InjectMocks
    private AutoAgreementServiceImpl autoAgreementService;

    @Mock
    private List<AgreementCreateChainPart> createChainParts;
    @Mock
    private List<AgreementRenewingChainPart> renewingChainParts;
    @Mock
    private AgreementCreateChainPart createChainPart1;
    @Mock
    private AgreementRenewingChainPart renewingChainPart1;

    @BeforeEach
    void setUp() {
        // ARRANGE common test data
        individualId = ConstantUtil.INDIVIDUAL_ID;

        autoAgreements = List.of(AutoAgreementUtil.getAgreement(), AutoAgreementUtil.getAgreement());
        agreementsDtoExpected = List.of(
            AutoAgreementInfoResponseDtoUtil.getValid(),
            AutoAgreementInfoResponseDtoUtil.getValid()
        );

        autoInsuranceId = UUID.randomUUID();
        autoAgreementId = UUID.randomUUID();

        agreement = AutoAgreementUtil.getAgreement();
        agreement.setAutoAgreementId(autoAgreementId);

        mockInsurance = new AutoInsurance();
        mockInsurance.setAutoInsuranceId(autoInsuranceId);

        renewingRequestDto = AgreementRenewingRequestDto.builder()
            .cost(new BigDecimal("10000"))
            .startDate(LocalDate.of(2024, 6, 19))
            .endDate(LocalDate.of(2025, 6, 18))
            .paymentFrequency(PaymentFrequency.ONCE_IN_SIX_MONTHS)
            .paymentSum(new BigDecimal("5000"))
            .build();
    }

    private AutoAgreementServiceImpl createService() {
        return new AutoAgreementServiceImpl(
            createChainParts,
            renewingChainParts,
            autoAgreementRepository,
            autoAgreementMapper
        );
    }

    private void mockCreateChainExecution(AutoAgreement agreementToReturn) {
        when(createChainParts.iterator()).thenReturn(List.of(createChainPart1).iterator());
        doAnswer(invocation -> {
            AutoAgreementCreatedProcessDto arg = invocation.getArgument(0);
            arg.setAutoAgreement(agreementToReturn);
            return null;
        }).when(createChainPart1).process(any(AutoAgreementCreatedProcessDto.class));
    }

    private void mockRenewChainExecution(AutoInsurance insuranceToReturn) {
        when(renewingChainParts.iterator()).thenReturn(List.of(renewingChainPart1).iterator());
        doAnswer(invocation -> {
            AgreementRenewingProcessDto arg = invocation.getArgument(0);
            arg.setRenewalInsurance(insuranceToReturn);
            return null;
        }).when(renewingChainPart1).process(any(AgreementRenewingProcessDto.class));
    }

    @Test
    @DisplayName("getAgreementByIndividualId возвращает список DTO, если договоры найдены")
    void getAgreementByIndividualId() {
        // ARRANGE
        when(autoAgreementRepository.findByIndividualId(individualId)).thenReturn(autoAgreements);
        when(autoAgreementMapper.toDtoList(autoAgreements)).thenReturn(agreementsDtoExpected);

        // ACT
        List<AutoAgreementInfoResponseDto> agreementsDtoActual =
            autoAgreementService.getAgreementByIndividualId(individualId);

        // ASSERT
        assertEquals(agreementsDtoExpected, agreementsDtoActual);
        verify(autoAgreementRepository).findByIndividualId(individualId);
        verify(autoAgreementMapper).toDtoList(autoAgreements);
    }

    @Test
    @DisplayName("getAgreementByIndividualId выбрасывает AgreementNotFoundException, если договоры не найдены")
    void getAgreementByIndividualIdNotFound() {
        // ARRANGE
        when(autoAgreementRepository.findByIndividualId(individualId)).thenReturn(Collections.emptyList());

        // ACT & ASSERT
        assertThatThrownBy(() -> autoAgreementService.getAgreementByIndividualId(individualId))
            .isInstanceOf(AgreementNotFoundException.class)
            .hasMessage(MessageFormat.format(ExceptionMessage.AGREEMENT_NOT_FOUND_BY_INDIVIDUAL_ID, individualId));

        verify(autoAgreementRepository).findByIndividualId(individualId);
        verify(autoAgreementMapper, never()).toDtoList(any());
    }

    @Test
    @DisplayName("create() возвращает корректный DTO при успешном создании договора")
    void createShouldReturnCorrectResponse() {
        // ARRANGE
        mockCreateChainExecution(agreement);
        autoAgreementService = createService();

        // ACT
        AgreementCreationResponseDto response = autoAgreementService.create(autoInsuranceId);

        // ASSERT
        assertNotNull(response);
        assertEquals(autoAgreementId, response.autoAgreementId());
        verify(createChainPart1).process(any(AutoAgreementCreatedProcessDto.class));
    }

    @Test
    @DisplayName("renew() возвращает корректный DTO при успешном продлении договора")
    void renewShouldReturnCorrectResponse() {
        // ARRANGE
        mockRenewChainExecution(mockInsurance);
        autoAgreementService = createService();

        // ACT
        InsuranceCreationResponseDto response = autoAgreementService.renew(autoAgreementId, renewingRequestDto);

        // ASSERT
        assertNotNull(response);
        assertEquals(autoInsuranceId, response.autoInsuranceId());
        verify(renewingChainPart1).process(any(AgreementRenewingProcessDto.class));
    }
}
