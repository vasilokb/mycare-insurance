package ru.astondevs.mycare.converter;

import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;

/**
 * Класс для получения данных из json файла
 * 
 * @author Artem Kondratovich
 */
@Component
@RequiredArgsConstructor
public class JsonParser {

    /**
     * Маппер для работы с json файлами
     */
    private final ObjectMapper mapper;

    /**
     * Метод получения значения из json по заданному полю
     * @param json Json для парсинга
     * @param field Имя поля для получения значения
     * @return String искомое значение
     */
    public String getValue(String json, String field) {
        try {
            JsonNode node = mapper.readTree(json);
            return node.get(field).asText();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
