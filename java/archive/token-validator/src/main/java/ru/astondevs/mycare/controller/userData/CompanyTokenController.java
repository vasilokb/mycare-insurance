package ru.astondevs.mycare.controller.userData;

import static ru.astondevs.mycare.constant.clients.userData.company.CompanyConstant.GET_URL;
import static ru.astondevs.mycare.constant.clients.userData.company.CompanyConstant.ADD_URL;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.dto.company.CompanyDto;
import ru.astondevs.mycare.service.UserDataService;
import lombok.RequiredArgsConstructor;

/**
 * Контроллер для работы с информацией о юридическом лице с помощью JWT - токена
 *
 * @author Artem Kondratovich
 */
@RestController
@RequiredArgsConstructor
public class CompanyTokenController {

    /**
     * Сервис для работы c микросервисом user data
     */
    private final UserDataService service;

    /**
     * Получение данных о компании по её токену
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
     * Добавление данных о компании в микросервис
     * 
     * @param token токен для извлечения данных
     * @param code уникальный код для получения токена (в случае его отсутствия)
     * @param url путь для работы с микросервисом
     * @param dto объект для добавления
     * @return ResponseEntity<String> данные о компании с токеном в хедерах
     */
    @PostMapping(ADD_URL)
    public ResponseEntity<String> add(
        @RequestParam(name = "code", required = false) String code,
        @RequestHeader(name = "Token", required = false) String token,
        @RequestBody CompanyDto dto) {
        return service.add(ADD_URL, code, token ,dto);
    }
}
