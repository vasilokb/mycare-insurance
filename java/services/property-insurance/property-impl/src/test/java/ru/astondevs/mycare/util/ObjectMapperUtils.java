package ru.astondevs.mycare.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.FileNotFoundException;
import java.io.InputStream;
import lombok.SneakyThrows;
import lombok.experimental.UtilityClass;

@UtilityClass
public final class ObjectMapperUtils {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
        .registerModule(new JavaTimeModule());

    @SneakyThrows
    public static <T> T getObject(String resourceName, Class<T> clazz) {
        try (InputStream inputStream = ObjectMapperUtils.class.getClassLoader()
            .getResourceAsStream(resourceName)) {
            if (inputStream == null) {
                throw new FileNotFoundException(
                    "Resource file " + resourceName + " not found.");
            }
            return OBJECT_MAPPER.readValue(inputStream, clazz);
        }
    }
}
