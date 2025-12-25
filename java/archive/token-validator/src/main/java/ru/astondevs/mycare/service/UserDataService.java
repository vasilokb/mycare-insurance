package ru.astondevs.mycare.service;

import static ru.astondevs.mycare.constant.clients.keycloak.TokenConstant.ACCESS_TOKEN_RESPONSE_FIELD;
import static ru.astondevs.mycare.constant.clients.userData.UserDataConstant.YAML_KEY_NAME;
import static ru.astondevs.mycare.constant.clients.userData.company.CompanyConstant.COMPANY_REGISTRATION_URL;
import static ru.astondevs.mycare.constant.clients.userData.company.CompanyConstant.COMPANY_TYPE;
import static ru.astondevs.mycare.constant.clients.userData.individual.IndividualConstant.INDIVIDUAL_REGISTRATION_URL;
import static ru.astondevs.mycare.constant.clients.userData.individual.IndividualConstant.INDIVIDUAL_TYPE;
import static org.springframework.http.HttpStatus.FORBIDDEN;

import java.util.UUID;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.astondevs.mycare.constant.clients.userData.UserDataConstant;
import ru.astondevs.mycare.converter.YamlParser;
import ru.astondevs.mycare.dto.Dto;
import ru.astondevs.mycare.dto.company.CompanyDto;
import ru.astondevs.mycare.dto.individual.IndividualDto;
import lombok.RequiredArgsConstructor;

/**
 * Сервис для работы с микросервисом user-data
 * 
 * @author Artem Kondratovich
 */
@Service
@RequiredArgsConstructor
public class UserDataService {

    /**
     * Сервис для работы с токенами
     */
    private final TokenService tokenService;

    /**
     * Парсер yaml файла для получения данных
     */    
    private final YamlParser parser;

    /**
     * Сервис для работы с keycloak
     */   
    private final KeycloakService keycloakService;

    /**
     * Метод регистрации пользователя
     * 
     * @param token токен для извлечения данных
     * @param code уникальный код для получения токена (в случае его отсутствия)
     * @param url путь для работы с микросервисом
     * @return ResponseEntity<String> данные с токеном в хедерах
     */
    public ResponseEntity<String> registration(String url, String code, String token) {
        if(code == null && token == null) {
            return new ResponseEntity<>(FORBIDDEN);
        } else if(token == null) {
            token = getTokenFromCode(code, url);
        }

        String type = tokenService.getUserTypeFromToken(token);
        UUID id = UUID.fromString(tokenService.getUserIdFromToken(token));
        String email = tokenService.getUserEmailFromToken(token);
        String registrationUrl = "";
        Dto body = null;

        if(type.equals(INDIVIDUAL_TYPE)) {
            body = IndividualDto.builder().individualId(id).email(email).build();
            registrationUrl = INDIVIDUAL_REGISTRATION_URL;
        } else if(type.equals(COMPANY_TYPE)) {
            body = CompanyDto.builder().companyId(id).email(email).build();
            registrationUrl = COMPANY_REGISTRATION_URL;
            
        }
        return add(registrationUrl, code, token, body);
    }

    /**
     * Метод добавления данных в микросервис
     * 
     * @param token токен для извлечения данных
     * @param code уникальный код для получения токена (в случае его отсутствия)
     * @param url путь для работы с микросервисом
     * @param Dto объект для добавления
     * @return ResponseEntity<String> данные с токеном в хедерах
     */
    public ResponseEntity<String> add(String url, String code, String token, Dto dto) {
        if(code == null && token == null) {
            return new ResponseEntity<>(FORBIDDEN);
        } else if(token == null) {
            token = getTokenFromCode(code, url);
        }
        return getResultWithTokenAfterAddEntity(token, url, dto);
    }

    /**
     * Метод получения данных из микросервиса
     * 
     * @param token токен для извлечения данных
     * @param code уникальный код для получения токена (в случае его отсутствия)
     * @param url путь для работы с микросервисом
     * @return ResponseEntity<String> данные с токеном в хедерах
     */
    public ResponseEntity<String> get(String url, String code, String token) {
        if(code == null && token == null) {
            return new ResponseEntity<>(FORBIDDEN);
        } else if(token == null) {
            token = getTokenFromCode(code, url);
        }
        return getResultWithTokenAfterGetEntity(token, url);
    }

    private ResponseEntity<String> getResultWithTokenAfterAddEntity(String token, String url, Dto dto) {
        UUID id = UUID.fromString(tokenService.getUserIdFromToken(token));

        dto.setId(id);
        return ResponseEntity.ok()
        .header(ACCESS_TOKEN_RESPONSE_FIELD, token)
        .body(getResultAfterAdding(token, url, dto));
    }

    private ResponseEntity<String> getResultWithTokenAfterGetEntity(String token, String url) {
        return ResponseEntity.ok()
            .header(ACCESS_TOKEN_RESPONSE_FIELD, token)
            .body(getResultAfterGeting(token, url));
    }

    private String getResultAfterAdding(String token, String url, Dto dto) {
        HttpEntity<Dto> entity = new HttpEntity<Dto>(dto);

        String urlToAdd = parser.getHost(UserDataConstant.YAML_KEY_NAME) + url;

        return new RestTemplate().exchange(urlToAdd,
        HttpMethod.POST,
        entity,
        String.class).getBody();
    }

    private String getResultAfterGeting(String token, String url) {
        return new RestTemplate().exchange(getUrlWithPathVariableFromToken(token, url),
        HttpMethod.GET,
        null,
        String.class).getBody();
    }

    /**
     * Метод получения полного url с переменной в запросе
     * @param token токен для извлечения данных
     * @param url путь для работы с микросервисом
     * @return String url для общения с микросервисом
     */
    private String getUrlWithPathVariableFromToken(String token, String url) {
        String fieldFromToken = tokenService.getUserIdFromToken(token);
        return parser.getHost(YAML_KEY_NAME)
            .concat(url)
            .concat("/")
            .concat(fieldFromToken);
    }

    /**
     * Метод получения токена по уникальному коду
     * @param code уникальный код для получения токена
     * @return String токен
     */
    private String getTokenFromCode(String code, String url) {
        String responseFromKeycloak = keycloakService.getTokenResponseFromCode(code, url);
        return tokenService.getAccessTokenFromKeycloakResponse(responseFromKeycloak);
    }
}
