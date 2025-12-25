package ru.astondevs.mycare.starterexceptionhandler.service.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.util.ClassUtils;
import java.util.Map;

/**
 * Внутренний утилитный класс для безопасной регистрации маппингов исключений.
 * <p>
 * Используется для работы с опциональными зависимостями (например, Spring Security),
 * классы которых могут отсутствовать в classpath приложения.
 *
 * @author Ivan Sergienko
 * @since 1.1.0
 */
@Slf4j
@UtilityClass
class ExceptionMappingUtils {

    /**
     * Пытается найти класс исключения по имени и добавить его в карту маппинга.
     * <p>
     * Метод использует Reflection для загрузки класса. Если класс не найден
     * (библиотека не подключена), операция молча пропускается с записью в DEBUG-лог.
     * Это предотвращает ошибки {@link NoClassDefFoundError} при старте приложения.
     *
     * @param map       карта маппинга, в которую нужно добавить запись.
     * @param className полное имя класса исключения (строкой).
     * @param status    HTTP-статус, который должен соответствовать этому исключению.
     */
    @SuppressWarnings("unchecked")
    static void safelyRegisterExceptionMapping(
        Map<Class<? extends Throwable>, HttpStatus> map,
        String className,
        HttpStatus status
    ) {
        try {
            if (ClassUtils.isPresent(className, null)) {

                Class<?> clazz = ClassUtils.forName(className, null);

                if (Throwable.class.isAssignableFrom(clazz)) {
                    map.put((Class<? extends Throwable>) clazz, status);
                }
            }
        } catch (Throwable t) {
            log.debug("Optional exception class not found or failed to load",
                keyValue("className", className)
            );
        }
    }
}
