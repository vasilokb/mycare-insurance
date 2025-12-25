package ru.astondevs.mycare.converter;

import static ru.astondevs.mycare.constant.clients.keycloak.TokenConstant.PAYLOAD;
import static ru.astondevs.mycare.constant.clients.keycloak.TokenConstant.USER_EMAIL_FIELD;
import static ru.astondevs.mycare.constant.clients.keycloak.TokenConstant.USER_ID_FIELD;
import static ru.astondevs.mycare.constant.clients.keycloak.TokenConstant.USER_TYPE_FIELD;

import java.util.Base64;
import java.util.Base64.Decoder;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

/**
 * Класс для работы с JWT токенами
 * 
 * @author Artem Kondratovich
 */
@Component
@RequiredArgsConstructor
public class TokenConverter {
    
    /**
     * Кодировщик для работы с JWT токенами
     */
    private final Decoder decoder = Base64.getDecoder();

    /**
     * Парсер для работы с json
     */
    private final JsonParser parser;

    /**
     * Метод получения идентификатора пользователя из токена
     * @param token токен для извлечения данных
     * @return String искомое значение
     */
    public String getUserIdFromToken(String token) {
        return getValueFromCurrentField(token, USER_ID_FIELD);
    }

    /**
     * Метод получения типа пользователя пользователя из токена
     * @param token токен для извлечения данных
     * @return String искомое значение
     */
    public String getUserTypeFromToken(String token) {
        return getValueFromCurrentField(token, USER_TYPE_FIELD);
    }

    /**
     * Метод получения электронной почты пользователя из токена
     * @param token токен для извлечения данных
     * @return String искомое значение
     */
    public String getUserEmailFromToken(String token) {
        return getValueFromCurrentField(token, USER_EMAIL_FIELD);
    }

    /**
     * Метод получения значения из токена
     * @param token токен для извлечения данных
     * @param field конкретное поле для извлечения данных
     * @return String искомое значение
     */
    private String getValueFromCurrentField(String token, String field) {
        var payload = getTokenPayload(token);
        return parser.getValue(payload, field);
    }

    /**
     * Метод получения средней части из токена
     * @param token токен для извлечения данных
     * @return String средняя часть токена
     */
    private String getTokenPayload(String token) {
        var chunks = token.split("\\.");
        return new String(decoder.decode(chunks[PAYLOAD]));
    }
}
