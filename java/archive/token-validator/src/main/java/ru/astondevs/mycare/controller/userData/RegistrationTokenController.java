package ru.astondevs.mycare.controller.userData;

import static ru.astondevs.mycare.constant.clients.userData.UserDataConstant.REGISTRATION_URL;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import lombok.RequiredArgsConstructor;
import ru.astondevs.mycare.service.UserDataService;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер для работы с регистрацией физического и юридического лица с помощью JWT - токена
 *
 * @author Artem Kondratovich
 */
@RestController
@RequiredArgsConstructor
public class RegistrationTokenController {

    /**
     * Сервис для работы c микросервисом user data
     */
    private final UserDataService service;

    /**
     * Регистрация физического или юридического лица по её токену или коду
     *
     * @param code Уникальный код, полученный после регистрации или авторизации в keycloak
     * @param token JWT токен, содержащий данные о пользователе
     * @return String Результат в виде json и JWT токен в headers.
     */
    @GetMapping(REGISTRATION_URL)
    public ResponseEntity<String> get(
        @RequestParam(name = "code", required = false) String code,
        @RequestHeader(name = "Token", required = false) String token) {
        return service.registration(REGISTRATION_URL, code, token);
    }
}
