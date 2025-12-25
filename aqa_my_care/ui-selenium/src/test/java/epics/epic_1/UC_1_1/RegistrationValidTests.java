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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import pages.AuthorizationPage;
import pages.RegistrationPage;
import waits.WaitsUtils;

@DisplayName("Регистрация с валидными данными")
public class RegistrationValidTests extends BaseTests {

    AuthorizationPage authPage;
    RegistrationPage regPage;
    WaitsUtils waitsUtils = new WaitsUtils();

    @BeforeEach
    public void preconditions() {
        authPage = mainPage.getOldAuthorizationPage();
        regPage = authPage.clickAccountQuestion();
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
    @DisplayName("Регистрация с валидными данными")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void validDataRegistrationTest() {
        regPage.setValidDataFirstStep("Иван", "Грозный", "Васильевич", "88005553535", "25.08.1530");
        regPage.clickNextButton();
        regPage.setValidDataSecondStep("alabama@mail.ru", "Chesnok14_2@");
        regPage.clickAgreementCheckBox();
        regPage.clickRegistrationButton();
        waitsUtils.waitUrlContent("http://172.17.1.36/ce7cc27d3a397f9eff87.pdf");
        Assertions.assertEquals("http://172.17.1.36/auth", RegistrationPage.getCurrentUrl(), "регистрация с валидными данными не прошла");
    }
}