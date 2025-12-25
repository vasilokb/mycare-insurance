package ru.astondevs.mycare.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.exception.SerializationException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
/**
 * @author Ivan Sakharov
 * @since 10/14/2025
 */
@ExtendWith(MockitoExtension.class)
public class MapperServiceImplTest {

    @Mock
    ObjectMapper objectMapper;

    @InjectMocks
    MapperServiceImpl mapperService;

    static class Dto {
    }

    private final Dto dto = new Dto();


    @Test
    @DisplayName("mapPayload: успешная сериализация — возвращает строку JSON от ObjectMapper")
    void mapPayload_success() throws Exception {

        when(objectMapper.writeValueAsString(dto)).thenReturn("{\"f\":\"x\"}");

        String json = mapperService.mapPayload(dto, Dto.class);

        assertEquals("{\"f\":\"x\"}", json);
        verify(objectMapper).writeValueAsString(dto);
        verifyNoMoreInteractions(objectMapper);
    }

    @Test
    @DisplayName("mapPayload: ObjectMapper кидает JsonProcessingException → бросаем SerializationException")
    void mapPayload_failure_throwsSerializationException() throws Exception {

        doThrow(new JsonProcessingException("boom") { })
            .when(objectMapper).writeValueAsString(any());

        SerializationException ex = assertThrows(
            SerializationException.class,
            () -> mapperService.mapPayload(dto, Dto.class)
        );
        assertEquals("Ошибка сериализации", ex.getMessage());
        verify(objectMapper).writeValueAsString(dto);
    }

    @Test
    @DisplayName("mapPayload: если передан null — отдаёт \"null\" (поведение Jackson)")
    void mapPayload_nullInput_returnsStringNull() throws Exception {

        when(objectMapper.writeValueAsString(null)).thenReturn("null");

        String json = mapperService.mapPayload(null, Object.class);

        assertEquals("null", json);
        verify(objectMapper).writeValueAsString(null);
    }
}

