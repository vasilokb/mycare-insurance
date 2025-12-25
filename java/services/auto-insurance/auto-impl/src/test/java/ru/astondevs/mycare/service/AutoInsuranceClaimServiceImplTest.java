package ru.astondevs.mycare.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.multipart.MultipartFile;
import ru.astondevs.mycare.dto.request.AutoClaimCreationRequestDto;
import ru.astondevs.mycare.dto.request.ClaimRejectStatusDto;
import ru.astondevs.mycare.dto.response.AutoClaimInfoResponseDto;
import ru.astondevs.mycare.exception.ClaimNotFoundException;
import ru.astondevs.mycare.kafka.dto.ClaimNewStatusEvent;
import ru.astondevs.mycare.kafka.dto.ClaimStatusChangedEvent;
import ru.astondevs.mycare.kafka.dto.ClaimStatusUpdateDto;
import ru.astondevs.mycare.kafka.dto.NewInsuranceMessage;
import ru.astondevs.mycare.kafka.properties.KafkaProperties;
import ru.astondevs.mycare.mapper.AutoInsuranceClaimMapper;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.model.entity.AutoInsuranceClaim;
import ru.astondevs.mycare.model.enums.ClaimStatus;
import ru.astondevs.mycare.outbox.OutboxService;
import ru.astondevs.mycare.repository.AutoInsuranceClaimRepository;
import ru.astondevs.mycare.service.chain.claim.creation.ClaimCreationChainPart;
import ru.astondevs.mycare.service.chain.claim.creation.dto.AutoClaimCreationChainDto;
import ru.astondevs.mycare.service.impl.AutoInsuranceClaimServiceImpl;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.dto.response.AutoClaimInfoResponseDtoUtil;
import ru.astondevs.mycare.util.model.AutoInsuranceClaimUtil;

@ExtendWith(MockitoExtension.class)
class AutoInsuranceClaimServiceImplTest {

    @Mock
    private AutoInsuranceClaimRepository repository;
    @Spy
    private AutoInsuranceClaimMapper mapper = Mappers.getMapper(AutoInsuranceClaimMapper.class);
    @Mock
    private ClaimCreationChainPart chainPart1;
    @Mock
    private ClaimCreationChainPart chainPart2;
    @Mock
    private AutoClaimCreationRequestDto requestDto;
    @Mock
    private ApplicationEventPublisher eventPublisher;
    @Mock
    private KafkaProperties kafkaProperties;
    @Mock
    private OutboxService outboxService;
    @Mock
    private KafkaProperties.Producer producer;

    @InjectMocks
    private AutoInsuranceClaimServiceImpl service;

    private static UUID claimId;
    private static UUID individualId;
    private static UUID invalidId;
    private static AutoClaimInfoResponseDto validDto;
    private static List<AutoInsuranceClaim> claims;
    private static List<AutoClaimInfoResponseDto> validDtoClaims;

    private AutoInsuranceClaim claim;
    private List<MultipartFile> documentFiles;

    @BeforeAll
    static void initStaticData() {
        claimId = ConstantUtil.CLAIM_ID;
        individualId = ConstantUtil.INDIVIDUAL_ID;
        validDto = AutoClaimInfoResponseDtoUtil.getValid();

        validDtoClaims = List.of(
            AutoClaimInfoResponseDtoUtil.getValid(),
            AutoClaimInfoResponseDtoUtil.getValid()
        );
    }

    @BeforeEach
    void init() {
        claim = AutoInsuranceClaimUtil.getFullValid();
        claim.setAutoAgreement(AutoAgreement.builder()
            .autoAgreementId(UUID.randomUUID())
            .build()
        );

        claims = List.of(
            AutoInsuranceClaimUtil.getFullValid(),
            AutoInsuranceClaimUtil.getFullValid()
        );

        documentFiles = new ArrayList<>();

        service = new AutoInsuranceClaimServiceImpl(
            repository,
            mapper,
            List.of(chainPart1, chainPart2),
            eventPublisher,
            kafkaProperties,
            outboxService
        );

        var topicMap = Map.of(
            "claim_status_changed", "claim_status_changed_topic",
            "auto_insurance_claim_created", "claim_created_topic"
        );
        lenient().when(kafkaProperties.getProducer()).thenReturn(producer);
        lenient().when(producer.getTopicNames()).thenReturn(topicMap);
    }

    private void mockClaimExists() {
        when(repository.findByIdWithDocuments(claimId)).thenReturn(Optional.of(claim));
        when(mapper.toDto(claim)).thenReturn(validDto);
    }

    private void mockClaimNotExists() {
        when(repository.findByIdWithDocuments(claimId)).thenReturn(Optional.empty());
    }

    private void mockClaimsByIndividualIdExist() {
        when(repository.findByIndividualId(individualId)).thenReturn(claims);
        when(mapper.toDtoList(claims)).thenReturn(validDtoClaims);
    }

    private void mockNoClaimsByIndividualId() {
        when(repository.findByIndividualId(individualId)).thenReturn(Collections.emptyList());
    }

    private void mockClaimCreationChain() {
        doAnswer(invocation -> {
            AutoClaimCreationChainDto dto = invocation.getArgument(0);
            dto.setClaim(claim);
            return null;
        }).when(chainPart1).process(any());
        doAnswer(invocation -> null).when(chainPart2).process(any());
    }

    private void mockUpdateClaimStatus(int affectedRows, ClaimStatus status, String reason) {
        when(repository.updateClaimStatus(status, reason, claimId)).thenReturn(affectedRows);
    }

    @Test
    @DisplayName("Возвращает DTO заявления по ID, если оно существует")
    void shouldReturnClaimWhenExists() {
        // Arrange
        mockClaimExists();

        // Act
        AutoClaimInfoResponseDto result = service.getClaimInfoById(claimId);

        // Assert
        assertEquals(validDto, result);
        verify(repository).findByIdWithDocuments(claimId);
        verify(mapper, atLeastOnce()).toDto(claim);
    }

    @Test
    @DisplayName("Выбрасывает ClaimNotFoundException, если заявление не найдено")
    void shouldThrowNotFoundWhenClaimNotExists() {
        // Arrange
        mockClaimNotExists();

        // Act & Assert
        assertThatThrownBy(() -> service.getClaimInfoById(claimId))
            .isInstanceOf(ClaimNotFoundException.class)
            .hasMessage(MessageFormat.format(ExceptionMessage.CLAIM_NOT_FOUND_BY_ID, claimId));

        verify(repository).findByIdWithDocuments(claimId);
        verify(mapper, never()).toDto(any());
    }

    @Test
    @DisplayName("Возвращает список заявлений по individualId, если они существуют")
    void shouldReturnClaimsByIndividualIdWhenExist() {
        // Arrange
        mockClaimsByIndividualIdExist();

        // Act
        List<AutoClaimInfoResponseDto> result = service.getClaimByIndividualId(individualId);

        // Assert
        assertEquals(validDtoClaims, result);
        verify(repository).findByIndividualId(individualId);
        verify(mapper, atLeastOnce()).toDtoList(claims);
    }

    @Test
    @DisplayName("Выбрасывает ClaimNotFoundException, если заявлений по individualId не найдено")
    void shouldThrowWhenClaimsNotFoundByIndividualId() {
        // Arrange
        mockNoClaimsByIndividualId();

        // Act & Assert
        assertThatThrownBy(() -> service.getClaimByIndividualId(individualId))
            .isInstanceOf(ClaimNotFoundException.class)
            .hasMessage(MessageFormat.format(ExceptionMessage.CLAIMS_NOT_FOUND_BY_INDIVIDUAL_ID,
                individualId));

        verify(repository).findByIndividualId(individualId);
        verify(mapper, never()).toDtoList(any());
    }

    @Test
    @DisplayName("Создаёт заявление и отправляет событие в Outbox")
    void shouldCreateClaimAndSendOutboxEvent() {
        // Arrange
        mockClaimCreationChain();

        // Act
        var response = service.create(requestDto, documentFiles);

        // Assert
        assertEquals(claim.getClaimId(), response.claimId());
        verify(outboxService).createOutboxEvent(
            new NewInsuranceMessage(
                claim.getClaimId(),
                claim.getAutoAgreement().getAutoAgreementId(),
                claim.getClaimAmount(),
                claim.getDescriptionOfDamage(),
                claim.getDataOfAccident(),
                claim.getDataOfClaim(),
                ClaimStatus.PENDING
            ),
            "claim_created_topic"
        );
    }

    @Test
    @DisplayName("Обновляет статус заявления и отправляет событие в Outbox")
    void shouldUpdateClaimStatusAndSendOutboxEvent() {
        // Arrange
        ClaimStatusUpdateDto dto = new ClaimStatusUpdateDto(ClaimStatus.REJECTED,
            "email@example.com", "Reason");
        mockUpdateClaimStatus(1, dto.status(), dto.rejectionReason());

        // Act
        service.updateClaimStatusWithOutbox(claimId, dto);

        // Assert
        verify(repository).updateClaimStatus(dto.status(), dto.rejectionReason(), claimId);
        verify(outboxService).createOutboxEvent(
            new ClaimNewStatusEvent(claimId, dto.status(), dto.email(), dto.rejectionReason()),
            "claim_status_changed_topic"
        );
    }

    @Test
    @DisplayName("Выбрасывает ClaimNotFoundException при обновлении статуса несуществующего заявления")
    void shouldThrowWhenUpdateStatusOfNonExistingClaim() {
        // Arrange
        ClaimStatusUpdateDto dto = new ClaimStatusUpdateDto(ClaimStatus.APPROVED,
            "email@example.com", null);
        mockUpdateClaimStatus(0, dto.status(), dto.rejectionReason());

        // Act & Assert
        assertThatThrownBy(() -> service.updateClaimStatusWithOutbox(claimId, dto))
            .isInstanceOf(ClaimNotFoundException.class)
            .hasMessage(MessageFormat.format(ExceptionMessage.CLAIM_NOT_FOUND_BY_ID, claimId));

        verify(outboxService, never()).createOutboxEvent(any(), any());
    }

    @Test
    @DisplayName("rejectClaim() Выбрасывает ClaimNotFoundException при обновлении статуса заявления по несуществующему UUID")
    void shouldThrowClaimNotFoundExceptionWhenUpdateStatusOfNonExistingClaimUUID() {
        //Arrange

        ClaimRejectStatusDto testRejectionDTO = new ClaimRejectStatusDto("Test negative rejection");

        assertThatThrownBy(() -> service.rejectClaim(invalidId, testRejectionDTO))
            .isInstanceOf(ClaimNotFoundException.class)
            .hasMessage(MessageFormat.format(ExceptionMessage.CLAIM_NOT_FOUND_BY_ID, invalidId));

        verify(outboxService, never()).createOutboxEvent(any(), any());


    }

    @Test
    @DisplayName("rejectClaim() Публикует ивент при успешном обновлении статуса")
    void shouldPublishEventAndUpdateStatusToRejected() {

        var dto = new ClaimRejectStatusDto("Test positive rejection");

        when(repository.updateClaimStatus(
            eq(ClaimStatus.REJECTED),
            eq(dto.reasonForRejection()),
            eq(claimId)
        )).thenReturn(1);

        ArgumentCaptor<ClaimStatusChangedEvent> eventCaptor =
            ArgumentCaptor.forClass(ClaimStatusChangedEvent.class);

        // ACT
        service.rejectClaim(claimId, dto);

        // ASSERT
        verify(repository).updateClaimStatus(
            eq(ClaimStatus.REJECTED), eq(dto.reasonForRejection()), eq(claimId));

        verify(eventPublisher).publishEvent(eventCaptor.capture());
        var event = eventCaptor.getValue();
        assertThat(event.claimId()).isEqualTo(claimId);
        assertThat(event.claimStatus()).isEqualTo(ClaimStatus.REJECTED);
    }

    @Test
    @DisplayName("approveClaim() Выбрасывает ClaimNotFoundException при обновлении статуса заявления по несуществующему UUID")
    void shouldThrowClaimNotFoundExceptionWhenUpdateStatusOfNotExistingClaimUUID() {

        assertThatThrownBy(() -> service.approveClaim(invalidId))
            .isInstanceOf(ClaimNotFoundException.class)
            .hasMessage(MessageFormat.format(ExceptionMessage.CLAIM_NOT_FOUND_BY_ID, invalidId));

        verify(outboxService, never()).createOutboxEvent(any(), any());
    }

    @Test
    @DisplayName("approveClaim() Публикует ивент при успешном обновлении статуса")
    void shouldPublishEventAndUpdateStatusToApproved() {

        when(repository.updateClaimStatus(
            eq(ClaimStatus.APPROVED),
            eq(null),
            eq(claimId)
        )).thenReturn(1);

        ArgumentCaptor<ClaimStatusChangedEvent> eventCaptor =
            ArgumentCaptor.forClass(ClaimStatusChangedEvent.class);

        // ACT
        service.approveClaim(claimId);

        // ASSERT
        verify(repository).updateClaimStatus(
            eq(ClaimStatus.APPROVED), eq(null), eq(claimId));

        verify(eventPublisher).publishEvent(eventCaptor.capture());
        var event = eventCaptor.getValue();
        assertThat(event.claimId()).isEqualTo(claimId);
        assertThat(event.claimStatus()).isEqualTo(ClaimStatus.APPROVED);
    }
}
