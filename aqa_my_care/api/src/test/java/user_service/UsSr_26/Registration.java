package user_service.UsSr_26;


import constants.base.Constants;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class Registration {
    public final static String URL = (Constants.BaseConstants.BASE_URI_DEV.getValue() + Constants.PortsConstants.PORT_USER_DATA_NEW.getValue() + "/api/v1/user-service/registration/company");
    public final static String INVALID_URL = (Constants.BaseConstants.BASE_URI_DEV.getValue() + Constants.PortsConstants.PORT_USER_DATA_NEW.getValue() + "/api/v1/user-service/registration/company111");

    @Step("Данные для регистрации пользователя")
    public static Map<String, Object> getRegistrationData() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String userNumber = timestamp.substring(timestamp.length() - 4);

        Map<String, Object> data = new HashMap<>();
        // Изменяемые поля
        data.put("email", "autotest.user" + userNumber + "@example.com");
        data.put("firstName", "Автотест");
        data.put("phone", "+7999" + userNumber + "123");

        // Постоянные поля
        data.put("password", "Dm5?HOyA*T1gQzSSsBMnaA*7XnqhZZ^a$2hB");
        data.put("lastName", "Иванов");
        data.put("middleName", "Иванович");
        data.put("birthDate", "2025-06-02");
        data.put("gender", "MALE");
        data.put("inn", "1111111111");
        data.put("companyName", "Рога и Копыта");
        return data;
    }

    // Для проверки отсутствия обязательных полей
    public enum RequiredField {
        EMAIL("email"),
        PASSWORD("password"),
        FIRST_NAME("firstName"),
        LAST_NAME("lastName"),
        PHONE("phone"),
        BIRTH_DATE("birthDate"),
        GENDER("gender"),
        INN("inn"),
        COMPANY_NAME("companyName");

        private final String fieldName;

        RequiredField(String fieldName) {
            this.fieldName = fieldName;
        }

        public String getFieldName() {
            return fieldName;
        }
    }

    // Для проверки некорректных значений
    public enum FileValidation {
        EMAIL("email", "invalid-email", "Некорректный email"),
        FIRST_NAME("firstName", "", "Имя обязательно"),
        PHONE("phone", "SHORT_PHONE", "Номер телефона слищком короткий"),

        // Постоянные поля
        PASSWORD("password", "", "Пароль обязателен"),
        LAST_NAME("lastName", "", "Фамилия обязательна"),
        MIDDLE_NAME("middleName", "VeryLongMiddleNameExceedingMaximumAllowedLength", "Слишком длинное отчество"),
        BIRTH_DATE("birthDate", "1800-06-02", "Некорректная дата рождения"),
        GENDER("gender", "INVALID", "Некорректный пол"),
        INN("inn", "123", "Некорректный ИНН"),
        COMPANY_NAME("companyName", "", "Название компании обязательно");

        private final String fieldName;
        private final Object invalididValue;
        private final String expectedError;

        FileValidation(String fieldName, Object invalididValue, String expectedError) {
            this.fieldName = fieldName;
            this.invalididValue = invalididValue;
            this.expectedError = expectedError;
        }

        public String getFieldName() {
            return fieldName;
        }

        public Object getInvalididValue() {
            return invalididValue;
        }

        public String getExpectedError() {
            return expectedError;
        }
    }

    // Успешная регистрация
    @Step("Успешная регистрация - статус 201")
    public static Response successfulRegistration() {
        return given()
                .spec(Specifications.requestSpecification(URL))
                .log().all()
                .body(getRegistrationData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationCreated201())
                .extract()
                .response();
    }

    // НЕ правильный URL
    @Step("Регистрация с некорректным URL - статус 400")
    public static Response registrationWithInvalidUrl() {
        return given()
                .spec(Specifications.requestSpecification(INVALID_URL))
                .log().all()
                .body(getRegistrationData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationNotFound404())
                .extract()
                .response();
    }

    // Отсутствуют обязательные поля
    @Step("Регистрация без обязательных полей - статус 400")
    public static Response registrationWithoutRequiredField(String fieldName) {
        Map<String, Object> date = getRegistrationData();
        date.remove(fieldName);

        return given()
                .spec(Specifications.requestSpecification(URL))
                .log().all()
                .body(date)
                .when()
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationBadRequest400())
                .extract()
                .response();

    }

    // Пользователь уже существует
    @Step("Регистрация существующего пользователя - статус 409")
    public static Response duplicateUser() {
        Map<String, Object> userDate = getRegistrationData();

        given()
                .spec(Specifications.requestSpecification(URL))
                .log().all()
                .body(userDate)
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationCreated201());

        return given()
                .spec(Specifications.requestSpecification(URL))
                .log().all()
                .body(userDate)
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationConflict409())
                .extract()
                .response();
    }

    // НЕ правильные параметры
    @Step("Переданы неправильные параметры - статус 400")
    public static Response incorrectParameters(FileValidation fileValidation) {
        Map<String, Object> date = getRegistrationData();

        // Для номера телефона
        if (fileValidation.getFieldName().equals("phone")) {
            String shortPhone = "+7" + ThreadLocalRandom.current().nextInt(100, 1000);
            date.put("phone", shortPhone);
        } else {
            date.put(fileValidation.getFieldName(), fileValidation.getInvalididValue());
        }
        return given()
                .spec(Specifications.requestSpecification(URL))
                .log().all()
                .body(date)
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationBadRequest400())
                .extract()
                .response();

    }


}

