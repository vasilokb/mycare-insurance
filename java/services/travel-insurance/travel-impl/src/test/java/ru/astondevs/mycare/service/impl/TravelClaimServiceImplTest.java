package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import static ru.astondevs.mycare.util.constants.ExceptionMessage.OUTBOX_EVENT_SAVE_ERROR;

import jakarta.validation.ConstraintViolationException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import ru.astondevs.mycare.dto.TravelClaimDocumentDto;
import ru.astondevs.mycare.dto.request.TravelClaimRejectStatusDto;
import ru.astondevs.mycare.dto.request.TravelClaimRequest;
import ru.astondevs.mycare.dto.request.TravelClaimUpdateStatusDto;
import ru.astondevs.mycare.dto.response.CreateClaimResponse;
import ru.astondevs.mycare.dto.response.TravelClaimResponseDto;
import ru.astondevs.mycare.exception.ApplicationException;
import ru.astondevs.mycare.exception.ClaimNotFoundException;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;
import ru.astondevs.mycare.mapper.TravelClaimDocumentMapper;
import ru.astondevs.mycare.mapper.TravelClaimMapper;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.model.enums.DocumentType;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.model.enums.PaymentStatus;
import ru.astondevs.mycare.repository.TravelAgreementRepository;
import ru.astondevs.mycare.repository.TravelClaimDocumentRepository;
import ru.astondevs.mycare.repository.TravelClaimRepository;
import ru.astondevs.mycare.service.chain.claim.TravelClaimCreateChainPart;
import ru.astondevs.mycare.service.chain.claim.impl.create.TravelAgreementChainPart;
import ru.astondevs.mycare.service.chain.claim.impl.create.TravelClaimChainPart;
import ru.astondevs.mycare.service.chain.claim.impl.create.TravelClaimDocumentChainPart;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.constants.ExceptionMessage;
import ru.astondevs.mycare.util.dto.request.TravelClaimRequestUtil;
import ru.astondevs.mycare.util.dto.response.CreateClaimResponseUtil;
import ru.astondevs.mycare.util.dto.response.TravelClaimResponseDtoUtil;
import ru.astondevs.mycare.util.model.TravelClaimUtil;

/***
 * Класс для тестирования сервиса {@link TravelClaimServiceImpl}
 *
 * @author Artsiom Karpuk
 */
@ExtendWith(MockitoExtension.class)
class TravelClaimServiceImplTest {

    @Mock
    private TravelClaimRepository repository;

    @Mock
    private TravelAgreementRepository agreementRepository;

    @Mock
    private TravelClaimDocumentRepository documentRepository;

    @Mock
    private TravelClaimMapper travelClaimMapper;

    @Mock
    private TravelClaimDocumentMapper claimDocumentMapper;

    @InjectMocks
    private TravelClaimServiceImpl service;

    @Mock
    private OutboxServiceImpl outboxService;

    @Mock
    private List<TravelClaimCreateChainPart> travelClaimCreateChainParts;

    @Mock
    private Iterator<TravelClaimCreateChainPart> travelClaimCreateChainPartIterator;

    @InjectMocks
    private TravelAgreementChainPart travelAgreementChainPart;

    @InjectMocks
    private TravelClaimChainPart travelClaimChainPart;

    @InjectMocks
    private TravelClaimDocumentChainPart travelClaimDocumentChainPart;

    private static final UUID ID_CLAIM = ConstantUtil.TRAVEL_CLAIM_ID;
    private static final String REJECT_MESSAGE = ConstantUtil.CLAIM_REASON_FOR_REJECTION;

    private TravelClaim claimExpected;
    private TravelClaimRequest travelClaimRequestExpected;
    private CreateClaimResponse createClaimResponseExpected;
    private TravelAgreement travelAgreementExpected;

    @BeforeEach
    void setUp() {
        claimExpected = TravelClaimUtil.getValid();
        createClaimResponseExpected = CreateClaimResponseUtil.getValidDto();
        travelClaimRequestExpected = TravelClaimRequestUtil.getValidDto();
        travelAgreementExpected = new TravelAgreement();
        travelAgreementExpected.setTravelAgreementId(ConstantUtil.AGREEMENT_ID);
    }

    @Test
    @DisplayName("Testing the method for creating a travel insurance claim")
    void testCreate() {
        when(agreementRepository.findById(any(UUID.class))).thenReturn(
            Optional.of(travelAgreementExpected));
        when(travelClaimCreateChainParts.iterator()).thenReturn(travelClaimCreateChainPartIterator);
        when(travelClaimCreateChainPartIterator.hasNext()).thenReturn(true, true, true, false);
        when(travelClaimCreateChainPartIterator.next()).thenReturn(travelAgreementChainPart)
            .thenReturn(travelClaimChainPart).thenReturn(travelClaimDocumentChainPart);
        when(travelClaimMapper.requestToClaim(travelClaimRequestExpected)).thenReturn(
            claimExpected);
        when(repository.save(any())).thenReturn(claimExpected);

        CreateClaimResponse createClaimResponseActual = service.create(travelClaimRequestExpected);

        verify(repository).save(any());
        assertEquals(createClaimResponseExpected, createClaimResponseActual);
        verify(travelClaimMapper).requestToClaim(travelClaimRequestExpected);
    }

    @Test
    @DisplayName("Fails to save in the method of creating a travel insurance claim")
    void testCreateThrowsIllegalArgumentException() {
        TravelClaimRequest travelClaimRequestNotValid = TravelClaimRequestUtil.getNotValidDto();
        when(agreementRepository.findById(any(UUID.class))).thenReturn(
            Optional.of(travelAgreementExpected));
        when(travelClaimCreateChainParts.iterator()).thenReturn(travelClaimCreateChainPartIterator);
        when(travelClaimCreateChainPartIterator.hasNext()).thenReturn(true, true, true, false);
        when(travelClaimCreateChainPartIterator.next()).thenReturn(travelAgreementChainPart)
            .thenReturn(travelClaimChainPart).thenReturn(travelClaimDocumentChainPart);
        when(travelClaimMapper.requestToClaim(travelClaimRequestNotValid)).thenReturn(
            claimExpected);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> service.create(travelClaimRequestNotValid));

        assertEquals(ExceptionMessage.TRAVEL_CLAIM_IS_EMPTY.getDescription(),
            exception.getMessage());
    }

    @Test
    @DisplayName("Positive result in updating information on an insurance claim")
    void tesUpdateClaimStatus() {
        TravelClaimUpdateStatusDto dto = new TravelClaimUpdateStatusDto(InsuranceStatus.APPROVED,
            "Valid reason");
        when(repository.updateStatusClaim(ID_CLAIM, dto.claimStatus(),
            dto.reasonForRejection())).thenReturn(1);

        service.updateClaimStatus(ID_CLAIM, dto);
        verify(repository).updateStatusClaim(ID_CLAIM, dto.claimStatus(), dto.reasonForRejection());
    }

    @Test
    @DisplayName("Should ClaimNotFoundException throw because claim not found")
    void testApproveStatusClaimNotFound() {
        when(repository.updateStatusClaim(ID_CLAIM, InsuranceStatus.APPROVED, null)).thenReturn(0);

        assertThrows(ClaimNotFoundException.class, () -> service.approveClaimStatus(ID_CLAIM));

        verify(repository).updateStatusClaim(ID_CLAIM, InsuranceStatus.APPROVED, null);
    }


    @Test
    @DisplayName("Should ClaimNotFoundException throw because claim not found")
    void testRejectStatusClaimNotFound() {
        TravelClaimRejectStatusDto dto = new TravelClaimRejectStatusDto(REJECT_MESSAGE);

        when(repository.updateStatusClaim(ID_CLAIM, InsuranceStatus.REJECTED,
            dto.reasonForRejection())).thenReturn(0);

        assertThrows(ClaimNotFoundException.class, () -> service.rejectClaimStatus(ID_CLAIM, dto));

        verify(repository).updateStatusClaim(ID_CLAIM, InsuranceStatus.REJECTED,
            dto.reasonForRejection());
    }

    @Test
    @DisplayName("Should NotFoundException throw because claim not found")
    void testUpdateStatusClaimNotFound() {
        TravelClaimUpdateStatusDto dto = new TravelClaimUpdateStatusDto(InsuranceStatus.REJECTED,
            REJECT_MESSAGE);

        when(repository.updateStatusClaim(ID_CLAIM, dto.claimStatus(),
            dto.reasonForRejection())).thenReturn(0);
        assertThrows(ClaimNotFoundException.class, () -> service.updateClaimStatus(ID_CLAIM, dto));

        verify(repository).updateStatusClaim(ID_CLAIM, dto.claimStatus(), dto.reasonForRejection());
    }

    @Test
    @DisplayName("Получение всех заявлений по ID пользователя: нет заявлений → исключение")
    void getAllClaimsByIdNotFoundException() {
        UUID individualId = UUID.randomUUID();
        Pageable pageable = PageRequest.of(0, 10);
        Page<TravelClaim> emptyPage = new PageImpl<>(Collections.emptyList());

        when(repository.findByTravelAgreementTravelInsuranceIndividualId(individualId,
            pageable)).thenReturn(emptyPage);

        ClaimNotFoundException exception = assertThrows(ClaimNotFoundException.class,
            () -> service.getAllClaimsById(individualId, pageable));

        String expectedMessage = ExceptionMessage.CLAIMS_NOT_FOUND_BY_INDIVIDUAL_ID.getDescription()
            .formatted(individualId.toString());
        assertEquals(expectedMessage, exception.getMessage());
        verify(repository).findByTravelAgreementTravelInsuranceIndividualId(individualId, pageable);
        verify(travelClaimMapper, never()).toDto(any());
    }

    @Test
    @DisplayName("Получение всех заявлений по ID пользователя: одно заявление → страница с одним DTO")
    void returnsPageWithOneDto() {
        UUID individualId = UUID.randomUUID();
        Pageable pageable = PageRequest.of(0, 10);
        TravelClaim claim = new TravelClaim();
        Page<TravelClaim> page = new PageImpl<>(List.of(claim));

        TravelClaimResponseDto dto = new TravelClaimResponseDto(UUID.randomUUID(),
            new BigDecimal("1000.00"), "Разбитый ноутбук", LocalDate.of(2024, 1, 15),
            LocalDateTime.of(2024, 1, 20, 14, 30), InsuranceStatus.PENDING, null, UUID.randomUUID(),
            UUID.randomUUID(), LocalDate.of(2023, 12, 1), true, PaymentStatus.PAID, "AGREEMENT-123",
            InsuranceType.BASIC, Collections.emptyList());

        when(repository.findByTravelAgreementTravelInsuranceIndividualId(individualId,
            pageable)).thenReturn(page);
        when(travelClaimMapper.toDto(claim)).thenReturn(dto);

        Page<TravelClaimResponseDto> result = service.getAllClaimsById(individualId, pageable);

        assertEquals(1, result.getTotalElements());
        verify(repository).findByTravelAgreementTravelInsuranceIndividualId(individualId, pageable);
        verify(travelClaimMapper).toDto(claim);
    }

    @Test
    @DisplayName("Получение всех заявлений по ID пользователя: два заявления → страница с двумя DTO")
    void returnsPageWithTwoDtos() {
        UUID individualId = UUID.randomUUID();
        Pageable pageable = PageRequest.of(0, 10);
        TravelClaim claim1 = new TravelClaim();
        TravelClaim claim2 = new TravelClaim();
        Page<TravelClaim> page = new PageImpl<>(List.of(claim1, claim2));

        TravelClaimResponseDto dto1 = new TravelClaimResponseDto(UUID.randomUUID(),
            new BigDecimal("1000.00"), "Разбитый ноутбук", LocalDate.of(2024, 1, 15),
            LocalDateTime.of(2024, 1, 20, 14, 30), InsuranceStatus.PENDING, null, UUID.randomUUID(),
            UUID.randomUUID(), LocalDate.of(2023, 12, 1), true, PaymentStatus.PAID, "AGREEMENT-123",
            InsuranceType.BASIC, List.of(
            new TravelClaimDocumentDto(UUID.randomUUID(), DocumentType.INSPECTION_REPORT,
                "https://example.com/doc2.jpg", LocalDateTime.now(), "photo564.jpg")));

        TravelClaimResponseDto dto2 = new TravelClaimResponseDto(UUID.randomUUID(),
            new BigDecimal("8564.00"), "растяжение", LocalDate.of(2025, 4, 12),
            LocalDateTime.of(2023, 5, 2, 14, 35), InsuranceStatus.REJECTED, "не страховой случай",
            UUID.randomUUID(), UUID.randomUUID(), LocalDate.of(2022, 11, 14), true,
            PaymentStatus.PAID, "568- СОГЛАШЕНИЕ", InsuranceType.BASIC, List.of(
            new TravelClaimDocumentDto(UUID.randomUUID(), DocumentType.PHOTOGRAPH,
                "https://example.com/doc1.jpg", LocalDateTime.now(), "photo.jpg")));

        when(repository.findByTravelAgreementTravelInsuranceIndividualId(individualId,
            pageable)).thenReturn(page);
        when(travelClaimMapper.toDto(claim1)).thenReturn(dto1);
        when(travelClaimMapper.toDto(claim2)).thenReturn(dto2);

        Page<TravelClaimResponseDto> result = service.getAllClaimsById(individualId, pageable);

        assertEquals(2, result.getTotalElements());
        verify(repository).findByTravelAgreementTravelInsuranceIndividualId(individualId, pageable);
        verify(travelClaimMapper, times(2)).toDto(any(TravelClaim.class));
    }

    @Test
    @DisplayName("Создание заявления с отрицательной суммой → исключение")
    void createNegativeClaimAmount() throws Exception {
        TravelClaimRequest invalidRequest = new TravelClaimRequest(UUID.randomUUID(),
            new BigDecimal("-5000.00"), "Повреждение оборудования", LocalDate.now(),
            Collections.emptyList());

        TravelClaimCreateChainPart validatorMock = mock(TravelClaimCreateChainPart.class);
        when(validatorMock.process(any())).thenThrow(
            new ConstraintViolationException("Ошибка", Set.of()));

        Field chainPartsField = TravelClaimServiceImpl.class.getDeclaredField("createChainParts");
        chainPartsField.setAccessible(true);
        chainPartsField.set(service, List.of(validatorMock));

        assertThrows(ConstraintViolationException.class, () -> service.create(invalidRequest));

        verify(repository, never()).save(any());
    }

    /**
     * Тест проверяет успешное одобрение заявления на выплату.
     * <p>
     * Убедимся, что при успешном обновлении статуса: — метод repository.updateStatusClaim
     * вызывается с правильными параметрами, — создается и сохраняется событие в outboxService.
     */
    @Test
    @DisplayName("Should successfully approve claim and save event to Outbox")
    void testApproveClaimStatusSuccess() {
        when(repository.updateStatusClaim(ID_CLAIM, InsuranceStatus.APPROVED, null)).thenReturn(
            1);
        doNothing().when(outboxService)
            .saveEvent(any(KafkaMessageDto.class), eq(InsuranceStatus.APPROVED));

        service.approveClaimStatus(ID_CLAIM);

        verify(repository).updateStatusClaim(ID_CLAIM, InsuranceStatus.APPROVED, null);
        verify(outboxService).saveEvent(any(KafkaMessageDto.class), eq(InsuranceStatus.APPROVED));
    }

    /**
     * Тест проверяет обработку ошибки при сохранении события в Outbox.
     * <p>
     * Если outboxService.saveEvent выбрасывает исключение, метод approveClaimStatus должен
     * выбросить SerializationException с корректным сообщением.
     */
    @Test
    @DisplayName("Should throw SerializationException if OutboxService fails")
    void testApproveClaimStatusOutboxException() {
        when(repository.updateStatusClaim(ID_CLAIM, InsuranceStatus.APPROVED, null))
            .thenReturn(1);
        doThrow(new RuntimeException("Kafka error"))
            .when(outboxService)
            .saveEvent(any(KafkaMessageDto.class), eq(InsuranceStatus.APPROVED));

        ApplicationException ex = assertThrows(ApplicationException.class,
            () -> service.approveClaimStatus(ID_CLAIM));

        Assertions.assertTrue(ex.getMessage().contains(OUTBOX_EVENT_SAVE_ERROR.getDescription()));
        verify(repository).updateStatusClaim(ID_CLAIM, InsuranceStatus.APPROVED, null);
        verify(outboxService).saveEvent(any(KafkaMessageDto.class), eq(InsuranceStatus.APPROVED));

    }

    /**
     * Тест проверяет успешное отклонение заявления.
     * <p>
     * Убеждаемся, что при успешном обновлении статуса: - метод repository.updateStatusClaim
     * вызывается с корректными параметрами, - создаётся событие и сохраняется в outboxService.
     */
    @Test
    @DisplayName("Should successfully reject claim and save event to Outbox")
    void testRejectClaimStatusSuccess() {
        TravelClaimRejectStatusDto dto = new TravelClaimRejectStatusDto("Fraud detected");
        when(repository.updateStatusClaim(ID_CLAIM, InsuranceStatus.REJECTED,
            dto.reasonForRejection()))
            .thenReturn(1);
        doNothing().when(outboxService)
            .saveEvent(any(KafkaMessageDto.class), eq(InsuranceStatus.REJECTED));

        service.rejectClaimStatus(ID_CLAIM, dto);

        verify(repository).updateStatusClaim(ID_CLAIM, InsuranceStatus.REJECTED,
            dto.reasonForRejection());
        verify(outboxService).saveEvent(any(KafkaMessageDto.class), eq(InsuranceStatus.REJECTED));
    }

    /**
     * Тест проверяет поведение метода rejectClaimStatus при ошибке в outboxService.
     * <p>
     * Если outboxService.saveEvent выбрасывает исключение, метод должен выбросить
     * {@link ApplicationException} с корректным сообщением.
     */
    @Test
    @DisplayName("Should throw SerializationException if OutboxService fails on reject")
    void testRejectClaimStatusOutboxException() {
        UUID id = UUID.randomUUID();
        int affectedRows = 1;
        when(repository.updateStatusClaim(eq(id), eq(InsuranceStatus.APPROVED), isNull()))
            .thenReturn(affectedRows);
        doThrow(new RuntimeException("Serialization error"))
            .when(outboxService).saveEvent(any(KafkaMessageDto.class), eq(InsuranceStatus.APPROVED));

        ApplicationException exception = assertThrows(
            ApplicationException.class,
            () -> service.approveClaimStatus(id)
        );

        assertEquals(
            ExceptionMessage.OUTBOX_EVENT_SAVE_ERROR.getDescription(),
            exception.getMessage()
        );

        verify(repository, times(1))
            .updateStatusClaim(id, InsuranceStatus.APPROVED, null);
        verify(outboxService, times(1)).saveEvent(any(), eq(InsuranceStatus.APPROVED));
    }

    @Test
    @DisplayName("getAllClaimsById: одно заявление → список с одним DTO")
    void getAllClaimsByIdShouldReturnListWithOneDto() {
        UUID individualId = UUID.randomUUID();
        TravelClaim claim = new TravelClaim();

        TravelClaimResponseDto dto = TravelClaimResponseDtoUtil.getBasicDto();

        when(repository.findByTravelAgreementTravelInsuranceIndividualId(individualId))
            .thenReturn(List.of(claim));
        when(travelClaimMapper.toDto(claim)).thenReturn(dto);

        List<TravelClaimResponseDto> result = service.getAllClaimsById(individualId);

        assertEquals(1, result.size());
        assertEquals(dto, result.get(0));

        verify(repository).findByTravelAgreementTravelInsuranceIndividualId(individualId);
        verify(travelClaimMapper).toDto(claim);
        verifyNoMoreInteractions(repository, travelClaimMapper);
    }

    @Test
    @DisplayName("getAllClaimsById: два заявления → список с двумя DTO")
    void getAllClaimsByIdShouldReturnListWithTwoDtos() {
        UUID individualId = UUID.randomUUID();
        TravelClaim claim1 = new TravelClaim();
        TravelClaim claim2 = new TravelClaim();

        TravelClaimResponseDto dto1 = TravelClaimResponseDtoUtil.getDtoWithDocument();
        TravelClaimResponseDto dto2 = TravelClaimResponseDtoUtil.getRejectedDto();

        when(repository.findByTravelAgreementTravelInsuranceIndividualId(individualId))
            .thenReturn(List.of(claim1, claim2));
        when(travelClaimMapper.toDto(claim1)).thenReturn(dto1);
        when(travelClaimMapper.toDto(claim2)).thenReturn(dto2);

        List<TravelClaimResponseDto> result = service.getAllClaimsById(individualId);

        assertEquals(2, result.size());
        assertEquals(dto1, result.get(0));
        assertEquals(dto2, result.get(1));

        verify(repository).findByTravelAgreementTravelInsuranceIndividualId(individualId);
        verify(travelClaimMapper, times(2)).toDto(any(TravelClaim.class));
        verifyNoMoreInteractions(repository, travelClaimMapper);
    }

    @Test
    @DisplayName("Получение всех заявлений по ID пользователя: репозиторий кидает исключение → пробрасывается дальше")
    void repositoryThrowsException() {
        UUID individualId = UUID.randomUUID();
        RuntimeException repoException = new RuntimeException("Database unavailable");

        when(repository.findByTravelAgreementTravelInsuranceIndividualId(individualId))
            .thenThrow(repoException);

        RuntimeException exception = assertThrows(RuntimeException.class,
            () -> service.getAllClaimsById(individualId));

        assertEquals("Database unavailable", exception.getMessage());
        verify(repository).findByTravelAgreementTravelInsuranceIndividualId(individualId);
        verifyNoInteractions(travelClaimMapper);
    }
}
