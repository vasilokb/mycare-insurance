package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import ru.astondevs.mycare.dto.AddressDto;
import ru.astondevs.mycare.dto.ClaimDocumentDto;
import ru.astondevs.mycare.dto.InsuranceClaimDto;
import ru.astondevs.mycare.dto.request.ClaimDocumentRequest;
import ru.astondevs.mycare.dto.request.ConsiderationOfTheInsuranceEventRequestDto;
import ru.astondevs.mycare.dto.request.InsuranceClaimRequest;
import ru.astondevs.mycare.dto.response.ClaimDetailsResponseDTO;
import ru.astondevs.mycare.dto.response.ConsiderationOfTheInsuranceEventResponseDto;
import ru.astondevs.mycare.dto.response.InsuranceClaimResponse;
import ru.astondevs.mycare.exception.badrequest.UncorrectedInsuranceStatusException;
import ru.astondevs.mycare.exception.badrequest.UncorrectedReasonForRejectionException;
import ru.astondevs.mycare.exception.notfound.ClaimNotFoundException;
import ru.astondevs.mycare.mapper.InsuranceClaimMapper;
import ru.astondevs.mycare.model.entity.Agreement;
import ru.astondevs.mycare.model.entity.ClaimDocument;
import ru.astondevs.mycare.model.entity.InsuranceClaim;
import ru.astondevs.mycare.model.enums.DocumentType;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.repository.ClaimDocumentRepository;
import ru.astondevs.mycare.repository.InsuranceClaimRepository;
import ru.astondevs.mycare.service.impl.chain.claims.InsuranceClaimCreateChainPart;
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.InsuranceClaimUtil;

/**
 * Модульные тесты для {@linkplain InsuranceClaimServiceImpl}
 *
 * @author Nazar Darvesh
 */
public class InsuranceClaimServiceTest {

    @InjectMocks
    private InsuranceClaimServiceImpl insuranceClaimService;

    @Mock
    private InsuranceClaimRepository claimsRepository;

    @Mock
    private InsuranceClaimMapper claimMapper;

    @Mock
    private ClaimDocumentRepository documentRepository;

    @Mock
    private List<InsuranceClaimCreateChainPart> claimCreateChainParts;


    private UUID individualId;
    private UUID claimId;
    private InsuranceClaim claim;
    private InsuranceClaimResponse claimResponse;


    /**
     * Подготовка тестовых данных перед каждым тестом.
     */
    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        individualId = UUID.randomUUID();
        claimId = UUID.randomUUID();

        claim = new InsuranceClaim();
        claimResponse = new InsuranceClaimResponse();
    }

    /**
     * Тестирует успешный сценарий получения
     * {@link InsuranceClaim заявлений на получение страховой выплаты} по individualId. Проверяет,
     * что метод возвращает корректный список заявлений, а также что взаимодействие с репозиторием и
     * маппером осуществляется правильно.
     */
    @Test
    public void testGetClaimsByIndividualId() {
        when(claimsRepository.findClaimsByIndividualId(individualId)).thenReturn(
            Collections.singletonList(claim));
        when(claimMapper.toResponse(claim)).thenReturn(claimResponse);

        List<InsuranceClaimResponse> result = insuranceClaimService.getClaimsByIndividualId(
            individualId);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertSame(claimResponse, result.get(0));

        verify(claimsRepository).findClaimsByIndividualId(individualId);
        verify(claimMapper).toResponse(claim);
    }

    @Test
    @DisplayName("Вызов метода create() и проверка возвращаемого результата")
    void testCreateInsuranceClaim() {
        InsuranceClaimRequest request = new InsuranceClaimRequest();
        request.setPropertyAgreementId(UUID.randomUUID());
        request.setClaimAmount(new BigDecimal(1000));
        request.setDescriptionOfDamage("Повреждение автомобиля");
        request.setDateOfIncident(LocalDate.parse("2025-05-21"));

        ClaimDocumentRequest claimDocumentRequest = new ClaimDocumentRequest();
        claimDocumentRequest.setDocumentType(DocumentType.PHOTOGRAPH);
        claimDocumentRequest.setDocumentName("Claim Document");
        claimDocumentRequest.setDocumentUrl("http://example.com/document");

        request.setDocuments(claimDocumentRequest);

        InsuranceClaimDto expectedInsuranceClaim = InsuranceClaimDto.builder()
            .propertyAgreementId(request.getPropertyAgreementId())
            .claimAmount(request.getClaimAmount())
            .descriptionOfDamage(request.getDescriptionOfDamage())
            .dateOfIncident(request.getDateOfIncident())
            .build();

        ClaimDocumentDto expectedClaimDocument = ClaimDocumentDto.builder()
            .documentType(claimDocumentRequest.getDocumentType())
            .documentName(claimDocumentRequest.getDocumentName())
            .documentUrl(claimDocumentRequest.getDocumentUrl())
            .build();

        InsuranceClaimCreateProcessDto dtoForCreateProcess = InsuranceClaimCreateProcessDto.builder()
            .insuranceClaim(expectedInsuranceClaim)
            .claimDocument(expectedClaimDocument)
            .build();

        InsuranceClaimCreateChainPart chainPartMock = mock(InsuranceClaimCreateChainPart.class);

        when(chainPartMock.process(any())).thenReturn(dtoForCreateProcess);

        List<InsuranceClaimCreateChainPart> mockChainParts = List.of(chainPartMock);
        when(claimCreateChainParts.iterator()).thenReturn(mockChainParts.iterator());

        InsuranceClaimDto result = insuranceClaimService.create(request);

        assertNotNull(result);
        assertEquals(expectedInsuranceClaim.getPropertyAgreementId(),
            result.getPropertyAgreementId());
        assertEquals(expectedInsuranceClaim.getClaimAmount(), result.getClaimAmount());
        assertEquals(expectedInsuranceClaim.getDescriptionOfDamage(),
            result.getDescriptionOfDamage());
    }

    /**
     * Тестирует сценарий, когда нет {@link InsuranceClaim заявлений на получение страховой выплаты}
     * по individualId. Проверяет, что метод возвращает пустой список, и что маппер не вызывается в
     * этом случае.
     */
    @Test
    public void testGetClaimsByIndividualId_NoClaims() {
        when(claimsRepository.findClaimsByIndividualId(individualId)).thenReturn(
            Collections.emptyList());

        List<InsuranceClaimResponse> result = insuranceClaimService.getClaimsByIndividualId(
            individualId);

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(claimsRepository).findClaimsByIndividualId(individualId);
        verify(claimMapper, never()).toResponse(any());
    }

    /**
     * Тестирует успешный сценарий получения подробной информации о
     * {@link InsuranceClaim заявлении на получение страховой выплаты}. Проверяет, что метод
     * возвращает корректный ответ и взаимодействует с репозиториями.
     */
    @Test
    public void testGetClaimDetails_Success() {
        ClaimDocument document = new ClaimDocument();
        AddressDto address = new AddressDto();
        ClaimDetailsResponseDTO approvedRequest = new ClaimDetailsResponseDTO(
            UUID.randomUUID(),
            "APARTMENT_PROPERTY",
            address,
            new BigDecimal("100000.00"),
            UUID.randomUUID(),
            UUID.randomUUID(),
            LocalDate.of(2023, 9, 1),
            LocalDateTime.now(),
            "APPROVED",
            null,
            "Потоп",
            Collections.singletonList(claimMapper.toDocumentResponse(document))
        );

        when(claimsRepository.findById(claimId)).thenReturn(Optional.of(claim));
        when(documentRepository.findByInsuranceClaim(claim)).thenReturn(Collections.singletonList(
            document));
        when(claimMapper.toDetailsResponse(claim, Collections.singletonList(document))).thenReturn(
            approvedRequest);

        ClaimDetailsResponseDTO result = insuranceClaimService.getClaimDetails(claimId);

        assertNotNull(result);
        assertSame(approvedRequest, result);

        assertAll("Verify interactions",
            () -> verify(claimsRepository).findById(claimId),
            () -> verify(documentRepository).findByInsuranceClaim(claim),
            () -> verify(claimMapper).toDetailsResponse(claim, Collections.singletonList(document))
        );
    }

    /**
     * Тестирует сценарий, когда {@link InsuranceClaim заявление} не найдено. Проверяет, что
     * выбрасывается исключение NotFoundException.
     */
    @Test
    public void testGetClaimDetails_NotFound() {
        when(claimsRepository.findById(claimId)).thenReturn(Optional.empty());

        ClaimNotFoundException exception = assertThrows(ClaimNotFoundException.class,
            () -> insuranceClaimService.getClaimDetails(claimId));

        assertEquals(ConstantsUtil.CLAIM_NOT_FOUND, exception.getMessage());

        assertAll("NotFoundException assertions",
            () -> verify(claimsRepository).findById(claimId),
            () -> verify(documentRepository, never()).findByInsuranceClaim(any()),
            () -> verify(claimMapper, never()).toDetailsResponse(any(), any())
        );
    }

    @Test
    @DisplayName("Проверяет, что при статусе APPROVED заявка успешно обновляется")
    void shouldApproveClaimSuccessfully() {
        UUID propertyAgreementId = UUID.randomUUID();
        UUID claimId = UUID.randomUUID();

        ConsiderationOfTheInsuranceEventRequestDto requestDto = InsuranceClaimUtil.
            requestDtoFactory.apply(InsuranceStatus.APPROVED, null);

        Agreement agreementMock = mock(Agreement.class);
        when(agreementMock.getPropertyAgreementId()).thenReturn(propertyAgreementId);

        InsuranceClaim claim = new InsuranceClaim();
        claim.setClaimId(claimId);
        claim.setPropertyAgreement(agreementMock);

        when(claimsRepository.findById(claimId)).thenReturn(Optional.of(claim));

        ConsiderationOfTheInsuranceEventResponseDto response =
            insuranceClaimService.reviewClaim(propertyAgreementId, claimId, requestDto);

        assertEquals(InsuranceStatus.APPROVED, response.claimStatus());
        assertNotNull(response.reviewDate());
        verify(claimsRepository, times(1)).save(claim);
    }

    @Test
    @DisplayName("Проверяет, что при статусе REJECTED заявка получает причину отказа")
    void shouldRejectClaimWithReason() {
        UUID propertyAgreementId = UUID.randomUUID();
        UUID claimId = UUID.randomUUID();
        ConsiderationOfTheInsuranceEventRequestDto rejectedRequestWithReason = InsuranceClaimUtil.
            requestDtoFactory.apply(InsuranceStatus.REJECTED, "Причина отказа");

        Agreement agreementMock = mock(Agreement.class);
        when(agreementMock.getPropertyAgreementId()).thenReturn(propertyAgreementId);

        InsuranceClaim claim = new InsuranceClaim();
        claim.setClaimId(claimId);
        claim.setPropertyAgreement(agreementMock);

        when(claimsRepository.findById(claimId)).thenReturn(Optional.of(claim));

        ConsiderationOfTheInsuranceEventResponseDto response =
            insuranceClaimService.reviewClaim(propertyAgreementId, claimId,
                rejectedRequestWithReason);

        assertEquals(InsuranceStatus.REJECTED, response.claimStatus());
        assertEquals("Причина отказа", claim.getReasonForRejection());
        verify(claimsRepository, times(1)).save(claim);

    }

    @Test
    @DisplayName("Проверяет выбрасывание IllegalArgumentException при недопустимом статусе ")
    void shouldThrowExceptionForInvalidStatusAndMissingReason() {
        UUID propertyAgreementId = UUID.randomUUID();
        UUID claimId = UUID.randomUUID();

        ConsiderationOfTheInsuranceEventRequestDto invalidStatus = InsuranceClaimUtil.
            requestDtoFactory.apply(InsuranceStatus.PENDING, "");

        Agreement agreementMock = mock(Agreement.class);
        when(agreementMock.getPropertyAgreementId()).thenReturn(propertyAgreementId);

        InsuranceClaim claim = new InsuranceClaim();
        claim.setClaimId(claimId);
        claim.setPropertyAgreement(agreementMock);

        when(claimsRepository.findById(claimId)).thenReturn(Optional.of(claim));

        UncorrectedInsuranceStatusException exception = assertThrows(
            UncorrectedInsuranceStatusException.class,
            () -> insuranceClaimService.reviewClaim(propertyAgreementId, claimId, invalidStatus)
        );

        assertEquals(ConstantsUtil.UNCORRECTED_INSURANCE_STATUS, exception.getMessage());

    }

    @Test
    @DisplayName("Проверяет, что выбрасывается исключение, если причина отказа не указана")
    void shouldThrowExceptionIfRejectionReasonIsMissing() {
        UUID propertyAgreementId = UUID.randomUUID();
        UUID claimId = UUID.randomUUID();
        ConsiderationOfTheInsuranceEventRequestDto
            rejectedApplicationWithoutAReasonWithAZeroField = InsuranceClaimUtil.
            requestDtoFactory.apply(InsuranceStatus.REJECTED, null);

        Agreement agreement = new Agreement();
        agreement.setPropertyAgreementId(propertyAgreementId);

        InsuranceClaim claim = new InsuranceClaim();
        claim.setClaimId(claimId);
        claim.setPropertyAgreement(agreement);

        when(claimsRepository.findById(claimId)).thenReturn(Optional.of(claim));

        UncorrectedReasonForRejectionException exception = assertThrows(
            UncorrectedReasonForRejectionException.class,
            () -> insuranceClaimService.reviewClaim(propertyAgreementId, claimId,
                rejectedApplicationWithoutAReasonWithAZeroField)
        );

        assertEquals("Необходимо указать причину отказа.", exception.getMessage());

        ConsiderationOfTheInsuranceEventRequestDto rejectedRequestWithoutReason = InsuranceClaimUtil.
            requestDtoFactory.apply(InsuranceStatus.REJECTED, "");

        UncorrectedReasonForRejectionException exceptionBlank = assertThrows(
            UncorrectedReasonForRejectionException.class,
            () -> insuranceClaimService.reviewClaim(propertyAgreementId, claimId,
                rejectedRequestWithoutReason)
        );

        assertEquals("Необходимо указать причину отказа.", exceptionBlank.getMessage());
        verify(claimsRepository, never()).save(any());
    }

    @Test
    @DisplayName("Проверяет, что если claimId отсутствует в репозитории,"
                 + " выбрасывается NotFoundException")
    void shouldThrowExceptionIfClaimNotFound() {
        UUID propertyAgreementId = UUID.randomUUID();
        UUID claimId = UUID.randomUUID();
        ConsiderationOfTheInsuranceEventRequestDto requestDto =
            InsuranceClaimUtil.requestDtoFactory.apply(InsuranceStatus.APPROVED, "");
        when(claimsRepository.findById(claimId)).thenReturn(Optional.empty());

        assertThrows(ClaimNotFoundException.class, () ->
            insuranceClaimService.reviewClaim(propertyAgreementId, claimId, requestDto));
    }

    @Test
    @DisplayName("Проверяет, что если claimId привязан к Agreement с другим propertyAgreementId,"
                 + " метод reviewClaim выбрасывает NotFoundException.")
    void shouldThrowExceptionIfAgreementDoesNotMatch() {
        UUID propertyAgreementId = UUID.randomUUID();
        UUID differentAgreementId = UUID.randomUUID();
        UUID claimId = UUID.randomUUID();
        ConsiderationOfTheInsuranceEventRequestDto requestDto =
            InsuranceClaimUtil.requestDtoFactory.apply(InsuranceStatus.APPROVED, "");
        Agreement agreementMock = mock(Agreement.class);
        when(agreementMock.getPropertyAgreementId()).thenReturn(differentAgreementId);

        InsuranceClaim claim = new InsuranceClaim();
        claim.setClaimId(claimId);
        claim.setPropertyAgreement(agreementMock);

        when(claimsRepository.findById(claimId)).thenReturn(Optional.of(claim));

        assertThrows(ClaimNotFoundException.class, () ->
            insuranceClaimService.reviewClaim(propertyAgreementId, claimId, requestDto));
    }


    private InsuranceClaimDto buildInsuranceClaimDto(InsuranceClaimRequest request) {
        return InsuranceClaimDto.builder()
            .propertyAgreementId(request.getPropertyAgreementId())
            .claimAmount(request.getClaimAmount())
            .descriptionOfDamage(request.getDescriptionOfDamage())
            .dateOfIncident(request.getDateOfIncident())
            .build();
    }

    @Test
    @DisplayName("Проверяет корректное построение InsuranceClaimDto")
    void shouldBuildInsuranceClaimDtoCorrectly() {
        UUID propertyAgreementId = UUID.randomUUID();
        BigDecimal claimAmount = BigDecimal.valueOf(150000);
        String descriptionOfDamage = "Повреждение крыши";
        LocalDate dateOfIncident = LocalDate.of(2024, 7, 15);
        ClaimDocumentRequest documents = new ClaimDocumentRequest();

        InsuranceClaimRequest request = new InsuranceClaimRequest(
            propertyAgreementId, claimAmount, descriptionOfDamage, dateOfIncident, documents
        );

        InsuranceClaimDto result = buildInsuranceClaimDto(request);

        assertNotNull(result);
        assertEquals(propertyAgreementId, result.getPropertyAgreementId());
        assertEquals(claimAmount, result.getClaimAmount());
        assertEquals(descriptionOfDamage, result.getDescriptionOfDamage());
        assertEquals(dateOfIncident, result.getDateOfIncident());
    }

    private ClaimDocumentDto buildClaimDocumentDto(@NotNull InsuranceClaimRequest request) {
        return ClaimDocumentDto.builder()
            .documentType(request.getDocuments().getDocumentType())
            .documentName(request.getDocuments().getDocumentName())
            .documentUrl(request.getDocuments().getDocumentUrl())
            .build();
    }

    @Test
    @DisplayName("Проверяет корректное построение ClaimDocumentDto")
    void shouldBuildClaimDocumentDtoCorrectly() {
        DocumentType documentType = DocumentType.PHOTOGRAPH;
        String documentName = "photo1.jpg";
        String documentUrl = "https://example.com/documents/photo1.jpg";
        ClaimDocumentRequest claimDocumentRequest = new ClaimDocumentRequest(documentType,
            documentName, documentUrl);

        InsuranceClaimRequest request = InsuranceClaimRequest.builder()
            .documents(claimDocumentRequest)
            .build();

        ClaimDocumentDto result = buildClaimDocumentDto(request);

        assertNotNull(result);
        assertEquals(documentType, result.getDocumentType());
        assertEquals(documentName, result.getDocumentName());
        assertEquals(documentUrl, result.getDocumentUrl());
    }

    @Test
    @DisplayName("Проверяет корректную работу с фильтрами")
    void findByFiltersWithValidParametersReturnsMappedResponses() {
        InsuranceStatus status = InsuranceStatus.APPROVED;
        LocalDate dateFrom = LocalDate.of(2024, 1, 1);
        LocalDate dateTo = LocalDate.of(2024, 12, 31);
        Pageable pageable = PageRequest.of(0, 10);

        InsuranceClaim claim1 = new InsuranceClaim();
        InsuranceClaim claim2 = new InsuranceClaim();
        List<InsuranceClaim> claims = List.of(claim1, claim2);
        Page<InsuranceClaim> claimPage = new PageImpl<>(claims);

        InsuranceClaimResponse response1 = new InsuranceClaimResponse();
        InsuranceClaimResponse response2 = new InsuranceClaimResponse();
        List<InsuranceClaimResponse> expectedResponses = List.of(response1, response2);

        when(claimsRepository.findByFilters(eq(status), eq(dateFrom), eq(dateTo), eq(pageable)))
            .thenReturn(claimPage);
        when(claimMapper.toResponse(claim1)).thenReturn(response1);
        when(claimMapper.toResponse(claim2)).thenReturn(response2);

        List<InsuranceClaimResponse> result = insuranceClaimService.findByFilters(status, dateFrom,
            dateTo, pageable);

        assertNotNull(result);
        assertEquals(expectedResponses, result);
        verify(claimsRepository).findByFilters(status, dateFrom, dateTo, pageable);
        verify(claimMapper, times(2)).toResponse(any(InsuranceClaim.class));
    }

    @Test
    @DisplayName("Проверяет корректную работу без фильтра даты")
    void findByFiltersWithoutDateFiltersReturnsResponses() {
        InsuranceStatus status = InsuranceStatus.PENDING;
        Pageable pageable = PageRequest.of(0, 20);

        InsuranceClaim claim = new InsuranceClaim();
        List<InsuranceClaim> claims = List.of(claim);
        Page<InsuranceClaim> claimPage = new PageImpl<>(claims);

        InsuranceClaimResponse expectedResponse = new InsuranceClaimResponse();

        when(claimsRepository.findByFilters(eq(status), eq(null), eq(null), eq(pageable)))
            .thenReturn(claimPage);
        when(claimMapper.toResponse(claim)).thenReturn(expectedResponse);

        List<InsuranceClaimResponse> result = insuranceClaimService.findByFilters(status, null,
            null, pageable);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(expectedResponse, result.get(0));
        verify(claimsRepository).findByFilters(status, null, null, pageable);
    }

    @Test
    @DisplayName("Проверяет корректную работу с 1 фильтром даты")
    void findByFiltersWithOnlyDateFromReturnsResponses() {
        InsuranceStatus status = InsuranceStatus.REJECTED;
        LocalDate dateFrom = LocalDate.of(2024, 6, 1);
        Pageable pageable = PageRequest.of(1, 5);

        InsuranceClaim claim = new InsuranceClaim();
        List<InsuranceClaim> claims = List.of(claim);
        Page<InsuranceClaim> claimPage = new PageImpl<>(claims);

        InsuranceClaimResponse expectedResponse = new InsuranceClaimResponse();

        when(claimsRepository.findByFilters(eq(status), eq(dateFrom), eq(null), eq(pageable)))
            .thenReturn(claimPage);
        when(claimMapper.toResponse(claim)).thenReturn(expectedResponse);

        List<InsuranceClaimResponse> result = insuranceClaimService.findByFilters(status, dateFrom,
            null, pageable);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(expectedResponse, result.get(0));
        verify(claimsRepository).findByFilters(status, dateFrom, null, pageable);
    }

}
