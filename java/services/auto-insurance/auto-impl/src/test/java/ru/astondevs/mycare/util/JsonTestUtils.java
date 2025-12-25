package ru.astondevs.mycare.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class JsonTestUtils {

    public static String loadJson(String resourcePath) throws IOException {
        try (InputStream inputStream = JsonTestUtils.class.getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IOException("Resource not found: " + resourcePath);
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    public static String prepareRequest(String template, String... replacements) {
        String result = template;
        for (int i = 0; i < replacements.length; i += 2) {
            String placeholder = "{{" + replacements[i] + "}}";
            result = result.replace(placeholder, replacements[i + 1]);
        }
        return result;
    }
}