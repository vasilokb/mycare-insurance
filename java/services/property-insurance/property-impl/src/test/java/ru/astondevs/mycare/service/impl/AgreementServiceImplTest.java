package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.astondevs.mycare.dto.AgreementDto;
import ru.astondevs.mycare.dto.request.AgreementRequestBody;
import ru.astondevs.mycare.dto.request.ClaimDocumentRequest;
import ru.astondevs.mycare.dto.request.InsuranceClaimReviewRequestDto;
import ru.astondevs.mycare.dto.response.InsuranceClaimReviewResponseDto;
import ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto.PropertyAgreementResponseDto;
import ru.astondevs.mycare.exception.notfound.AgreementNotFoundException;
import ru.astondevs.mycare.exception.notfound.ClaimNotFoundException;
import ru.astondevs.mycare.exception.notfound.PropertyInsuranceNotFoundException;
import ru.astondevs.mycare.mapper.AgreementMapper;
import ru.astondevs.mycare.mapper.ClaimDocumentMapper;
import ru.astondevs.mycare.mapper.InsuranceClaimMapper;
import ru.astondevs.mycare.model.entity.Agreement;
import ru.astondevs.mycare.model.entity.ClaimDocument;
import ru.astondevs.mycare.model.entity.InsuranceClaim;
import ru.astondevs.mycare.model.entity.PropertyInsurance;
import ru.astondevs.mycare.model.enums.PaymentStatus;
import ru.astondevs.mycare.repository.AgreementRepository;
import ru.astondevs.mycare.repository.ClaimDocumentRepository;
import ru.astondevs.mycare.repository.InsuranceClaimRepository;
import ru.astondevs.mycare.repository.PropertyInsuranceRepository;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.InsuranceClaimUtil;
import ru.astondevs.mycare.util.ObjectMapperUtils;

/**
 * Модульные тесты для {@linkplain AgreementServiceImpl}
 *
 * @author Pavel Zhykhar
 */
class AgreementServiceImplTest {

    @Mock
    private AgreementRepository agreementRepository;

    @Mock
    private PropertyInsuranceRepository propertyInsuranceRepository;

    @Mock
    InsuranceClaimRepository insuranceClaimRepository;

    @Mock
    ClaimDocumentRepository claimDocumentRepository;

    @Mock
    private AgreementMapper agreementMapper;

    @InjectMocks
    private AgreementServiceImpl agreementService;

    @InjectMocks
    private InsuranceClaimServiceImpl insuranceClaimService;

    @Mock
    InsuranceClaimMapper insuranceClaimMapper;

    @Mock
    ClaimDocumentMapper claimDocumentMapper;

    private final UUID agreementId = UUID.randomUUID();

    public AgreementServiceImplTest() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Проверяет успешное получение информации о договоре по его ID
     * <p>
     * Настраивает мок-репозиторий и маппер, затем вызывает
     * {@link AgreementServiceImpl#getAgreementById(UUID)} и проверяет, что результат соответствует
     * ожидаемому {@link AgreementDto}
     * </p>
     *
     * @throws AssertionError если результат или вызовы методов не соответствуют ожиданиям
     */
    @Test
    void testGetAgreementById_Success() {
        UUID agreementId = UUID.randomUUID();
        Agreement agreement = new Agreement();
        AgreementDto agreementDto = new AgreementDto();

        when(agreementRepository.findById(agreementId)).thenReturn(Optional.of(agreement));
        when(agreementMapper.mapToDto(agreement)).thenReturn(agreementDto);

        AgreementDto result = agreementService.getAgreementById(agreementId);
        assertEquals(agreementDto, result);

        verify(agreementRepository).findById(agreementId);
        verify(agreementMapper).mapToDto(agreement);
    }

    @Test
    @DisplayName("Если соглашения нет, должно выбрасываться исключение NotFoundException")
    void getAgreementById_ShouldThrowNotFoundException_WhenAgreementDoesNotExist() {
        when(agreementRepository.findById(agreementId)).thenReturn(Optional.empty());

        assertThrows(AgreementNotFoundException.class,
            () -> agreementService.getAgreementById(agreementId));

        verify(agreementRepository).findById(agreementId);
        verifyNoInteractions(agreementMapper);
    }

    @Test
    @DisplayName("Тест проверяет, что соглашение корректно создается, обрабатывается,"
                 + " сохраняется и возвращается в правильном формате (AgreementDto).")
    void testCreateAgreement_Success() {
        UUID insuranceId = UUID.randomUUID();
        AgreementRequestBody requestBody = new AgreementRequestBody();
        requestBody.setPropertyInsuranceId(insuranceId);

        PropertyInsurance propertyInsurance = new PropertyInsurance();
        propertyInsurance.setPropertyInsuranceId(insuranceId);

        Agreement agreement = new Agreement();
        agreement.setPropertyInsuranceId(propertyInsurance);
        agreement.setAgreementNumber("AG12345");
        agreement.setActive(false);
        agreement.setDate(LocalDate.now());
        agreement.setPaymentStatus(PaymentStatus.PENDING);

        Agreement savedAgreement = new Agreement();
        savedAgreement.setAgreementNumber("AG12345");
        savedAgreement.setPropertyInsuranceId(propertyInsurance);
        savedAgreement.setActive(false);
        savedAgreement.setDate(LocalDate.now());
        savedAgreement.setPaymentStatus(PaymentStatus.PENDING);

        AgreementDto expectedDto = new AgreementDto();

        when(propertyInsuranceRepository.findById(insuranceId)).thenReturn(
            Optional.of(propertyInsurance));
        when(agreementRepository.getAgreementNumberByInsuranceId(insuranceId)).thenReturn(
            "AG12345");
        when(agreementRepository.save(any(Agreement.class))).thenReturn(savedAgreement);
        when(agreementMapper.mapToDto(savedAgreement)).thenReturn(expectedDto);

        AgreementDto result = agreementService.createAgreement(requestBody);

        assertNotNull(result);
        assertEquals(expectedDto, result);

        verify(propertyInsuranceRepository).findById(insuranceId);
        verify(agreementRepository).getAgreementNumberByInsuranceId(insuranceId);
        verify(agreementRepository).save(any(Agreement.class));
        verify(propertyInsuranceRepository).save(any(PropertyInsurance.class));
        verify(agreementMapper).mapToDto(savedAgreement);
    }

    @Test
    @DisplayName("Этот тест проверяет сценарий, когда PropertyInsurance"
                 + " (страховой объект) не найден в базе данных")
    void testCreateAgreement_PropertyInsuranceNotFound() {
        UUID insuranceId = UUID.randomUUID();
        AgreementRequestBody requestBody = new AgreementRequestBody();
        requestBody.setPropertyInsuranceId(insuranceId);

        when(propertyInsuranceRepository.findById(insuranceId)).thenReturn(Optional.empty());

        assertThrows(PropertyInsuranceNotFoundException.class,
            () -> agreementService.createAgreement(requestBody));

        verify(propertyInsuranceRepository).findById(insuranceId);
        verifyNoInteractions(agreementRepository);
        verifyNoInteractions(agreementMapper);
    }

    /**
     * Тест на метод {@linkplain AgreementServiceImpl#getPropertyAgreement(UUID individualId)}
     * Возвращает корректный список полисов PropertyAgreementResponseDto
     */

    @Test
    @DisplayName("Возвращает корректный список полисов")
    void testGetPropertyAgreement_WhenAgreementsExist() {
        UUID individualId = UUID.randomUUID();
        Agreement agreement = new Agreement();
        PropertyAgreementResponseDto dto = ObjectMapperUtils
            .getObject("propertyAgreementForIndividualId.json",
                PropertyAgreementResponseDto.class);

        when(agreementRepository.findByPropertyInsuranceId_IndividualId(individualId))
            .thenReturn(List.of(agreement));
        when(agreementMapper.toIndividualIdResponse(agreement)).thenReturn(dto);

        List<PropertyAgreementResponseDto> result = agreementService.getPropertyAgreement(
            individualId);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(dto, result.get(0));

        verify(agreementRepository).findByPropertyInsuranceId_IndividualId(individualId);
        verify(agreementMapper).toIndividualIdResponse(agreement);
    }

    /**
     * Тест на метод {@linkplain AgreementServiceImpl#getPropertyAgreement(UUID individualId)}
     * Проверят, что метод getPropertyAgreement выбрасывает корректное исключение NotFoundException
     */

    @Test
    @DisplayName("Выбрасывает корректное исключение NotFoundException")
    void testGetPropertyAgreement_WhenNoAgreements() {
        UUID individualId = UUID.randomUUID();

        when(agreementRepository.findByPropertyInsuranceId_IndividualId(individualId))
            .thenReturn(List.of());

        AgreementNotFoundException exception = assertThrows(
            AgreementNotFoundException.class,
            () -> agreementService.getPropertyAgreement(individualId)
        );

        assertEquals(ConstantsUtil.AGREEMENT_NOT_FOUND.formatted(individualId),
            exception.getMessage());

        verify(agreementRepository).findByPropertyInsuranceId_IndividualId(individualId);
    }

    @Test
    @DisplayName("Рассмотрение страхового случая сотрудником компании происходит успешно")
    void testReviewInsuranceClaimSucceeds() {
        InsuranceClaimReviewRequestDto requestDto = InsuranceClaimUtil.getInsuranceClaimReviewRequestDto();
        InsuranceClaimReviewResponseDto responseDto = InsuranceClaimUtil.getInsuranceClaimReviewResponseDto();
        List<ClaimDocumentRequest> claimDocumentRequests = InsuranceClaimUtil.getDocumentRequestList();
        InsuranceClaim claim = InsuranceClaimUtil.getInsuranceClaim();
        List<ClaimDocument> claimDocumentList = List.of(InsuranceClaimUtil.createClaimDocument(),
            InsuranceClaimUtil.createClaimDocument());
        UUID claimId = InsuranceClaimUtil.DEFAULT_CLAIM_ID;
        requestDto.setDocuments(claimDocumentRequests);

        when(insuranceClaimRepository.save(claim)).thenReturn(claim);
        when(insuranceClaimRepository.findById(claimId)).thenReturn(Optional.of(claim));
        when(claimDocumentRepository.saveAll(claimDocumentList)).thenReturn(claimDocumentList);
        when(insuranceClaimMapper.mapToEntity(
            InsuranceClaimUtil.DEFAULT_PROPERTY_AGREEMENT_ID,
            claimId,
            requestDto)).thenReturn(claim);
        when(insuranceClaimMapper.mapToClaimReviewDto(claim)).thenReturn(responseDto);
        when(claimDocumentMapper.toEntity(claimDocumentRequests, claimId))
            .thenReturn(claimDocumentList);

        InsuranceClaimReviewResponseDto result = insuranceClaimService.reviewInsuranceClaim(
            InsuranceClaimUtil.DEFAULT_PROPERTY_AGREEMENT_ID,
            claimId,
            requestDto);

        verify(insuranceClaimRepository).findById(claimId);
        verify(insuranceClaimRepository).save(claim);
        verify(claimDocumentRepository).saveAll(claimDocumentList);
        verify(insuranceClaimMapper).mapToEntity(
            InsuranceClaimUtil.DEFAULT_PROPERTY_AGREEMENT_ID,
            claimId,
            requestDto);
        verify(insuranceClaimMapper).mapToClaimReviewDto(claim);
        verify(claimDocumentMapper).toEntity(claimDocumentRequests,
            claimId);

        assertEquals(claimId, result.getClaimId());
    }

    @Test
    @DisplayName("Рассмотрение страхового случая завершается с ошибкой, если заявка не найдена")
    void testReviewInsuranceClaimFailsIfNoClaimFound() {
        UUID claimId = InsuranceClaimUtil.DEFAULT_CLAIM_ID;
        InsuranceClaimReviewRequestDto requestDto = InsuranceClaimUtil.getInsuranceClaimReviewRequestDto();

        when(insuranceClaimRepository.findById(claimId)).thenReturn(Optional.empty());

        assertThrows(
            ClaimNotFoundException.class,
            () -> insuranceClaimService.reviewInsuranceClaim(
                InsuranceClaimUtil.DEFAULT_PROPERTY_AGREEMENT_ID,
                claimId,
                requestDto)
        );

        verify(insuranceClaimRepository).findById(claimId);
        verify(insuranceClaimRepository, never()).save(any());
        verify(claimDocumentRepository, never()).saveAll(any());
    }
}
