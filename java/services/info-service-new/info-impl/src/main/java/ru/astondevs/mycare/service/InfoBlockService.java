package ru.astondevs.mycare.service;


import com.fasterxml.jackson.core.JsonProcessingException;
import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.astondevs.mycare.dto.request.BlockRequestDto;
import ru.astondevs.mycare.dto.response.BlockResponseCreatedDto;
import ru.astondevs.mycare.dto.response.BlockResponseDto;

import ru.astondevs.mycare.model.enums.BlockStatus;

/**
 * Реализация сервиса для {@linkplain BlockResponseDto}
 */
public interface InfoBlockService {

    /**
     * Получение всех блокировок с пагинацией
     *
     * @return список всех блокировок
     */
    Page<BlockResponseDto> getAllBlocks(
        BlockStatus blockStatus,
        String shortNamePart,
        LocalDate dateFrom,
        LocalDate dateTo,
        Pageable pageable);

    /**
     * Обрабатывает операцию блокировки пользователя:
     * <ul>
     *     <li>Создаёт сущность Block из DTO.</li>
     *     <li>Находит соответствующего модератора и, при наличии, отзыв.</li>
     *     <li>Сохраняет блокировку в базу данных.</li>
     *     <li>Формирует ответный DTO.</li>
     *     <li>Сериализует ответ и сохраняет его как Outbox-событие.</li>
     *     <li>Пытается синхронно отправить сообщение в Kafka.</li>
     *     <li>Если отправка успешна — помечает событие как обработанное.</li>
     *     <li>В случае ошибки отправки сообщение остаётся необработанным для дальнейшего ретрая.</li>
     * </ul>
     *
     * <p>
     * Метод аннотирован как {@code @Transactional}, что означает участие всех шагов в одной транзакции:
     * если происходит исключение до фиксации, все изменения откатываются.
     * </p>
     *
     * @param dto входной объект {@link BlockRequestDto}, содержащий параметры блокировки
     * @return объект {@link BlockResponseCreatedDto}, содержащий информацию о созданной блокировке
     * @throws RuntimeException если произошла ошибка сериализации данных в JSON
     */
    
    BlockResponseCreatedDto handleBlockOperation(BlockRequestDto dto)
        throws JsonProcessingException;


}
