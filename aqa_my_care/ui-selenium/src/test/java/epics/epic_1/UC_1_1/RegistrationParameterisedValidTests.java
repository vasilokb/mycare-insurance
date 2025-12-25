package epics.epic_1.UC_1_1;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import core.BaseTests;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.RegistrationPage;
import waits.WaitsUtils;


@DisplayName("Регистрация")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RegistrationParameterisedValidTests extends BaseTests {

    static RegistrationPage regPage;
    static WaitsUtils waitsUtils = new WaitsUtils();

    @BeforeAll
    public static void preconditions() {
        regPage = mainPage.getOldAuthorizationPage().clickAccountQuestion();
        waitsUtils.implicitlyWaits();
    }

    @AfterAll
    public static void endTest() {
        driver.quit();
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Имя")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"А", "Аякиносовгагвррврыщарыгрк-шарыгкпврыиаоы", "Вадим"})
    public void checkFirstNameFieldTest(String name) {
        regPage.setDataToField(regPage.getFirstNameField(), name);
        Assertions.assertFalse(regPage.checkErrorFillingOfElement());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Фамилия")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"А", "Аякиносовгагврвррыщарыгрк-шарыгкпврыиаоы", "Вадим"})
    public void checkLastNameFieldTest(String name) {
        regPage.setDataToField(regPage.getLastNameField(), name);
        Assertions.assertFalse(regPage.checkErrorFillingOfElement());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Отчество")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"А", "Аякиносовгагврыврыщарыгркшарыгкпврыиаоы", "Вадим"})
    public void checkMiddleNameFieldTest(String name) {
        regPage.setDataToField(regPage.getMiddleNameField(), name);
        Assertions.assertFalse(regPage.checkErrorFillingOfElement());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля номер телефона")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"8005553535", "9999999999"})
    public void checkPhoneNumberFieldTest(String number) {
        regPage.setDataToField(regPage.getPhoneNumberField(), number);
        Assertions.assertFalse(regPage.checkErrorFillingOfElement());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Дата рождения")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"01.01.1900", "11.11.1999", "31.12.2005"})
    public void checkBirthDateFieldTest(String date) {
        regPage.setDataToField(regPage.getBirthDateField(), date);
        Assertions.assertFalse(regPage.checkErrorFillingOfElement());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Test
    @DisplayName("Переход на вторую страницу формы")
    @Severity(SeverityLevel.NORMAL)
    public void clickNextTest() {
        regPage.clickNextButton();
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Email")
    @ParameterizedTest
    @ValueSource(strings = {"aa@ma.ru", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa.ru"})
    public void checkEmailField(String email) {
        regPage.setDataToField(regPage.getEmailField(), email);
        Assertions.assertFalse(regPage.checkErrorFillingOfElement());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Пароль")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Aloha19_", "1vzA-Z0-9#?!@$%^&*-_"})
    public void checkPasswordFieldTest(String password) {
        regPage.setDataToField(regPage.getPasswordField(), password);
        Assertions.assertFalse(regPage.checkErrorFillingOfElement());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Повторите пароль")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Aloha19_", "1vzA-Z0-9#?!@$%^&*-_"})
    public void checkRepeatPasswordFieldTest(String password) {
        regPage.setDataToField(regPage.getRepeatPasswordField(), password);
        Assertions.assertFalse(regPage.checkErrorFillingOfElement());
    }
}