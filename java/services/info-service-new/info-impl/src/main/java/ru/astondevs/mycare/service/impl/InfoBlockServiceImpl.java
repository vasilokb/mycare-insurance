package ru.astondevs.mycare.service.impl;


import static ru.astondevs.mycare.util.ExceptionMessage.EXCEPTION_MESSAGE_PATTERN;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.dto.KafkaBlockUserDto;
import ru.astondevs.mycare.dto.request.BlockRequestDto;
import ru.astondevs.mycare.dto.response.BlockResponseCreatedDto;
import ru.astondevs.mycare.dto.response.BlockResponseDto;
import ru.astondevs.mycare.exception.FeedbackNotFoundException;
import ru.astondevs.mycare.exception.ModeratorNotFoundException;
import ru.astondevs.mycare.kafka.service.KafkaSender;
import ru.astondevs.mycare.mapper.BlockMapper;
import ru.astondevs.mycare.model.entity.Block;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.model.entity.Moderator;
import ru.astondevs.mycare.model.entity.OutboxEvent;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.EventType;
import ru.astondevs.mycare.repository.InfoBlockRepository;
import ru.astondevs.mycare.repository.InfoFeedbackRepository;
import ru.astondevs.mycare.repository.InfoModeratorRepository;
import ru.astondevs.mycare.repository.OutboxEventRepository;
import ru.astondevs.mycare.service.InfoBlockService;
import ru.astondevs.mycare.service.MapperService;
import ru.astondevs.mycare.util.ExceptionMessage;

@Slf4j
@Service
@RequiredArgsConstructor
public class InfoBlockServiceImpl implements InfoBlockService {

    private final InfoBlockRepository infoBlockRepository;
    private final BlockMapper blockMapper;
    private final InfoModeratorRepository infoModeratorRepository;
    private final InfoFeedbackRepository infoFeedbackRepository;
    private final OutboxEventRepository outboxEventRepository;
    private final MapperService mapperService;
    private final KafkaSender kafkaSender;


    @Value("${mycare.kafka.producer.topicNames.block}")
    private String blockTopic;

    /**
     * Получает все блокировки на отдельной странице с возможностью фильтрации и пагинации
     *
     * @return Page DTO всех блокировок
     */


    @Override
    @Transactional(readOnly = true)
    public Page<BlockResponseDto> getAllBlocks(
        BlockStatus blockStatus,
        String shortNamePart,
        LocalDate dateFrom,
        LocalDate dateTo,
        Pageable pageable
    ) {
        Specification<Block> spec = buildSpecification(blockStatus, shortNamePart, dateFrom,
            dateTo);

        return infoBlockRepository.findAll(spec, pageable)
            .map(blockMapper::toBlockResponseDto);
    }

    /**
     * Создает динамический запрос для фильтрации блокировок на основе переданных параметров
     * blockStatus, shortNamePart, dateFrom, dateTo
     *
     * @return Создает спецификацию для JPA Criteria API, которая будет использоваться в запросе к
     * БД.
     */

    private Specification<Block> buildSpecification(
        BlockStatus blockStatus,
        String shortNamePart,
        LocalDate dateFrom,
        LocalDate dateTo) {
        return (root, query, cb) -> {
            List<Predicate> predicateList = new ArrayList<>();

            predicateList.add(cb.equal(root.get("blockStatus"), blockStatus));

            if (shortNamePart != null && !shortNamePart.isBlank()) {
                Join<Block, Feedback> feedbackJoin = root.join("feedback", JoinType.LEFT);
                String pattern = "%" + shortNamePart.toLowerCase() + "%";
                predicateList.add(cb.like(cb.lower(feedbackJoin.get("shortName")), pattern));
            }
            if (dateFrom != null) {
                LocalDateTime startDate = dateFrom.atStartOfDay();
                predicateList.add(
                    cb.greaterThanOrEqualTo(root.get("operationDateTime"), startDate));
            }
            if (dateTo != null) {
                LocalDateTime endDate = dateTo.atTime(LocalTime.MAX);
                predicateList.add(cb.lessThanOrEqualTo(root.get("operationDateTime"), endDate));
            }

            return cb.and(predicateList.toArray(new Predicate[0]));
        };
    }

    /**
     * InSr - 13 Добавление записи о блокировке
     */
    @Override
    @Transactional
    public BlockResponseCreatedDto handleBlockOperation(BlockRequestDto dto) {
        Block block = blockMapper.dtoToEntity(dto);

        Moderator moderator = infoModeratorRepository.findByUserId(dto.moderatorId())
            .orElseThrow(() -> new ModeratorNotFoundException(
                MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.MODERATOR_NOT_FOUND,
                    dto.moderatorId().toString())));
        block.setModerator(moderator);

        if (dto.feedbackId() != null) {
            Feedback feedback = infoFeedbackRepository.findByFeedbackId(dto.feedbackId())
                .orElseThrow(() -> new FeedbackNotFoundException(
                    MessageFormat.format(EXCEPTION_MESSAGE_PATTERN, ExceptionMessage.FEEDBACKS_NOT_FOUND,
                        dto.feedbackId())));
            block.setFeedback(feedback);
        }

        infoBlockRepository.saveAndFlush(block);

        BlockResponseCreatedDto responseDto = blockMapper.toBlockResponseCreatedDto(block);
        String payload = mapperService.mapPayload(responseDto, BlockResponseCreatedDto.class);

        OutboxEvent event = OutboxEvent.builder()
            .aggregateId(block.getBlockId())
            .aggregateType("BLOCK")
            .eventType(EventType.BLOCK_CREATED_EVENT.getValue())
            .eventPayload(payload)
            .createdAt(LocalDateTime.now())
            .processed(false)
            .build();

        outboxEventRepository.save(event);

        try {
            KafkaBlockUserDto kafkaMessage = new KafkaBlockUserDto(
                block.getBlockId().toString(), payload, block.getBlockingPeriod().toString(),
                block.getOperationDateTime(),
                block.getUserId(), block.getBlockStatus().toString());
            kafkaSender.sendSync(blockTopic, kafkaMessage);

            event.setProcessed(true);
            event.setProcessedAt(LocalDateTime.now());
            outboxEventRepository.save(event);

        } catch (Exception e) {
            log.error("Ошибка при отправке Kafka-сообщения", e);
        }
        return responseDto;
    }
}


