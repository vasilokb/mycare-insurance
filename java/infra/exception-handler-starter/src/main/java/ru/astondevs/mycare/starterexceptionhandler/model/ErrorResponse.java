package ru.astondevs.mycare.starterexceptionhandler.model;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Класс-рекорд для стандартизированного HTTP-ответа об ошибке.
 * <p>
 * Используется для предоставления клиенту единообразного и информативного
 * ответа при возникновении исключений. Благодаря {@link JsonInclude},
 * поля с null-значениями не будут включаться в итоговый JSON-ответ.
 *
 * @param status  строковое представление HTTP-статуса (например, "BAD_REQUEST").
 * @param code    числовой код HTTP-статуса (например, 400).
 * @param title   краткое описание типа ошибки.
 * @param detail  подробное описание ошибки, предназначенное для разработчика.
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
    String status,
    int code,
    String title,
    String detail
) {}
