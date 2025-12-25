package ru.astondevs.mycare.service;

public interface InfoTokenService {

    /**
     * Проверка валидаций токена
     */
    boolean isValid(String token);

}
