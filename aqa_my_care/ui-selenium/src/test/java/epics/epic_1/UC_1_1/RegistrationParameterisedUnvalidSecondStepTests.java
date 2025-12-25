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
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.RegistrationPage;
import waits.WaitsUtils;

@DisplayName("Регистрация. Второй шаг")
public class RegistrationParameterisedUnvalidSecondStepTests extends BaseTests {

    static RegistrationPage regPage;
    static WaitsUtils waitsUtils = new WaitsUtils();

    @BeforeAll
    public static void preconditions() {
        regPage = mainPage.getOldAuthorizationPage().clickAccountQuestion();
        regPage.setValidDataFirstStep("Иван", "Грозный", "Васильевич", "88005553535", "25.08.1530");
        regPage.clickNextButton();
    }

    @AfterAll
    public static void endTest() {
        driver.quit();
    }

    @AfterEach
    public void afterEachCondotions() {
        regPage.setValidDataSecondStep("alabama@mail.ru", "Chesnok14_2@");
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Email")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"чтотам@mail.ru", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa.ru", "", "trgherf.@mail.ru", "trgherf@mail.ru.", "trgherf@mail..ru.", "trgherf@ma@il..ru.", "z@mail.ru", "zrew@", "sgrjnmail.ru", "wqeqwe dfsd@mail.ru"})
    public void checkEmailFieldTest(String email) {
        regPage.setDataToField(regPage.getEmailField(), email);
        Assertions.assertTrue(regPage.checkErrorFillingOfElement(), "поле принимает на ввод невалидные значения Email");
    }

    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_1)
    @Feature(value = "Авторизация/регистрация")
    @Story(value = "US-1.1 Регистрация физического лица")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Валидация поля Пароль")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Еуйцууц!2фвам", "Gre2@ew", "", "Zxc123###frtyughterd2", "zzxcfr5%dfs", "Nnsdbur%hisb", "NFDFENWHB$1ER", "Nnsdbur4hisb"})
    public void checkPasswordFieldTest(String password) {
        regPage.setDataToField(regPage.getPasswordField(), password);
        Assertions.assertTrue(regPage.checkErrorFillingOfElement(), "поле принимает на ввод невалидные значения пароля");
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
        regPage.setDataToField(regPage.getPasswordField(), password);
        regPage.setDataToField(regPage.getRepeatPasswordField(), password + password);
        regPage.clickAgreementCheckBox();
        regPage.clickRegistrationButton();
        Assertions.assertTrue(regPage.checkErrorFillingOfElement(), "поле принимает на ввод невалидные значения пароля (дубль)");
    }
}