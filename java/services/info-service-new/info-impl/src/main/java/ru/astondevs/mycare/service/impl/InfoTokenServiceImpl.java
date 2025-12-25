package ru.astondevs.mycare.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.service.InfoTokenService;


@Service
@RequiredArgsConstructor
public class InfoTokenServiceImpl implements InfoTokenService {

    @Override
    public boolean isValid(String token) {
        // TODO: Здесь должна быть реальная логика проверки токена
        // TODO: Например, можно сделать запрос к внешнему сервису аутентификации или декодировать JWT

        return token != null && token.startsWith("token"); // Пример простой проверки
    }
}

