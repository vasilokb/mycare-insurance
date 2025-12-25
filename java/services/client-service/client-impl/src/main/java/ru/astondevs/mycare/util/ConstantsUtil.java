package ru.astondevs.mycare.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ConstantsUtil {

    public static final String EXCEPTION_MESSAGE_PATTERN = "{0}: {1}";

    public static final String INDIVIDUAL_USER_CREATE_EMAIL_SENT =
        "Регистрация пройдена успешно. Подтвердите почту, для завершения регистрации";

    public static final String GRANT_TYPE_FORM = "grant_type";
    public static final String CLIENT_ID_FORM = "client_id";
    public static final String CLIENT_SECRET_FORM = "client_secret";
    public static final String CODE_FORM = "code";
    public static final String REDIRECT_URI_FORM = "redirect_uri";
    public static final String GRANT_TYPE = "authorization_code";
    public static final String PREFIX = "ROLE_";
    public static final String BASE_ROLE = "ROLE_USER";
    public static final String BEARER_MASK = "Bearer %s";
    public static final String AUTHORIZATION_HEADER = "Authorization";

    public static final String USERNAME_TAKEN = "Такой пользователь уже существует";
    public static final String NOT_MATCH_PASSWORD_MESSAGE = "Неверный";
    public static final String NOT_FOUND_USER_BY_EMAIL = "Нет пользователя с такой почтой";
    public static final String NOT_FOUND_USER = "Не найден пользователь";
    public static final String NOT_FOUND_EMPLOYEE = "Не найден пользователь";

    public static final String NOT_FOUND_PASSPORT = "Паспорта с таки id нет";
    public static final String CLIENT_NOT_FOUND = "Клиент не найден";
    public static final String EXPECTED_INDIVIDUAL_CLIENT_TYPE = "Укажите физическое лицо.";
    public static final String FAILED_TO_CREATE_USER_IN_KEYCLOAK = "Сервер недоступен, попробуйте позже";
    public static final String ERROR_FORBIDDEN = "Доступ заблокирован";
    public static final String ERROR_VERIFICATION = "Подтвердите почту";
    public static final String CLIENT_NOT_FOUND_BY_PHONE = "Пользователя с таким телефоном нет";
    public static final String RESET_PASSWORD_EMAIL_MESSAGE = "Ссылка для восстановления пароля отправлена на почту";
    public static final String BLANK_ID_EXCEPTION_MESSAGE = "Keycloak ID не может быть null или пустым";
    public static final String USERNAME_BLANK_EXCEPTION_MESSAGE = "Username Keycloak не может быть null или пустым";
    public static final String BLANK_TOKEN_EXCEPTION_MESSAGE = "Token не может быть null или пустым";
    public static final String NOT_FOUND_USER_BY_KEYCLOAK_ID = "Не найден пользователь с таким KeycloakId";
    public static final String BAD_UUID_KEYCLOAK = "Не верный формат UUID пользователя Keycloak";
    public static final String USER_NOT_FOUND = "Пользователь не найден";
    public static final String PASSPORT_INVALID_ID = "Id паспорта не валиден";
    public static final String ADDRESS_INVALID_ID = "Id адреса не валиден";
    public static final String INVALID_LOCK_STATUS = "Недопустимый статус блокировки";
    public static final String PASSPORT_DATA_REQUIRED = "Passport data is required";

    public static final String PASSWORD_PATTERN =
            "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[_@$!%*?&().^])[A-Za-z\\d_@$!%*?&().^]{8,50}$";
    public static final String PHONE_PATTERN = "\\+\\d{10,14}$";
    public static final String EMPLOYEE_USER_CREATE_EMAIL_SENT =
        "Регистрация пройдена успешно. Подтвердите почту, для завершения регистрации";
    public static final String NOT_FOUND_EMPLOYEES_DEPARTMENT_AND_POSITION =
        "Отсутствует информация о сотруднике (EmployeeDto)";

    public static final String KEYCLOAK_UPDATE_PASSWORD_ACTION = "UPDATE_PASSWORD";

    public static final String DATA_CHANGED_SUCCESSFULLY = "Данные успешно изменены";
    public static final String ADDRESS_NOT_FOUND = "Адрес не найден";
    public static final String COMPANY_NOT_FOUND = "Компания не найдена";
    public static final String REFRESH_TOKEN = "refresh_token";
    public static final String FAILED_TO_REFRESH_TOKEN = "Failed to refresh token";
    public static final String FAILED_TO_LOGOUT = "Failed to logout";
    public static final String FAILED_TO_DELETE_USER_IN_KEYCLOAK = "Сервер недоступен, попробуйте позже";
    public static final String EMAIL_PATTERN =
            "^[A-Za-z0-9._%+-]+@(?:(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?)\\.)+[A-Za-z]{2,63}$";
    public static final String NO_CLIENTS_FOUND = "У сотрудника нет закрепленных клиентов";
    public static final String KEYCLOAK_USER_ATTRIBUTE = "userId";
    public static final String CLIENT_ID = "clientId";
    public static final String REQUEST = "request";
    public static final String COMPANY_ID = "companyId";
    public static final String KEYCLOAK_ID = "keycloakId";
    public static final String AUTHORIZE_REQUEST_DTO = "authorizePhoneRequestDto";
    public static final String TIMEZONE_IS_NULL = "TimeZone is null. Using default value.";
    public static final String REFRESH =  "refreshToken";
    public static final String TIMEZONE = "timeZone";
    public static final String ROLE_NOT_FOUND = "Роль пользователь не найдена";
    public static final String USER_NOT_AUTHORIZED = "Пользователь не авторизован";
    public static final String ANY_COMPANY_NOT_FOUND = "Некоторые компании не найдены";

    public static final String CLIENT_AGGREGATE_TYPE = "Client";
}
