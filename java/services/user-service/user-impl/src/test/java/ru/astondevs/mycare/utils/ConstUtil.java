package ru.astondevs.mycare.utils;

import java.time.LocalDate;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.enums.Gender;

@UtilityClass
public class ConstUtil {

    public static final String INDIVIDUAL_USER_CREATE_EMAIL_SENT =
        "Регистрация пройдена успешно. Подтвердите почту, для завершения регистрации";
    public final String COMPANY_USER_CREATE_EMAIL_SENT =
        "Регистрация пройдена успешно. Ждите подтверждение аккаунта";

    public static final UUID USER_ID = UUID.randomUUID();
    public static final String LOGIN = "test@mail.ru";
    public static final String PHONE = "+79992223333";
    public static final LocalDate BIRTH_DATE = LocalDate.of(1990, 1, 1);
    public static final String FIRST_NAME = "Иван";
    public static final String LAST_NAME = "Иванов";
    public static final String MIDDLE_NAME = "Иванович";
    public static final String PASSWORD = "aA123456!";
    public static final Gender GENDER = Gender.MALE;
    public static final UUID KEYCLOAK_ID = UUID.randomUUID();
    public static final UUID PASSPORT_ID = UUID.randomUUID();
    public static final String NEW_SERIES_PASSPORT = "0000";
    public static final String SERIES_PASSPORT = "1234";
    public static final String NUMBER_PASSPORT = "567890";
    public static final String DEPARTMENT = "testDepartment";
    public static final LocalDate ISSUE_DATE = LocalDate.of(1990, 1, 1);
    public static final LocalDate VALIDITY_DATE = LocalDate.of(2050, 1, 1);
    public static final String PASSPORT_ID_ERROR = "Id паспорта не валиден";

    public static final UUID ADDRESS_ID = UUID.randomUUID();
    public static final String ADDRESS_COUNT = "Страна";
    public static final String ADDRESS_CITY = "Город";
    public static final String ADDRESS_REGION = "Московская область";
    public static final String ADDRESS_ANOTHER_CITY = "Другойгород";
    public static final String ADDRESS_DISTRICT = "Район";
    public static final String ADDRESS_STREET = "Улица";
    public static final String ADDRESS_HOUSE = "15";
    public static final String ADDRESS_PORCH = "B";
    public static final int ADDRESS_APARTMENT = 24;
    public static final String ADDRESS_ID_ERROR = "Id адреса не валиден";

    public static final String REGISTER_SUCCESS_MESSAGE = "Вы успешно зарегестрированы";
    public static final String MESSAGE = "Успешно отправлена ссылка на восстановление";

    public static final String INN = "1112223334";
    public static final String COMPANY_NAME = "ООО Хорошая Компания";

    public static final String CODE = "123test";
    public static final String USER_SERVICE_URL = "/api/v1/user-service";
    public static final String PASSPORT_UPDATE_PATH = "/api/v1/user-service/individuals-passport-updates";
    public static final String REG_INDIVIDUAL_URL = "/api/v1/user-service/registration/individual";
    public static final String REG_COMPANY_URL = "/api/v1/user-service/registration/company";
    public static final String AUTH_URL = "/api/v1/user-service/auth";
    public static final String AUTH_PHONE_URL = "/api/v1/user-service/auth/phone";
    public static final String RESTORE_PASSWORD_URL = "/api/v1/user-service/auth/restore-password";
    public static final String AUTH_GOOGLE_PATH = "/api/v1/user-service/auth/callback";
    public static final String GET_USERS_PATH = "/api/v1/user-service/users";
    public static final String ADD_PASSPORT_TO_USER_PATH = "/api/v1/user-service/users/%s/passport";
    public static final String ADD_ADDRESSES_TO_INDIVIDUAL_PATH = "/api/v1/user-service/users/%s/individual/addresses";
    public static final String UPDATE_POST_ADDRESS_TO_INDIVIDUAL_PATH = "/api/v1/user-service/users/{userId}/addresses/{addressId}";
    public static final String REGISTER_EMPLOYEE_URL = "/registration/employee";
    public static final String CHANGE_PASSWORD_URL = "/change";
    public static final String REFRESH_TOKEN_URL = "/auth/refresh";
    public static final String LOGOUT_URL = "/auth/logout";
    public static final String BASE_URL = "/api/v1/companies/";
    public static final String ADDRESS_PATH = "/{userId}/address";
    public static final String COMPANY_PATH = "/{companyId}";
    public static final String INVALID_UUID = "not-a-uuid";
    public static final String USER_BY_ID_PATH = "/api/v1/user-service/users/{userId}";
    public static final String ADDRESSES_PATH = "/api/v1/user-service/users/{userId}/individual/addresses";
    public static final String UPDATE_REGISTRATION_ADDRESS_TO_INDIVIDUAL_PATH = "/api/v1/user-service/users/{userId}/address-registration/{addressId}";

    public static final String TOKEN_URL = "http://localhost:8000/token/generate/test";
    public static final String USERINFO_URL = "http://localhost:8000/userinfo/test";

    public static final String BASE_ROLE = "ROLE_USER";

    public static final String USERNAME_TAKEN = "Такой пользователь уже существует";
    public static final String NOT_MATCH_PASSWORD_MESSAGE = "Неверный";
    public static final String NOT_FOUND_USER_BY_EMAIL = "Нет пользователя с такой почтой";
    public static final String NOT_FOUND_USER_BY_ID = "Пользователь с таким id не найден";
    public static final String NOT_FOUND_USER = "Не найден пользователь";
    public static final String FAILED_TO_CREATE_USER_IN_KEYCLOAK = "Сервер недоступен, попробуйте позже";
    public static final String ERROR_FORBIDDEN = "Доступ заблокирован";
    public static final String ERROR_VERIFICATION = "Подтвердите почту";
    public static final String NOT_FOUND_USER_BY_PHONE = "Пользователя с таким телефоном нет";
    public static final String RESET_PASSWORD_EMAIL_MESSAGE = "Ссылка для восстановления пароля отправлена на почту";
    public static final String BLANK_ID_EXCEPTION_MESSAGE = "Keycloak ID не может быть null или пустым";
    public static final String USERNAME_BLANK_EXCEPTION_MESSAGE = "Username Keycloak не может быть null или пустым";
    public static final String BLANK_TOKEN_EXCEPTION_MESSAGE = "Token не может быть null или пустым";
    public static final String NOT_FOUND_USER_BY_KEYCLOAK_ID = "Не найден пользователь с таким KeycloakId";
    public static final String INVALID_LOCK_STATUS = "Недопустимый статус блокировки";

    public static final String COMPANY_SHORT_NAME = "ТестКом";
    public static final String COMPANY_OGRN = "123456789012345";
    public static final String COMPANY_KPP = "123456789";
    public static final String COMPANY_BANK = "ПАО Сбербанк";
    public static final String COMPANY_PAYMENT_ACCOUNT = "40702810123450123456";

    public static final String ROLE_USER = "ROLE_USER";
    public static final int TOKEN_LIFETIME = 2500;
    public static final String JWT_TOKEN = "TestToken";

    public static final String KEYCLOAK_UPDATE_PASSWORD_ACTION = "UPDATE_PASSWORD";

    public static final String PUT_ADDRESS = "/api/v1/companies/{userId}/address";
    public static final String USER_ID_NOT_FOUND = "пользователь не найден";
    public static final String REALM = "test-realm";
    public static final String TEST_EMAIL = "user@example.com";

    public static final UUID TEST_USER_ID = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
    public static final UUID TEST_COMPANY_ID1 = UUID.fromString(
        "660e8400-e29b-41d4-a716-446655440000");
    public static final UUID NON_EXISTING_COMPANY_ID = UUID.fromString(
        "00000000-0000-0000-0000-000000000999");
    public static final UUID TEST_COMPANY_ID2 = UUID.fromString(
        "550e8400-e29b-41d4-a716-446655440000");
    public static final UUID NON_EXISTING_USER_ID = UUID.fromString(
        "00000000-0000-0000-0000-000000000002");
    public static final UUID TEST_USER_ID2 = UUID.fromString(
        "110e8400-e29b-41d4-a716-446655440000");
    public static final UUID PASSPORT_ID1 = UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6");

    public static final String COMPANY_UPDATE_PATH = "/api/v1/companies/{userId}";
    public static final String COMPANY_GET_PATH = "/api/v1/companies/{companyId}";
    public static final String REG_USER_PATH = "/api/v1/user-service/registration/individual";
    public static final String AUTH_PATH = "/api/v1/user-service/auth/restore-password";
    public static final String USER_BLOCK_PATH = "/api/v1/user-service/block";
    public static final String BASE_URL_USERS = "/api/v1/user-service/users";
    public static final String URL_USER_BY_ID = "/api/v1/user-service/users/{userId}";
    public static final String URL_ADD_PASSPORT = "/api/v1/user-service/users/{userId}/passport";
    public static final String URL_UPDATE_PASSPORT = "/api/v1/user-service/individuals-passport-updates";

    // Серия и номер паспорта
    public static final String PASSPORT_SERIES = "1234";
    public static final String PASSPORT_NUMBER = "567890";

    // Сообщения об ошибках
    public static final String PASSPORT_SHOULD_EXIST = "Паспорт должен существовать после обновления";
    public static final String PASSPORT_SERIES_SHOULD_MATCH = "Серия паспорта должна соответствовать тестовым данным";
    public static final String PASSPORT_NUMBER_SHOULD_MATCH = "Номер паспорта должен соответствовать тестовым данным";
    public static final String COMPANY_NOT_FOUND_MESSAGE = "Компания не найдена";
    public static final String EXPECTED_STATUS_NOT_FOUND_MESSAGE = "Не найден пользователь";
}
