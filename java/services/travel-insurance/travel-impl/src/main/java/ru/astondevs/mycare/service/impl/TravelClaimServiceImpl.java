package ru.astondevs.mycare.service.impl;

import static ru.astondevs.mycare.util.constants.ConstantsUtil.EXCEPTION_MESSAGE_PATTERN;

import java.text.MessageFormat;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import ru.astondevs.mycare.dto.request.TravelClaimRejectStatusDto;
import ru.astondevs.mycare.dto.request.TravelClaimRequest;
import ru.astondevs.mycare.dto.request.TravelClaimUpdateStatusDto;
import ru.astondevs.mycare.dto.response.CreateClaimResponse;
import ru.astondevs.mycare.dto.response.TravelClaimResponseDto;
import ru.astondevs.mycare.exception.ApplicationException;
import ru.astondevs.mycare.exception.ClaimNotFoundException;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;
import ru.astondevs.mycare.kafka.dto.TravelClaimOutboxEventDto;
import ru.astondevs.mycare.mapper.TravelClaimMapper;
import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.repository.TravelClaimRepository;
import ru.astondevs.mycare.service.OutboxService;
import ru.astondevs.mycare.service.TravelClaimService;
import ru.astondevs.mycare.service.chain.claim.TravelClaimCreateChainPart;
import ru.astondevs.mycare.service.chain.dto.ClaimCreateProcessDto;
import ru.astondevs.mycare.util.constants.ExceptionMessage;

/**
 * Реализация сервиса для {@linkplain TravelClaim заявлений на страховую выплату}
 *
 * @author Nazar Darveh
 */
@Service
@RequiredArgsConstructor
public class TravelClaimServiceImpl implements TravelClaimService {

    private final List<TravelClaimCreateChainPart> createChainParts;
    private final TravelClaimRepository repository;
    private final TravelClaimMapper travelClaimMapper;
    private final OutboxService outboxService;

    /**
     * Метод для добавления нового заявления на страховую выплату
     *
     * @param travelClaimRequest данные для создания заявления
     */
    @Transactional
    public CreateClaimResponse create(TravelClaimRequest travelClaimRequest) {
        ClaimCreateProcessDto createProcessDto = new ClaimCreateProcessDto();
        createProcessDto.setTravelClaimRequest(travelClaimRequest);
        for (TravelClaimCreateChainPart chainPart : createChainParts) {
            chainPart.process(createProcessDto);
        }
        if (CollectionUtils.isEmpty(travelClaimRequest.documents())) {
            throw new IllegalArgumentException(
                ExceptionMessage.TRAVEL_CLAIM_IS_EMPTY.getDescription());
        }
        return new CreateClaimResponse(createProcessDto.getTravelClaim().getTravelClaimId());
    }

    /**
     * TODO будем переделан на эндпоинт по отклонения заявки
     * Обновление информации по заявлению на страховую выплату сотрудником
     *
     * @param travelClaimId              id заявления
     * @param travelClaimUpdateStatusDto данные заявки
     */
    @Transactional
    public void updateClaimStatus(UUID travelClaimId,
        TravelClaimUpdateStatusDto travelClaimUpdateStatusDto) {
        int affectedRow = repository.updateStatusClaim(travelClaimId,
            travelClaimUpdateStatusDto.claimStatus(),
            travelClaimUpdateStatusDto.reasonForRejection());
        if (affectedRow == 0) {
            throw new ClaimNotFoundException(ExceptionMessage.CLAIM_NOT_FOUND
                .getDescription().formatted(travelClaimId));
        }
    }

    /**
     * Одобрение заявлению на страховую выплату сотрудником
     *
     * @param travelClaimId id заявления
     */
    @Transactional
    public void approveClaimStatus(UUID travelClaimId) {
        int affectedRow = repository.updateStatusClaim(travelClaimId, InsuranceStatus.APPROVED,
            null);

        if (affectedRow == 0) {
            throw new ClaimNotFoundException(
                ExceptionMessage.CLAIM_NOT_FOUND.getDescription().formatted(travelClaimId)
            );
        } else {
            try {
                // Создаем DTO для события
                KafkaMessageDto eventDto = new TravelClaimOutboxEventDto(
                    travelClaimId,
                    InsuranceStatus.APPROVED,
                    null // reason отсутствует при одобрении
                );

                // Сохраняем в Outbox через сервис
                outboxService.saveEvent(eventDto, InsuranceStatus.APPROVED);

            } catch (Exception e) {
                // Если сериализация внутри outboxService падает
                throw new ApplicationException(ExceptionMessage.OUTBOX_EVENT_SAVE_ERROR.getDescription());
            }
        }
    }

    /**
     * Отклонение заявлению на страховую выплату сотрудником.
     *
     * @param travelClaimId        ID заявления
     * @param claimRejectStatusDto DTO с причиной отказа
     * @throws ClaimNotFoundException    если заявление с данным ID не найдено
     * @throws ApplicationException в случае ошибки сериализации DTO для Outbox
     */
    @Transactional
    public void rejectClaimStatus(UUID travelClaimId,
        TravelClaimRejectStatusDto claimRejectStatusDto) {
        // Обновляем статус заявки и сохраняем причину отказа
        int affectedRow = repository.updateStatusClaim(
            travelClaimId,
            InsuranceStatus.REJECTED,
            claimRejectStatusDto.reasonForRejection()
        );

        if (affectedRow == 0) {
            throw new ClaimNotFoundException(
                ExceptionMessage.CLAIM_NOT_FOUND.getDescription().formatted(travelClaimId)
            );
        }

        try {
            // Создаем DTO для события
            KafkaMessageDto eventDto = new TravelClaimOutboxEventDto(
                travelClaimId,
                InsuranceStatus.REJECTED,
                claimRejectStatusDto.reasonForRejection()
            );

            // Сохраняем событие в Outbox через сервис
            outboxService.saveEvent(eventDto, InsuranceStatus.REJECTED);

        } catch (Exception e) {
            throw new ApplicationException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN,
                    ExceptionMessage.OUTBOX_EVENT_SAVE_ERROR,
                    travelClaimId));
        }
    }

    /**
     * Получает все заявления на выплату по Id пользователя с возможностью пагинации и сортировки по
     * дате.
     *
     * @return Page DTO всех заявлений на выплату по Id пользователя
     */
    @Override
    @Transactional(readOnly = true)
    public Page<TravelClaimResponseDto> getAllClaimsById(UUID individualId, Pageable pageable) {

        Page<TravelClaim> claimsById = repository.findByTravelAgreementTravelInsuranceIndividualId(
            individualId, pageable);
        if (claimsById.isEmpty()) {
            throw new ClaimNotFoundException(
                ExceptionMessage.CLAIMS_NOT_FOUND_BY_INDIVIDUAL_ID.getDescription()
                    .formatted(individualId));
        }
        return claimsById.map(travelClaimMapper::toDto);
    }

    /**
     * Получает все заявления на выплату по Id пользователя без пагинации и без сортировки
     * (отрисовывает фронт)
     *
     * @return Список DTO всех заявлений на выплату по Id пользователя
     */
    @Override
    @Transactional(readOnly = true)
    public List<TravelClaimResponseDto> getAllClaimsById(UUID individualId) {
        List<TravelClaim> claimsById = repository.findByTravelAgreementTravelInsuranceIndividualId(
            individualId);
        if (claimsById.isEmpty()) {
            throw new ClaimNotFoundException(
                ExceptionMessage.CLAIMS_NOT_FOUND_BY_INDIVIDUAL_ID.getDescription()
                    .formatted(individualId));
        }
        return claimsById.stream()
            .map(travelClaimMapper::toDto)
            .toList();
    }
}
