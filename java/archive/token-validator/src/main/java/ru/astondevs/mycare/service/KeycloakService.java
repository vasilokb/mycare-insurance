package ru.astondevs.mycare.service;

import static ru.astondevs.mycare.constant.clients.gateway.GatewayConstant.GATEWAY_YAML_NAME;
import static ru.astondevs.mycare.constant.clients.keycloak.GrantTypeConstant.AUTHORIZATION_CODE;
import static ru.astondevs.mycare.constant.clients.keycloak.KeycloakConstant.BODY_CLIENT_ID;
import static ru.astondevs.mycare.constant.clients.keycloak.KeycloakConstant.BODY_CLIENT_SECRET;
import static ru.astondevs.mycare.constant.clients.keycloak.KeycloakConstant.BODY_CODE;
import static ru.astondevs.mycare.constant.clients.keycloak.KeycloakConstant.BODY_GRANT_TYPE;
import static ru.astondevs.mycare.constant.clients.keycloak.KeycloakConstant.BODY_REDIRECT_URI;
import static ru.astondevs.mycare.constant.clients.keycloak.KeycloakConstant.HEADER_ACCEPT;
import static ru.astondevs.mycare.constant.clients.keycloak.KeycloakConstant.HEADER_CONTENT_TYPE;
import static ru.astondevs.mycare.constant.clients.keycloak.KeycloakConstant.URL_GET_TOKEN;
import static ru.astondevs.mycare.constant.clients.keycloak.KeycloakConstant.KEYCLOAK_YAML_NAME;
import static org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED;
import static org.springframework.http.MediaType.APPLICATION_JSON;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import ru.astondevs.mycare.converter.YamlParser;
import lombok.RequiredArgsConstructor;

/**
 * Сервис для работы с keycloak
 * 
 * @author Artem Kondratovich
 */
@Service
@RequiredArgsConstructor
public class KeycloakService {

    /**
     * Парсер yaml файла для получения данных
     */
    private final YamlParser parser;

    /**
     * Метод получения токена по уникальному коду
     * @param code уникальный код
     * @return String токен
     */
    public String getTokenResponseFromCode(String code, String url) {
        return new RestTemplate().exchange(getAbsoluteUrl(),
        HttpMethod.POST,
        getBodyForGettingToken(code, url),
        String.class).getBody();
    }

    /**
     * Метод получения полного пути для получения токена
     * @return String полный путь
     */
    private String getAbsoluteUrl() {
        return parser.getHost(KEYCLOAK_YAML_NAME).concat(URL_GET_TOKEN);
    }

    /**
     * Метод сбора запроса для получения токена
     * @param code уникальный код
     * @return HttpEntity<MultiValueMap<String, String>> запрос
     */
    private HttpEntity<MultiValueMap<String, String>> getBodyForGettingToken(String code, String url) {
        HttpHeaders headers = getRequestHeadersForGettingToken();
        MultiValueMap<String, String> body = getRequestBodyForGettingToken(code, url);
        return new HttpEntity<>(body, headers);
    }

    /**
     * Метод сбора хедеров запроса для получения токена
     * @return HttpHeaders хедеры
     */
    private HttpHeaders getRequestHeadersForGettingToken() {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HEADER_CONTENT_TYPE, APPLICATION_FORM_URLENCODED.toString());
        headers.add(HEADER_ACCEPT, APPLICATION_JSON.toString());
        return headers;
    }

    /**
     * Метод сбора тела запроса для получения токена
     * @return MultiValueMap<String, String> тело
     */
    private MultiValueMap<String, String> getRequestBodyForGettingToken(String code, String url) {
        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add(BODY_GRANT_TYPE, AUTHORIZATION_CODE);
        body.add(BODY_CLIENT_ID, parser.getClientId(GATEWAY_YAML_NAME));
        body.add(BODY_CLIENT_SECRET, parser.getClientSecret(GATEWAY_YAML_NAME));
        body.add(BODY_REDIRECT_URI, parser.getHost(GATEWAY_YAML_NAME).concat(url));
        body.add(BODY_CODE, code);
        return body;
    }
}
