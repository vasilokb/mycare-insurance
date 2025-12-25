package epics.epic_10.US_10_4;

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
import pages.AutoInsuranceHomePage;
import core.BaseTests;
import pages.BasePage;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag(MyCareAnnotation.POSITIVE)
@Tag(AnnotationForTag.UI)
@Epic(AnnotationForEpic.EPIC_10)
@Severity(SeverityLevel.NORMAL)
@Feature("Главная страница автострахования")
@Story("US-10.4 Главная страница автострахования")
@Owner("Михаил Кобцев")
@DisplayName("Тесты главной страницы автострахования")
public class AutoInsuranceHomeTests extends BaseTests {

    private AutoInsuranceHomePage autoInsuranceHomePage;

    @BeforeEach
    public void setup() {
        autoInsuranceHomePage = new AutoInsuranceHomePage();
    }

    @Test
    @DisplayName("Проверка блока 'Информация'")
    @Description("Элементы блока 'Информация' отображаются корректно.")
    public void infoFieldDisplaysAllBlocksTest() {
        autoInsuranceHomePage.clickInfoField();
        assertTrue(autoInsuranceHomePage.isPolicyHelpCasesVisible(),
                "Блок 'В каких случаях поможет полис' не отображается.");
        assertTrue(autoInsuranceHomePage.isPolicyDocumentsInfoVisible(),
                "Блок с информацией о документах не отображается.");
    }

    @Test
    @DisplayName("Блок 'Условия'")
    @Description("Элементы блока 'Условия' отображаются корректно.")
    public void conditionsFieldDisplaysAllBlocksTest() {
        autoInsuranceHomePage.clickConditionsField();
        assertTrue(autoInsuranceHomePage.getAutoRequirementsList().size() > 0,
                "Список требований для автострахования не отображается.");
        assertTrue(autoInsuranceHomePage.getAutoInsuranceOverviewText().contains("Автострахование в «MyCare»"),
                "Блок с обзором автострахования не отображается.");
    }

    @Test
    @DisplayName("Блок 'Частые вопросы'")
    @Description("Блоки из раздела 'Частые вопросы' отображаются корректно.")
    public void questionsFieldDisplaysAllBlocksTest() {
        autoInsuranceHomePage.clickQuestionsField();
        assertTrue(autoInsuranceHomePage.isPolicyExclusionsQuestionVisible(),
                "Блок 'Какие есть исключения из страхового покрытия?' не отображается.");
        assertTrue(autoInsuranceHomePage.isMultiCountryPolicyQuestionVisible(),
                "Блок 'Как оформить полис на несколько стран?' не отображается.");
        assertTrue(autoInsuranceHomePage.isTravelPolicyInTripQuestionVisible(),
                "Блок 'Могу ли я оформить полис, находясь в поездке?' не отображается.");
        assertTrue(autoInsuranceHomePage.isOsagoVsKaskoQuestionVisible(),
                "Блок 'Чем отличается ОСАГО от КАСКО?' не отображается.");
        assertTrue(autoInsuranceHomePage.isInsuranceCaseActionQuestionVisible(),
                "Блок 'Что делать при наступлении страхового случая?' не отображается.");
    }

    @Test
    @DisplayName("Переход по кнопке 'Оформить'")
    @Description("При клике на кнопку 'Оформить' происходит переход на страницу оформления полиса.")
    public void checkoutButtonRedirectsToFormPageTest() {
        autoInsuranceHomePage.clickCheckoutButton();
        assertEquals(BasePage.getCurrentUrl(),
                "http://172.17.1.36/insurance/car/filling",
                "Переход на страницу оформления полиса не выполнен.");
    }

    @Test
    @DisplayName("Переход по кнопке 'Регистрация'")
    @Description("При клике на кнопку 'Регистрация' происходит переход на страницу авторизации.")
    public void registrationButtonRedirectsToAuthPageTest() {
        autoInsuranceHomePage.clickRegistrationButton();
        assertEquals(BasePage.getCurrentUrl(),
                "http://172.17.1.36/auth",
                "Переход на страницу авторизации не выполнен.");
    }
}
