package user_service.UsSr_19;

import constants.base.Constants;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class Authorization {

    public static final String URL_EMAIL = Constants.BaseConstants.BASE_URI_DEV.getValue() + Constants.PortsConstants.PORT_USER_DATA_NEW.getValue() + "/api/v1/user-service/auth";
    public static final String URL_PHONE = Constants.BaseConstants.BASE_URI_DEV.getValue() + Constants.PortsConstants.PORT_USER_DATA_NEW.getValue() + "/api/v1/user-service/auth/phone";
    public static final String INVALID_URL = Constants.BaseConstants.BASE_URI_DEV.getValue() + Constants.PortsConstants.PORT_USER_DATA_NEW.getValue() + "/api/v1/user-service/auth/111";

    @Step("Данные для авторизации через email")
    private static Map<String, Object> getEmailData() {
        Map<String, Object> data = new HashMap<>();
        data.put("email", "company@company.com");
        data.put("password", "ln&E7GshRlZ)z$jpWy*?Db");
        return data;
    }

    @Step("Данные для авторизации через phone")
    private static Map<String, Object> getPhoneData() {
        Map<String, Object> data = new HashMap<>();
        data.put("phone", "+74033373156");
        data.put("password", "ln&E7GshRlZ)z$jpWy*?Db");
        return data;
    }

    @Step("Данные для некорректного phone")
    private static Map<String, Object> getWrongPhoneData() {
        Map<String, Object> data = new HashMap<>();
        data.put("phone", "+1111111111");
        data.put("password", "ln&E7GshRlZ)z$jpWy*?Db");
        return data;
    }

    @Step("Данные для пустого phone")
    private static Map<String, Object> getEmptyPhoneData() {
        Map<String, Object> data = new HashMap<>();
        data.put("phone", "");
        data.put("password", "ln&E7GshRlZ)z$jpWy*?Db");
        return data;
    }

    @Step("Данные для некорректного email")
    private static Map<String, Object> getWrongEmailData() {
        Map<String, Object> data = new HashMap<>();
        data.put("email", "company@company.");
        data.put("password", "ln&E7GshRlZ)z$jpWy*?Db");
        return data;
    }

    @Step("Данные для пустого email")
    private static Map<String, Object> getEmptyEmailData() {
        Map<String, Object> data = new HashMap<>();
        data.put("email", "");
        data.put("password", "ln&E7GshRlZ)z$jpWy*?Db");
        return data;
    }

    @Step("Данные для некорректного password")
    private static Map<String, Object> getWrongPasswordData() {
        Map<String, Object> data = new HashMap<>();
        data.put("email", "company@company.com");
        data.put("password", "11111");
        return data;
    }

    @Step("Данные для пустого password")
    private static Map<String, Object> getEmptyPasswordData() {
        Map<String, Object> data = new HashMap<>();
        data.put("email", "company@company.com");
        data.put("password", "");
        return data;
    }

    @Step("Данные для НЕ зарегистрированного пользователя")
    private static Map<String, Object> getUnregisteredUserData() {
        Map<String, Object> data = new HashMap<>();
        data.put("email", "customer@customer.com");
        data.put("password", "ln&E7GshRlZ)z$jpWy*?Db");
        return data;
    }

    @Step("Данные для авторизации без подтверждения email")
    private static Map<String, Object> getNotConfirmEmailData() {
        Map<String, Object> data = new HashMap<>();
        data.put("email", "user321@example.com");
        data.put("password", "ln&E7GshRlZ)z$jpWy*?Db");
        return data;
    }

    @Step("Успешная авторизация через email")
    public static Response successfulAuthEmail() {
        return given()
                .spec(Specifications.requestSpecification(URL_EMAIL))
                .log().all()
                .body(getEmailData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationCreated200())
                .extract()
                .response();
    }

    @Step("Успешная авторизация через phone")
    public static Response successfulAuthPhone() {
        return given()
                .spec(Specifications.requestSpecification(URL_PHONE))
                .log().all()
                .body(getPhoneData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationCreated200())
                .extract()
                .response();
    }

    @Step("Авторизация с некорректным email")
    public static Response authWithWrongEmail() {
        return given()
                .spec(Specifications.requestSpecification(URL_EMAIL))
                .log().all()
                .body(getWrongEmailData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationBadRequest400())
                .extract()
                .response();
    }

    @Step("Авторизация с некорректным password")
    public static Response authWithWrongPassword() {
        return given()
                .spec(Specifications.requestSpecification(URL_EMAIL))
                .log().all()
                .body(getWrongPasswordData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationUnauthorized401())
                .extract()
                .response();
    }

    @Step("Авторизация с некорректным phone")
    public static Response authWithWrongPhone() {
        return given()
                .spec(Specifications.requestSpecification(URL_PHONE))
                .log().all()
                .body(getWrongPhoneData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationNotFound404())
                .extract()
                .response();
    }

    @Step("Авторизация с пустым email")
    public static Response authWithEmptyEmail() {
        return given()
                .spec(Specifications.requestSpecification(URL_EMAIL))
                .log().all()
                .body(getEmptyEmailData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationBadRequest400())
                .extract()
                .response();
    }

    @Step("Авторизация с пустым password")
    public static Response authWithEmptyPassword() {
        return given()
                .spec(Specifications.requestSpecification(URL_EMAIL))
                .log().all()
                .body(getEmptyPasswordData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationUnauthorized401())
                .extract()
                .response();
    }

    @Step("Авторизация с пустым phone")
    public static Response authWithEmptyPhone() {
        return given()
                .spec(Specifications.requestSpecification(URL_PHONE))
                .log().all()
                .body(getEmptyPhoneData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationBadRequest400())
                .extract()
                .response();
    }

    @Step("Авторизация НЕ зарегистрированного пользователя")
    public static Response authNotRegisteredUser() {
        return given()
                .spec(Specifications.requestSpecification(URL_EMAIL))
                .log().all()
                .body(getUnregisteredUserData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationNotFound404())
                .extract()
                .response();
    }

    @Step("Авторизация с некорректным URL")
    public static Response authWithInvalidUrl() {
        return given()
                .spec(Specifications.requestSpecification(INVALID_URL))
                .log().all()
                .body(getEmailData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationNotFound404())
                .extract()
                .response();
    }

    @Step("Авторизация без подтверждения email")
    public static Response authWithoutConfirmEmail() {
        return given()
                .spec(Specifications.requestSpecification(URL_EMAIL))
                .log().all()
                .body(getNotConfirmEmailData())
                .post()
                .then()
                .log().all()
                .spec(Specifications.responseSpecificationForbidden403())
                .extract()
                .response();
    }
}


