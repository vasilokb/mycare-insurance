package ru.astondevs.mycare.service;

import static ru.astondevs.mycare.constant.clients.keycloak.TokenConstant.ACCESS_TOKEN_FIELD;

import org.springframework.stereotype.Service;
import ru.astondevs.mycare.converter.JsonParser;
import ru.astondevs.mycare.converter.TokenConverter;
import lombok.RequiredArgsConstructor;

/**
 * Сервис для работы с токенами
 * 
 * @author Artem Kondratovich
 */
@Service
@RequiredArgsConstructor
public class TokenService {

    /**
     * Парсер json для получения данных
     */
    private final JsonParser parser;
    
    /**
     * Парсер токена для получения данных
     */
    private final TokenConverter converter;

    /**
     * Метод получения идентификатора пользователя
     * @param token токен для парсинга
     * @return String уникальный идентификатор
     */
    public String getUserIdFromToken(String token) {
        return converter.getUserIdFromToken(token);
    }

    /**
     * Метод получения типа пользователя пользователя из токена
     * @param token токен для извлечения данных
     * @return String искомое значение
     */
    public String getUserTypeFromToken(String token) {
        return converter.getUserTypeFromToken(token);
    }

    /**
     * Метод получения электронной почты пользователя из токена
     * @param token токен для извлечения данных
     * @return String искомое значение
     */
    public String getUserEmailFromToken(String token) {
        return converter.getUserEmailFromToken(token);
    }

    /**
     * Метод получения access токена из json, который прислал keycloak
     * @param responseFromKeycloak ответ keycloak
     * @return String access токен
     */
    public String getAccessTokenFromKeycloakResponse(String responseFromKeycloak) {
        return parser.getValue(responseFromKeycloak, ACCESS_TOKEN_FIELD);
    }
} 
