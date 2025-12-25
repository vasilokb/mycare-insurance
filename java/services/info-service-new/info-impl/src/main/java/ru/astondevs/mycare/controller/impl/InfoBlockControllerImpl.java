package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import com.fasterxml.jackson.core.JsonProcessingException;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.InfoBlockController;
import ru.astondevs.mycare.dto.request.BlockRequestDto;
import ru.astondevs.mycare.dto.response.BlockResponseCreatedDto;
import ru.astondevs.mycare.dto.response.BlockResponseDto;
import ru.astondevs.mycare.model.entity.Block;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.service.InfoBlockService;
import ru.astondevs.mycare.service.OutboxPublisher;

/**
 * Контроллер для {@linkplain  Block} управления информацией о блокировках
 *
 * @author Igor Borzenkov
 */
@Slf4j
@RestController
@RequiredArgsConstructor
public class InfoBlockControllerImpl implements InfoBlockController {

    private final InfoBlockService infoBlockService;
    private final OutboxPublisher outboxPublisher;

    @Override
    public Page<BlockResponseDto> getAllBlocks(BlockStatus blockStatus, String shortName,
        LocalDate dateFrom, LocalDate dateTo, Pageable pageable) {
        log.info("запрос на получение всех блокировок с сортировкой и пагинацией",
            keyValue("blockStatus", blockStatus),
            keyValue("shortName", shortName),
            keyValue("dateFrom", dateFrom),
            keyValue("dateTo", dateTo),
            keyValue("pageable", pageable));
        return infoBlockService.getAllBlocks(blockStatus, shortName, dateFrom, dateTo, pageable);
    }

    @Override
    public ResponseEntity<String> publishNow() {
        outboxPublisher.publishOutboxEvents();
        log.info("запрос для немедленного запуска публикации Outbox-событий в Kafka.");
        return ResponseEntity.ok("Outbox events published");
    }

    @Override
    public BlockResponseCreatedDto handleBlockOperation(BlockRequestDto blockRequestDto)
        throws JsonProcessingException {
        log.info("запрос на добавление записи о блоктровке",
            keyValue("userId", blockRequestDto.userId()),
            keyValue("feedbackId", blockRequestDto.feedbackId()),
            keyValue("moderatorId", blockRequestDto.moderatorId().toString()),
            keyValue("blockStatus", blockRequestDto.blockStatus().toString()),
            keyValue("blockReason", blockRequestDto.blockReason()),
            keyValue("blockingPeriod", blockRequestDto.blockingPeriod()));
        return infoBlockService.handleBlockOperation(blockRequestDto);
    }
}
