package ru.astondevs.mycare.utils;

/**
 * DTO для представления ошибок API в JSON-формате.
 * <p>
 * Этот record используется для стандартизации ответов об ошибках в микросервисах и Gateway.
 * Содержит основные поля для описания ошибки: код, статус, заголовок и детали.
 * <p>
 *
 * @param code   HTTP-код ошибки (например, 401, 403)
 * @param status строковый статус ошибки (например, "UNAUTHORIZED")
 * @param title  краткий заголовок ошибки
 * @param detail подробное описание ошибки
 * @author Александр Зуев
 * @since 1.0
 */
public record ErrorResponseDto(int code, String status, String title, String detail) {

}
