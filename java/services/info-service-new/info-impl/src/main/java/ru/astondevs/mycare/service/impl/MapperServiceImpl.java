package ru.astondevs.mycare.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.exception.SerializationException;
import ru.astondevs.mycare.service.MapperService;

@Service
@RequiredArgsConstructor
@Slf4j
public class MapperServiceImpl implements MapperService {
    private final ObjectMapper mapper;

    @Override
    public  <T> String mapPayload(T responseDto, Class<T> clazz) {
        try {
            return mapper.writeValueAsString(responseDto);
        } catch (JsonProcessingException e) {
            log.error("Ошибка сериализации {}: {}", clazz.getName(), e.getMessage());
            throw new SerializationException("Ошибка сериализации");
        }
    }
}
