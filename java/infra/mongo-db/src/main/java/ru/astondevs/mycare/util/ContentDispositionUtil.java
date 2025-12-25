package ru.astondevs.mycare.util;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import lombok.experimental.UtilityClass;

/**
 * Утилитный класс для работы с CONTENT_DISPOSITION
 *
 * @author Artyom Karpuk
 */
@UtilityClass
public class ContentDispositionUtil {

    /**
     * Метод преобразует значение для CONTENT_DISPOSITION таким образом, чтобы кириллица тоже
     * считывалась
     *
     * @param fileName имя файла
     * @return готовое значение для CONTENT_DISPOSITION
     */
    public static String encodeFileName(String fileName) {
        return "attachment; filename*=UTF-8''" + URLEncoder.encode(fileName, StandardCharsets.UTF_8)
            .replaceAll("\\+", "%20");
    }
}
