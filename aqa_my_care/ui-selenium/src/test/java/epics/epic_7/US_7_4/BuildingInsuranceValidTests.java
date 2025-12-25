package epics.epic_7.US_7_4;

import core.BaseTests;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.NoSuchElementException;
import pages.BuildingsInsurancePage;
import utils.ActionsUtil;
import utils.DatesForTests;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Тесты на заполнение форм валидными данными")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    public class BuildingInsuranceValidTests extends BaseTests {

    ActionsUtil actions = new ActionsUtil(driver);
    static BuildingsInsurancePage buildingsPage;
    DatesForTests dates = new DatesForTests();

    @BeforeAll
    public static void preConditions() {
        buildingsPage = new BuildingsInsurancePage();
    }


    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка передачи введенных данных в быстрый расчёт")
    @Description("Тест проверяет передачу данных на панель быстрого расчёта и оценивает корректность точного расчёта")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/36184")
    @Owner("Бусыгин Виталий")
    @Order(1)
    @Test
    @Severity(value = SeverityLevel.CRITICAL)
    public void firstStepPolicyRegTest() {
        buildingsPage.setFirstValidData();
        Assertions.assertAll(
                () -> assertEquals(buildingsPage.getChosenCity().getText(), "Челябинск", "Не соответствует город"),
                () -> assertEquals(buildingsPage.getChosenYear().getText(), "2024", "Не соответствует год"),
                () -> assertEquals(buildingsPage.getChosenSquare().getText(), "99999", "Не соответствует площадь"),
                () -> assertEquals(buildingsPage.getChosenRisks().getText(), "Пожар, Затопление", "Не соответствуют риски"),
                () -> assertEquals(buildingsPage.getExactCalculation().getText(), "1583984,16", "Точный расчёт неверен")
        );
    }

    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка перехода на этап \"Оформление\"")
    @Description("Тест проверяет переход на этап \"Оформление\" при заполненных валидными данными полях")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/36184")
    @Owner("Бусыгин Виталий")
    @Order(2)
    @Test
    @Severity(value = SeverityLevel.CRITICAL)
    public void stageTransitionTest() {
        buildingsPage.getSendApplicationButton().click();
        Assertions.assertTrue(buildingsPage.getFirstNameField().isDisplayed(),
                "Переход на этап \"Оформление\" не произошел");
    }

    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка появления уведомления об успешной отправке заявки")
    @Description("Тест проверяет появление уведомления об успешной отправке при заполнении полей валидными данными")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/36774")
    @Owner("Бусыгин Виталий")
    @Order(3)
    @Test
    @Severity(value = SeverityLevel.NORMAL)
    public void secondStepPolicyRegTest() {
        buildingsPage.setSecondValidData();
        buildingsPage.setInsuranceStartDate(dates.getCurrentDate());
        buildingsPage.setInsuranceEndDate(dates.getNextWeekDate());
        buildingsPage.getSendButton().click();
        try {
            Assertions.assertTrue(buildingsPage.getSuccessfulSending().isDisplayed());
        } catch (NoSuchElementException exception) {
            Assertions.fail("Заявка не отправлена");
        }
    }
}



