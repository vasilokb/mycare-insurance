package ru.astondevs.mycare.util;

import lombok.experimental.UtilityClass;

/**
 * Описание сообщений об ошибках для исключений.
 * <p>
 * Определяет текстовые сообщения для различных исключительных ситуаций.
 *
 * @author Artyom Karpuk
 */
@UtilityClass
public class ExceptionMessage {

    public final String FILE_NOT_FOUND_BY_ID = "Файл с идентификатором %s не найден.";
    public final String FILE_ABSOLUTELY_NOT_FOUND_BY_ID = "Ни один файл не найден";
}
