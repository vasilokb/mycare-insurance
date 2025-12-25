package epics.epic_6.us_6_2_1;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.BasePage;
import pages.CargoInsuranceHomePage;
import core.BaseTests;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag(MyCareAnnotation.POSITIVE)
@Tag(AnnotationForTag.UI)
@Epic(AnnotationForEpic.EPIC_6)
@Feature("Страхование грузов")
@Story("US-6.2.1 Стартовая страница страхования грузов")
@Severity(SeverityLevel.CRITICAL)
@Owner("Михаил Кобцев")
@DisplayName("Тесты стартовой страницы страхования грузов")
public class CargoInsuranceHomeTests extends BaseTests {

    private CargoInsuranceHomePage cargoInsuranceHomePage;

    @BeforeEach
    public void setup() {
        cargoInsuranceHomePage = new CargoInsuranceHomePage();
    }

    @Test
    @DisplayName("Проверка видимости блоков 'Информация'")
    @Description("Проверяем, что при клике на вкладку 'Информация' отображаются соответствующие блоки.")
    public void infoFieldDisplaysCorrectBlocksTest() {
        cargoInsuranceHomePage.clickInfoField();
        assertTrue(cargoInsuranceHomePage.isInfoBlocksVisible(), "Блоки 'Информация' не отображаются корректно.");
    }

    @Test
    @DisplayName("Проверка видимости блоков 'Условия'")
    @Description("Проверяем, что при клике на вкладку 'Условия' отображаются соответствующие блоки.")
    public void conditionsFieldDisplaysCorrectBlocksTest() {
        cargoInsuranceHomePage.clickConditionsField();
        assertTrue(cargoInsuranceHomePage.isConditionsBlocksVisible(), "Блоки 'Условия' не отображаются корректно.");
    }

    @Test
    @DisplayName("Проверка видимости блоков 'Частые вопросы'")
    @Description("Проверяем, что при клике на вкладку 'Частые вопросы' отображаются соответствующие блоки.")
    public void questionsFieldDisplaysCorrectBlocksTest() {
        cargoInsuranceHomePage.clickQuestionsField();
        assertTrue(cargoInsuranceHomePage.isQuestionsBlocksVisible(),"Блоки 'Частые вопросы' не отображаются корректно.");
    }

    @Test
    @DisplayName("Проверка перехода по кнопке 'Оформить'")
    @Description("Проверяем, что при клике на кнопку 'Оформить' происходит переход на страницу оформления полиса.")
    public void checkoutButtonRedirectsToCorrectPageTest() {
        cargoInsuranceHomePage.clickCheckoutButton();
        assertEquals(BasePage.getCurrentUrl(),
                "http://172.17.1.36/corporate-insurance/insurance-cargo/form",
                "Переход на страницу оформления полиса не выполнен.");
    }

    @Test
    @DisplayName("Проверка перехода по кнопке 'Регистрация'")
    @Description("Проверяем, что при клике на кнопку 'Регистрация' происходит переход на страницу авторизации.")
    public void registrationButtonRedirectsToAuthPageTest() {
        cargoInsuranceHomePage.clickRegistrationButton();
        assertEquals(BasePage.getCurrentUrl(),
                "http://172.17.1.36/auth",
                "Переход на страницу авторизации не выполнен.");
    }
}
