package ru.astondevs.mycare.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.FileNotFoundException;
import java.io.InputStream;
import lombok.experimental.UtilityClass;

@UtilityClass
public class JsonObjectUtil {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public <T> T getObject(String jsonFile, Class<T> valueType) {
        try (InputStream inputStream = JsonObjectUtil.class.getClassLoader().getResourceAsStream(jsonFile)) {
            if (inputStream == null) {
                throw new FileNotFoundException(String.format("Resource file %s not found.", jsonFile));
            }
            return objectMapper.readValue(inputStream, valueType);
        }
        catch (Exception e) {
            throw new RuntimeException("Failed to read JSON file: " + jsonFile, e);
        }
    }
}
