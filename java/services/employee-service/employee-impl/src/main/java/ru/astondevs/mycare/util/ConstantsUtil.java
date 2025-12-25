package ru.astondevs.mycare.util;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ConstantsUtil {
    public static final String API_V1 = "/api/v1";
    public static final String EMPLOYEE_SERVICE_BASE = API_V1 + "/employee-service";
    public static final String EMPLOYEES = "/employees";
    public static final String EMPLOYEE_PROFILE = "/employee-profile";
    public static final String EMPLOYEE_BY_KEYCLOAKID = "/by-keycloak/{keycloakId}";
    public static final String NOT_FOUND_EMPLOYEE = "Не найден сотрудник";
    public static final String EMPLOYEES_USER_ID = "/employees/{employeeId}";
    public static final String PASSPORT_UPDATES = "/employees-passport-updates";
    public static final String REFRESH_TOKEN = "refreshToken";
    public static final String GRANT_TYPE_REFRESH = "refresh_token";
    public static final String AUTH_LOGIN = "/auth/login";
    public static final String SUBMIT_2FA = "/auth/submit-2fa";
    public static final String VERIFY_2FA = "/auth/verify-2fa";

    public static final String EMPLOYEE_BRIEF_INFO = "employee-ic";

    public static final String GRANT_TYPE_FORM = "grant_type";
    public static final String CLIENT_ID_FORM = "client_id";
    public static final String CLIENT_USERNAME_FORM = "username";
    public static final String CLIENT_PASSWORD_FORM = "password";
    public static final String CLIENT_SECRET_FORM = "client_secret";
    public static final String CODE_FORM = "code";
    public static final String REDIRECT_URI_FORM = "redirect_uri";
    public static final String GRANT_TYPE = "authorization_code";
    public static final String GRANT_TYPE_PASSWORD = "password";
    public static final String PREFIX = "ROLE_";
    public static final String BEARER_MASK = "Bearer %s";
    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String KEYCLOAK_USER_ATTRIBUTE = "userId";
    public static final String KEYCLOAK_ID = "keycloakId";
    public static final String EMPLOYEE_ID = "employeeId";
    public static final String AUTHORIZE_REQUEST_DTO = "authorizePhoneRequestDto";
    public static final String CHANGE_PASSWORD_REQUEST_DTO = "changePasswordRequestDto";
    public static final String REFRESH_TOKEN_RESPONSE_DTO = "RefreshTokenResponseDto";
    public static final String REFRESH =  "refreshToken";
    public static final String DEVICE_NAME = "deviceName";
    public static final String OTP_INIT_CODE = "totpInitialCode";
    public static final String ENCODED_OTP_SECRET = "encodedTotpSecret";
    public static final String OVERWRITE = "overwrite";


    public static final String PASSWORD_PATTERN =
        "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[_@$!%*?&().^])[A-Za-z\\d_@$!%*?&().^]{8,50}$";
    public static final String PHONE_PATTERN = "\\+\\d{10,14}$";
    public static final String EMAIL_PATTERN =
        "^[A-Za-z0-9._%+-]+@(?:(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?)\\.)+[A-Za-z]{2,63}$";
    public static final String USERNAME_TAKEN = "Такой пользователь уже существует";
    public static final String NOT_MATCH_PASSWORD_MESSAGE = "Неверный пароль";
    public static final String NOT_FOUND_USER_BY_EMAIL = "Нет пользователя с такой почтой";
    public static final String FAILED_TO_CREATE_USER_IN_KEYCLOAK = "Сервер недоступен, попробуйте позже";
    public static final String ERROR_FORBIDDEN = "Доступ заблокирован";
    public static final String RESET_PASSWORD_EMAIL_MESSAGE =
        "Ссылка для восстановления пароля отправлена на почту";
    public static final String BLANK_ID_EXCEPTION_MESSAGE =
        "Keycloak ID не может быть null или пустым";
    public static final String USERNAME_BLANK_EXCEPTION_MESSAGE =
        "Username Keycloak не может быть null или пустым";
    public static final String BLANK_TOKEN_EXCEPTION_MESSAGE = "Token не может быть null или пустым";
    public static final String NOT_FOUND_USER_BY_KEYCLOAK_ID = "Не найден пользователь с таким KeycloakId";
    public static final String ERROR_VERIFICATION = "Подтвердите почту";
    public static final String BAD_UUID_KEYCLOAK = "Не верный формат UUID пользователя Keycloak";
    public static final String EMPLOYEE_NOT_FOUND = "Сотрудник не найден";
    public static final String EMPLOYEE_NOT_FOUND_BY_PHONE = "Сотрудник не найден по phone";
    public static final String EMPLOYEE_NOT_FOUND_BY_ID = "Сотрудник не найден по id";
    public static final String EMPLOYEE_NOT_FOUND_BY_KEYCLOAK_ID = "Сотрудник не найден по keycloakId";
    public static final String PASSPORT_NOT_FOUND_BY_EMPLOYEE_ID = "Паспорт не найден по идентификатору сотрудника";
    public static final String ADDRESS_NOT_FOUND_BY_EMPLOYEE_ID = "У сотрудника не найдены адреса для обновления";
    public static final String CONTACTS_NOT_FOUND_BY_EMPLOYEE_ID = "У сотрудника не найдены контакты для обновления";
    public static final String GET_ACCESS_TOKEN_ERROR = "Ошибка при получении токенов";
    public static final String SUBMIT_2FA_ERROR = "Ошибка при подтверждении подключения 2fa";
    public static final String GET_QR_CODE_ERROR = "Ошибка при получении qr кода";
    public static final String KEYCLOAK_UPDATE_PASSWORD_ACTION = "UPDATE_PASSWORD";
    public static final String FAILED_TO_REFRESH_TOKEN = "Failed to refresh token";
    public static final String FAILED_TO_LOGOUT = "Failed to logout";
    public static final String FAILED_TO_DELETE_USER_IN_KEYCLOAK =
        "Сервер недоступен, попробуйте позже";
    public static final String EMPLOYEE_CREATE_EMAIL_SENT =
        "Регистрация пройдена успешно. Подтвердите почту, для завершения регистрации";
    public static final String DEPARTMENT_NOT_FOUND = "Отдел не найден";
    public static final String ROLE_NOT_FOUND = "Роль пользователь не найдена";
    public static final String AUTHENTIFICATION_FAILED = "Authentification failed";
    public static final String UPDATE_TOKEN_ERROR = "Ошибка при обновлении токена";
    public static final String NOT_VALID_TOKEN = "Некорректный refresh токен";
    public static final String REFRESH_TOKEN_EXPIRED_OR_NOT_VALID_SESSION =
        "Refresh токен истёк или сессия недействительна";
    public static final String REFRESH_TOKEN_IS_MISSING = "Отсутствует refresh токен";
    public static final String KEYCLOAK_USER_CREATION_FAILED = "Не удалось создать пользователя в Keycloak";
    public static final String KEYCLOAK_USER_NOT_FOUND = "Не найден пользователь с таким email";
    public static final String EMPLOYEE_NOT_FOUND_BY_USERNAME = "Сотрудник не найден по имени";
    public static final String EXCEPTION_MESSAGE_PATTERN = "{0}: {1}";
    public static final String USER_IS_NOT_AUTHENTICATED = "Доступ ограничен: выполните вход";
    public static final String UPDATE_KEYCLOAK_USER_FAILED = "Не удалось обновить профиль в " +
                                                             "Keycloak для пользователя";
    public static final String CONTACTS_NOT_FOUND_BY_TYPE = "Контактные данные не найдены";
    public static final String ADDRESS_NOT_FOUND_BY_TYPE = "Адрес не найден";

    public static final String NOT_BLANK_EXCEPTION_MESSAGE =
        "Сервер не смог обработать ваш запрос, так как он содержит" +
        " некорректные или отсутствующие данные. " +
        "Пожалуйста, проверьте введённую информацию и повторите попытку.";

    public static final String OFFICE_NOT_FOUND_BY_EMPLOYEE_ID = "Офис не найден";

    public static final String EMPLOYEE_CREATED_EVENT_TOPIC = "insurance.employee-employee-events";
}
