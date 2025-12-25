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
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.RegistrationPage;
import waits.WaitsUtils;

@DisplayName("Регистрация. Первый шаг")
public class RegistrationParameterisedUnvalidFirstStepTests extends BaseTests {

    static RegistrationPage regPage;
    static WaitsUtils waitsUtils = new WaitsUtils();

    @BeforeAll
    public static void preconditions() {
        regPage = mainPage.getOldAuthorizationPage().clickAccountQuestion();
        waitsUtils.implicitlyWaits();
        regPage.setValidDataFirstStep("Иван", "Грозный", "Васильевич", "88005553535", "25.08.1530");
    }

    @AfterAll
    public static void endTest() {
        driver.quit();
    }

    @AfterEach
    public void afterEachConditions() {
        regPage.setValidDataFirstStep("Иван", "Грозный", "Васильевич", "88005553535", "25.08.1530");
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Имя")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"еееееееееееееееееееееееееееееееееееееееее", "", "Жене4ка", "Жене?ка", "Genexka", "Кто--там", "Кто  там"})
    public void checkFirstNameFieldTest(String name) {
        regPage.setDataToField(regPage.getFirstNameField(), name);
        Assertions.assertTrue(regPage.checkErrorFillingOfElement(), "поле принимает на ввод невалидные значения имени");
        regPage.clearField(regPage.getFirstNameField());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Фамилия")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"еееееееееееееееееееееееееееееееееееееееее", "", "Жене4ка", "Жене?ка", "Genexka", "Кто--там", "Кто  там"})
    public void checkLastNameFieldTest(String name) {
        regPage.setDataToField(regPage.getLastNameField(), name);
        Assertions.assertTrue(regPage.checkErrorFillingOfElement(), "поле принимает на ввод невалидные значения Фамилии");
        regPage.clearField(regPage.getLastNameField());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Отчество")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"еееееееееееееееееееееееееееееееееееееееее", "", "Жене4ка", "Жене?ка", "Genexka", "Кто--там", "Кто  там"})
    public void checkMiddleNameFieldTest(String name) {
        regPage.setDataToField(regPage.getMiddleNameField(), name);
        Assertions.assertTrue(regPage.checkErrorFillingOfElement(), "поле принимает на ввод невалидные значения Отчества");
        regPage.clearField(regPage.getMiddleNameField());
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля номер телефона")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"999999999", "", "799234444е", "7992 44444", "895438!714"})
    public void checkPhoneNumberFieldTest(String number) {
        regPage.setDataToField(regPage.getPhoneNumberField(), number);
        Assertions.assertTrue(regPage.checkErrorFillingOfElement(), "поле принимает на ввод невалидные значения номера телефона");
        regPage.clearField(regPage.getPhoneNumberField());
        regPage.refreshPage();
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Дата рождения")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"01.01.1843", "01.01.2023", "01.01.2077", ""})
    public void checkBirthDateFieldTest(String date) {
        regPage.setDataToField(regPage.getBirthDateField(), date);
        Assertions.assertFalse(regPage.checkErrorFillingOfElement(),"поле принимает на ввод невалидные значения даты рождения");
        regPage.refreshPage();
    }
}