package ru.astondevs.mycare.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.enums.ClientStatus;
import ru.astondevs.mycare.model.enums.Gender;

@UtilityClass
public class ConstUtil {

    public static final String INN = "1112223334";
    public static final String COMPANY_NAME = "ООО Хорошая Компания";
    public static final String EMAIL = "test@mail.ru";
    public static final String PHONE = "+79992223333";
    public static final String PASSWORD = "aA123456!";
    public static final LocalDate BIRTH_DATE = LocalDate.of(1990, 1, 1);
    public static final String FIRST_NAME = "Иван";
    public static final String LAST_NAME = "Иванов";
    public static final String MIDDLE_NAME = "Иванович";
    public static final Gender GENDER = Gender.MALE;
    public static final UUID KEYCLOAK_ID = UUID.randomUUID();
    public static final UUID KEYCLOAK_ID2 = UUID.fromString("44444444-4444-4444-4444-444444444444");
    public static final String SNILS = "12345678901";
    public static final ClientStatus CLIENT_STATUS = ClientStatus.ACTIVE;
    public static final LocalDateTime CREATION_TIME = LocalDateTime.of(2019, 1, 1, 0, 0);
    public static final LocalDateTime UPDATE_TIME = LocalDateTime.of(2020, 1, 1, 0, 0);
    public static final UUID PASSPORT_ID = UUID.fromString("660e8400-e29b-41d4-a716-446655440002");
    public static final String SERIES_PASSPORT = "4510";
    public static final String NEW_SERIES_PASSPORT = "0000";
    public static final String NUMBER_PASSPORT = "123456";
    public static final String DEPARTMENT = "testDepartment";
    public static final LocalDate ISSUE_DATE = LocalDate.of(1990, 1, 1);
    public static final String DEPARTMENT_CODE = "501-000";

    public static final String REGISTER_SUCCESS_MESSAGE = "Вы успешно зарегестрированы";
    public static final String MESSAGE = "Успешно отправлена ссылка на восстановление";

    public static final String BASE_ROLE = "ROLE_USER";
    public static final String ROLE_USER = "ROLE_USER";
    public static final int TOKEN_LIFETIME = 2500;
    public static final String JWT_TOKEN = "TestToken";
    public static final String CODE = "123test";

    public static final UUID ADDRESS_ID = UUID.randomUUID();
    public static final String ADDRESS_COUNT = "Страна";
    public static final String ADDRESS_CITY = "Город";
    public static final String ADDRESS_REGION = "Московская область";
    public static final String ADDRESS_ANOTHER_CITY = "Другойгород";
    public static final String ADDRESS_DISTRICT = "Район";
    public static final String ADDRESS_STREET = "Улица";
    public static final String ADDRESS_HOUSE = "15";
    public static final String ADDRESS_PORCH = "B";
    public static final String ADDRESS_FLAT_NUMBER = "2";
    public static final String ADDRESS_BUILDING_NUMBER = "12";
    public static final String ADDRESS_ROOM_NUMBER = "12";
    public static final String ADDRESS_POSTAL_CODE = "12";
    public static final LocalDateTime ADDRESS_CREATED_AT = LocalDateTime.now();
    public static final LocalDateTime ADDRESS_UPDATED_AT = LocalDateTime.now();

    public static final String COMPANY_SHORT_NAME = "ТестКом";
    public static final String COMPANY_OGRN = "123456789012345";
    public static final String COMPANY_KPP = "123456789";
    public static final String COMPANY_BANK = "ПАО Сбербанк";
    public static final String COMPANY_PAYMENT_ACCOUNT = "40702810123450123456";

    public static final String PUT_ADDRESS = "/api/v1/companies/{clientId}/address";
    public static final String CLIENT_ID_NOT_FOUND = "Не найден пользователь";

    public static final UUID TEST_CLIENT_ID = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
    public static final UUID TEST_CLIENT_ID2 = UUID.fromString("660e8400-e29b-41d4-a716-446655440001");
    public static final UUID TEST_COMPANY_ID1 = UUID.fromString(
        "660e8400-e29b-41d4-a716-446655440000");
    public static final UUID NON_EXISTING_COMPANY_ID = UUID.fromString(
        "00000000-0000-0000-0000-000000000999");
    public static final UUID TEST_ADDRESS_ID = UUID.fromString(
        "b0eebc99-9c0b-4ef8-bb6d-6bb9bd380a12");
    public static final UUID NON_EXISTING_CLIENT_ID = UUID.fromString(
        "00000000-0000-0000-0000-000000000002");

    public static final String COMPANY_UPDATE_PATH = "/api/v1/companies/{companyId}";
    public static final String COMPANY_GET_PATH = "/api/v1/companies/{companyId}";

    public static final String TOKEN_URL = "http://localhost:8000/token/generate/test";
    public static final String USERINFO_URL = "http://localhost:8000/userinfo/test";
    public static final String KEYCLOAK_UPDATE_PASSWORD_ACTION = "UPDATE_PASSWORD";
    public static final String REALM = "test-realm";

    public static final String PASSPORT_UPDATE_PATH = "/api/v1/client-service/individuals-passport-updates/";
    public static final String GET_CLIENTS_PATH = "/api/v1/client-service/clients";
    public static final String CLIENT_SERVICE_URL = "/api/v1/client-service";
    public static final String REFRESH_TOKEN_URL = "/auth/refresh";
    public static final String LOGOUT_URL = "/auth/logout";
    public static final String ADD_PASSPORT_TO_USER_PATH = "/api/v1/client-service/clients/%s/passport";
    public static final String ADD_ADDRESSES_TO_CLIENT_PATH = "/api/v1/client-service/clients/%s/individual/addresses";
    public static final String BASE_URL = "/api/v1/companies/";
    public static final String REG_CLIENT_URL = "/api/v1/client-service/registration/individual";
    public static final String AUTH_URL = "/api/v1/client-service/auth";
    public static final String AUTH_PHONE_URL = "/api/v1/client-service/auth/phone";
    public static final String RESTORE_PASSWORD_URL = "/api/v1/client-service/auth/restore-password";
    public static final String AUTH_GOOGLE_PATH = "/api/v1/client-service/auth/callback";
    public static final String CLIENT_BLOCK_PATH = "/api/v1/client-service/block";
    public static final String VIEW_DETAILED_INFORMATION = "/api/v1/client-service/companies/{companyId}";

    public static final String ADDRESS_PATH = "/{clientId}/address";
    public static final String COMPANY_PATH = "/{companyId}";
    public static final String INVALID_UUID = "not-a-uuid";
    public static final String CLIENT_BY_ID_PATH = "/api/v1/client-service/clients/{clientId}";
    public static final String ADDRESSES_PATH = "/api/v1/client-service/clients/{clientId}/individual/addresses";

    public static final String COMPANY_NOT_FOUND_MESSAGE = "Компания не найдена";
    public static final String ADDRESS_NOT_FOUND = "Адрес не найден";
    public static final String EXPECTED_STATUS_NOT_FOUND_MESSAGE = "Не найден пользователь";
    public static final String PASSPORT_SHOULD_EXIST = "Паспорт должен существовать после обновления";
    public static final String PASSPORT_SERIES_SHOULD_MATCH = "Серия паспорта должна соответствовать тестовым данным";
    public static final String PASSPORT_NUMBER_SHOULD_MATCH = "Номер паспорта должен соответствовать тестовым данным";
    public static final String ADDRESS_ID_ERROR = "Id адреса не валиден";
    public static final String FAILED_TO_CREATE_USER_IN_KEYCLOAK = "Сервер недоступен, попробуйте позже";
    public static final String NOT_MATCH_PASSWORD_MESSAGE = "Неверный";
    public static final String ERROR_VERIFICATION = "Подтвердите почту";
    public static final String NOT_FOUND_USER_BY_EMAIL = "Нет пользователя с такой почтой";
    public static final String USERNAME_BLANK_EXCEPTION_MESSAGE = "Username Keycloak не может быть null или пустым";
    public static final String BLANK_ID_EXCEPTION_MESSAGE = "Keycloak ID не может быть null или пустым";
    public static final String NOT_FOUND_USER_BY_KEYCLOAK_ID = "Не найден пользователь с таким KeycloakId";
    public static final String BLANK_TOKEN_EXCEPTION_MESSAGE = "Token не может быть null или пустым";
    public static final String PASSPORT_ID_ERROR = "Id паспорта не валиден";
    public static final String INDIVIDUAL_USER_CREATE_EMAIL_SENT =
        "Регистрация пройдена успешно. Подтвердите почту, для завершения регистрации";
    public static final String USERNAME_TAKEN = "Такой пользователь уже существует";
    public static final String ERROR_FORBIDDEN = "Доступ заблокирован";
    public static final String RESET_PASSWORD_EMAIL_MESSAGE = "Ссылка для восстановления пароля отправлена на почту";
    public static final String NOT_FOUND_CLIENT_BY_PHONE = "Пользователя с таким телефоном нет";
}
