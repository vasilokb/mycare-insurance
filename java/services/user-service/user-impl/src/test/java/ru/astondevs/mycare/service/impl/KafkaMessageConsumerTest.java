package ru.astondevs.mycare.service.impl;


import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowableOfType;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.time.Duration;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.dto.KafkaBlockUserDto;
import ru.astondevs.mycare.exception.UserNotFoundException;
import ru.astondevs.mycare.kafka.KafkaMessageConsumer;
import ru.astondevs.mycare.model.entity.User;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.BlockingPeriod;
import ru.astondevs.mycare.repository.UserRepository;
import ru.astondevs.mycare.service.UserService;
import ru.astondevs.mycare.utils.dto.request.KafkaBlockUserDtoRequestDtoUtil;

class KafkaMessageConsumerTest {

    private KafkaMessageConsumer kafkaMessageConsumer;
    private UserService userService;
    private StringRedisTemplate redisTemplate;
    private UserRepository userRepository;
    private ValueOperations<String, String> valueOps;

    @BeforeEach
    void setup() {
        userService = mock(UserService.class);
        redisTemplate = mock(StringRedisTemplate.class);
        userRepository = mock(UserRepository.class);
        valueOps = mock(ValueOperations.class);

        when(redisTemplate.opsForValue()).thenReturn(valueOps);

        kafkaMessageConsumer = new KafkaMessageConsumer(userService, redisTemplate, userRepository);
    }

    @Test
    @DisplayName("Пропустить обработку, если ключ уже существует в Redis")
    void shouldSkipProcessingIfKeyAlreadyExists() {
        String key = "test-key";
        KafkaBlockUserDto dto = KafkaBlockUserDtoRequestDtoUtil.getKafkaBlockUserDto(
            UUID.randomUUID());

        when(redisTemplate.hasKey("dedup:block:" + key)).thenReturn(true);

        kafkaMessageConsumer.listen(dto, key);

        verifyNoInteractions(userService);
        verifyNoInteractions(userRepository);
    }

    @Test
    @DisplayName("Пропустить обработку, если Redis setIfAbsent вернул false")
    void shouldSkipProcessingIfSetIfAbsentFails() {
        String key = "test-key";
        KafkaBlockUserDto dto = KafkaBlockUserDtoRequestDtoUtil.getKafkaBlockUserDto(
            UUID.randomUUID());

        when(redisTemplate.hasKey("dedup:block:" + key)).thenReturn(false);
        when(valueOps.setIfAbsent("dedup:block:" + key, "1", Duration.ofMinutes(10)))
            .thenReturn(
                false);

        kafkaMessageConsumer.listen(dto, key);

        verifyNoInteractions(userService);
        verifyNoInteractions(userRepository);
    }

    @Test
    @DisplayName("Выбросить исключение, если пользователь не найден")
    void shouldThrowIfUserNotFound() {
        String key = "test-key";
        UUID userId = UUID.randomUUID();
        KafkaBlockUserDto dto = KafkaBlockUserDtoRequestDtoUtil.getKafkaBlockUserDto(userId);

        when(redisTemplate.hasKey("dedup:block:" + key)).thenReturn(false);
        when(valueOps.setIfAbsent("dedup:block:" + key, "1", Duration.ofMinutes(10)))
            .thenReturn(
                true);
        when(redisTemplate.hasKey(anyString())).thenReturn(false);
        when(valueOps.setIfAbsent(anyString(), anyString(), any())).thenReturn(true);

        UserNotFoundException ex = catchThrowableOfType(() -> kafkaMessageConsumer.listen(dto, key),
            UserNotFoundException.class);

        assertThat(ex.getStatus()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    @DisplayName("Обработать валидное Kafka-сообщение и вызвать блокировку пользователя")
    void shouldProcessValidKafkaMessage() {
        String key = "test-key";
        UUID userId = UUID.randomUUID();
        User user = new User();
        KafkaBlockUserDto dto = KafkaBlockUserDtoRequestDtoUtil.getKafkaBlockUserDto(userId);

        when(redisTemplate.hasKey("dedup:block:" + key)).thenReturn(false);
        when(valueOps.setIfAbsent("dedup:block:" + key, "1", Duration.ofMinutes(10))).thenReturn(
            true);
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        kafkaMessageConsumer.listen(dto, key);

        verify(userService).handleBlockStatusChangeByUserId(userId, BlockStatus.BLOCK,
            BlockingPeriod.MONTH, user);
    }


}
