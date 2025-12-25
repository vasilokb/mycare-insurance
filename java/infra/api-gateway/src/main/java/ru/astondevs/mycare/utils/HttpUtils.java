package ru.astondevs.mycare.utils;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import lombok.experimental.UtilityClass;
import org.springframework.http.server.reactive.ServerHttpRequest;
import reactor.core.publisher.Mono;

/**
 * Утилитарный класс для выполнения HTTP-операций.
 * <p>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@UtilityClass
public class HttpUtils {

    private static final String HEADER_X_FORWARDED_FOR = "X-Forwarded-For";
    private static final String HEADER_X_REAL_IP = "X-Real-IP";
    private static final String HEADER_UNKNOWN_IP = "unknown";

    /**
     * Определяет реальный IP-адрес клиента, учитывая возможные прокси-серверы и балансировщики
     * нагрузки.
     * <p>
     * Проверяет заголовки в следующем порядке: 1. {@code X-Forwarded-For} (наиболее
     * распространенный) 2. {@code X-Real-IP} 3. IP-адрес удаленного подключения из объекта
     * запроса.
     *
     * @param request объект входящего HTTP-запроса
     * @return Строка с наиболее вероятным IP-адресом клиента или "unknown", если определить не
     * удалось.
     */
    public static Mono<String> returnValidClientIp(ServerHttpRequest request) {
        return getIpFromHeader(request, HEADER_X_FORWARDED_FOR)
            .switchIfEmpty(getIpFromHeader(request, HEADER_X_REAL_IP))
            .switchIfEmpty(getIpFromRemoteAddress(request))
            .defaultIfEmpty(HEADER_UNKNOWN_IP);
    }

    /**
     * Извлекает IP-адрес из указанного заголовка HTTP-запроса.
     * <p>
     * Метод получает значение заголовка, фильтрует его на валидность IP-адреса и, если заголовок —
     * X-Forwarded-For, извлекает первый IP из списка. Возвращает Mono с IP-адресом или пустой Mono,
     * если IP не найден или не валиден.
     *
     * @param request    HTTP-запрос {@link ServerHttpRequest}
     * @param headerName имя заголовка (например, "X-Forwarded-For" или "X-Real-IP")
     * @return Mono с IP-адресом или пустой Mono
     */
    private static Mono<String> getIpFromHeader(ServerHttpRequest request, String headerName) {
        return Mono.justOrEmpty(request.getHeaders().getFirst(headerName))
            .filter(HttpUtils::isValidIp)
            .map(ip -> HEADER_X_FORWARDED_FOR.equals(headerName)
                ? extractFirstIp(ip)
                : ip);
    }

    /**
     * Извлекает первый IP-адрес из значения заголовка X-Forwarded-For.
     * <p>
     * X-Forwarded-For может содержать список IP-адресов, разделенных запятыми. Метод берет первый
     * IP из списка, удаляя пробелы.
     *
     * @param xForwardedForValue значение заголовка X-Forwarded-For
     * @return первый IP-адрес из списка или полное значение, если запятая не найдена
     */
    private static String extractFirstIp(String xForwardedForValue) {
        int commaIndex = xForwardedForValue.indexOf(',');
        return commaIndex == -1
            ? xForwardedForValue.trim()
            : xForwardedForValue.substring(0, commaIndex).trim();
    }

    /**
     * Извлекает IP из прямого подключения (remote address).
     */
    private static Mono<String> getIpFromRemoteAddress(ServerHttpRequest request) {
        return Mono.justOrEmpty(request.getRemoteAddress())
            .map(InetSocketAddress::getAddress)
            .map(InetAddress::getHostAddress)
            .filter(HttpUtils::isValidIp);
    }

    /**
     * Проверяет, что IP-адрес не null, не пустой и не равен значению "unknown".
     */
    private static boolean isValidIp(String clientIp) {
        return clientIp != null && !clientIp.isEmpty() && !HEADER_UNKNOWN_IP.equalsIgnoreCase(
            clientIp);
    }
}
