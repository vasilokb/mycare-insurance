package ru.astondevs.mycare.controller.userData;

import static ru.astondevs.mycare.constant.clients.userData.individual.IndividualConstant.ADD_URL;
import static ru.astondevs.mycare.constant.clients.userData.individual.IndividualConstant.GET_URL;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import ru.astondevs.mycare.dto.individual.IndividualDto;
import ru.astondevs.mycare.service.UserDataService;

/**
 * Контроллер для работы с информацией о физическом лице с помощью JWT - токена
 *
 * @author Artem Kondratovich
 */
@RequiredArgsConstructor
@RestController
public class IndividualTokenController {

    /**
     * Сервис для работы c микросервисом user data
     */
    private final UserDataService service;

    /**
     * Получение данных о физ. лице по его токену
     *
     * @param code Уникальный код, полученный после регистрации или авторизации в keycloak
     * @param token JWT токен, содержащий данные о пользователе
     * @return String Результат в виде json и JWT токен в headers.
     */
    @GetMapping(GET_URL)
    public ResponseEntity<String> get(
        @RequestParam(name = "code", required = false) String code,
        @RequestHeader(name = "Token", required = false) String token) {
        return service.get(GET_URL, code, token);
    }

    /**
     * Добавление данных о физ. лице по его токену
     *
     * @param code Уникальный код, полученный после регистрации или авторизации в keycloak
     * @param token JWT токен, содержащий данные о пользователе
     * @return String Результат в виде json и JWT токен в headers.
     */
    @PostMapping(ADD_URL)
    public ResponseEntity<String> add(
        @RequestParam(name = "code", required = false) String code,
        @RequestHeader(name = "Token", required = false) String token,
        @RequestBody IndividualDto dto) {
        return service.add(ADD_URL, code, token, dto);
    }
}
