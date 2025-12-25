package ru.astondevs.mycare.service.impl;

import java.text.MessageFormat;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;
import ru.astondevs.mycare.dto.request.AutoClaimCreationRequestDto;
import ru.astondevs.mycare.dto.request.ClaimRejectStatusDto;
import ru.astondevs.mycare.dto.response.AutoClaimCreationResponseDto;
import ru.astondevs.mycare.dto.response.AutoClaimInfoResponseDto;
import ru.astondevs.mycare.exception.ClaimNotFoundException;
import ru.astondevs.mycare.kafka.dto.ClaimNewStatusEvent;
import ru.astondevs.mycare.kafka.dto.ClaimStatusChangedEvent;
import ru.astondevs.mycare.kafka.dto.ClaimStatusUpdateDto;
import ru.astondevs.mycare.kafka.properties.KafkaProperties;
import ru.astondevs.mycare.mapper.AutoInsuranceClaimMapper;
import ru.astondevs.mycare.model.entity.AutoInsuranceClaim;
import ru.astondevs.mycare.model.enums.ClaimStatus;
import ru.astondevs.mycare.outbox.OutboxService;
import ru.astondevs.mycare.repository.AutoInsuranceClaimRepository;
import ru.astondevs.mycare.service.AutoInsuranceClaimService;
import ru.astondevs.mycare.service.chain.claim.creation.ClaimCreationChainPart;
import ru.astondevs.mycare.service.chain.claim.creation.dto.AutoClaimCreationChainDto;
import ru.astondevs.mycare.util.ExceptionMessage;

/**
 * Реализация интерфейса {@linkplain AutoInsuranceClaimService}. Предоставляет методы для работы с
 * заявками на получение страховой выплаты
 *
 * @author Mikhail Snikhovskii
 */
@Service
@RequiredArgsConstructor
public class AutoInsuranceClaimServiceImpl implements AutoInsuranceClaimService {

    private final AutoInsuranceClaimRepository autoClaimRepository;
    private final AutoInsuranceClaimMapper mapper;
    private final List<ClaimCreationChainPart> claimCreationChainParts;
    private final ApplicationEventPublisher eventPublisher;
    private final KafkaProperties kafkaProperties;
    private final OutboxService outboxService;

    /**
     * Создает заявление на получение страховой выплаты
     *
     * @param requestDto       DTO, содержащее информацию из запроса на создание заявки на получение
     *                         страховой выплаты
     * @param documentFileList Файл, содержащий документ
     * @return AutoClaimCreationResponseDto DTO, содержащее идентификатор созданной заявки на
     * получение страховой выплаты
     */
    @Transactional
    public AutoClaimCreationResponseDto create(AutoClaimCreationRequestDto requestDto,
        List<MultipartFile> documentFileList) {

        AutoClaimCreationChainDto processDto = new AutoClaimCreationChainDto();
        processDto.setRequestDto(requestDto);
        processDto.setDocumentFileList(documentFileList);

        for (ClaimCreationChainPart part : claimCreationChainParts) {
            part.process(processDto);
        }
        outboxService.createOutboxEvent(mapper.mapToNewInsuranceMessage(
                processDto.getClaim()),
            kafkaProperties.getProducer().getTopicNames().get("auto_insurance_claim_created")
        );
        return new AutoClaimCreationResponseDto(processDto.getClaim().getClaimId());
    }

    /**
     * Предоставляет подробную информацию о заявке на получение страховой выплаты
     *
     * @param claimId идентификатор запрашиваемой заявки
     * @return AutoClaimInfoResponseDto DTO, содержащий подробную информацию о заявке
     */
    @Transactional(readOnly = true)
    public AutoClaimInfoResponseDto getClaimInfoById(UUID claimId) {

        AutoInsuranceClaim claim = autoClaimRepository.findByIdWithDocuments(claimId)
            .orElseThrow(() -> new ClaimNotFoundException(
                    MessageFormat.format(
                        ExceptionMessage.CLAIM_NOT_FOUND_BY_ID, claimId
                    )
                )
            );

        return mapper.toDto(claim);
    }

    /**
     * Отклоняет заявку на получение страховой выплаты по результатам ее рассмотрения. Происходит
     * обновление статуса заявки на REJECTED. При успешной операции публикуется ивент для отправки
     * соответствующего сообщения в Кафку
     *
     * @param claimId    идентификатор заявки на получение страховой выплаты
     * @param requestDto ДТО с информацией о результате рассмотрения заявки
     */
    @Transactional
    public void rejectClaim(UUID claimId, ClaimRejectStatusDto requestDto) {
        int affectedRows = autoClaimRepository.updateClaimStatus(
            ClaimStatus.REJECTED, requestDto.reasonForRejection(), claimId);

        if (affectedRows == 0) {
            throw new ClaimNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.CLAIM_NOT_FOUND_BY_ID, claimId
                )
            );
        } else {
            eventPublisher.publishEvent(new ClaimStatusChangedEvent(claimId, ClaimStatus.REJECTED));
        }
    }

    /**
     * Одобряет заявку на получение страховой выплаты по результатам ее рассмотрения. Происходит
     * обновление статуса заявки на APPROVED. При успешной операции публикуется ивент для отправки
     * соответствующего сообщения в Кафку
     *
     * @param claimId идентификатор заявки на получение страховой выплаты
     */
    @Transactional
    public void approveClaim(UUID claimId) {
        int affectedRow = autoClaimRepository.updateClaimStatus(ClaimStatus.APPROVED, null,
            claimId);
        if (affectedRow == 0) {
            throw new ClaimNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.CLAIM_NOT_FOUND_BY_ID, claimId
                )
            );
        }
        eventPublisher.publishEvent(new ClaimStatusChangedEvent(claimId, ClaimStatus.APPROVED));
    }

    /**
     * Метод для возврата коллекции заявок по идентификатору пользователя
     *
     * @param individualId идентификатор пользователя
     * @return коллекция List<AutoClaimInfoResponseDto>, содержащая список заявок пользователя
     */
    @Transactional(readOnly = true)
    public List<AutoClaimInfoResponseDto> getClaimByIndividualId(UUID individualId) {

        List<AutoInsuranceClaim> claims = autoClaimRepository.findByIndividualId(individualId);
        if (CollectionUtils.isEmpty(claims)) {
            throw new ClaimNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.CLAIMS_NOT_FOUND_BY_INDIVIDUAL_ID, individualId
                )
            );
        }
        return mapper.toDtoList(claims);
    }

    /**
     * Одобряет или отклоняет заявку на получение страховой выплаты по результатам ее рассмотрения.
     * Происходит обновление статуса заявки на APPROVED или REJECTED. При успешной операции событие
     * сохраняется в таблицу outbox и отправляется в Кафку
     *
     * @param claimId идентификатор заявки на получение страховой выплаты
     */
    @Transactional
    public void updateClaimStatusWithOutbox(UUID claimId, ClaimStatusUpdateDto statusUpdateDto) {
        int affectedRows = autoClaimRepository.updateClaimStatus(statusUpdateDto.status(),
            statusUpdateDto.rejectionReason(), claimId);

        if (affectedRows == 0) {
            throw new ClaimNotFoundException(
                MessageFormat.format(
                    ExceptionMessage.CLAIM_NOT_FOUND_BY_ID, claimId
                )
            );
        }

        outboxService.createOutboxEvent(
            new ClaimNewStatusEvent(claimId, statusUpdateDto.status(), statusUpdateDto.email(),
                statusUpdateDto.rejectionReason()),
            kafkaProperties.getProducer().getTopicNames().get("claim_status_changed")
        );
    }
}
