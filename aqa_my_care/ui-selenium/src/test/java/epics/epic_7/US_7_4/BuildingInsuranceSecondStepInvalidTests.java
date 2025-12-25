package epics.epic_7.US_7_4;
import core.BaseTests;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.BuildingsInsurancePage;
import utils.DatesForTests;


    public class BuildingInsuranceSecondStepInvalidTests extends BaseTests {
    static BuildingsInsurancePage buildingsPage;
    static DatesForTests datesForTests = new DatesForTests();

    @BeforeAll
    public static void preconditions() {
        buildingsPage = new BuildingsInsurancePage();
        DatesForTests datesForTests = new DatesForTests();
        buildingsPage.setFirstValidData();
        buildingsPage.getSendApplicationButton().click();
    }


    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Отправка заявки с незаполненными полями, на этапе \"Оформление\"")
    @Description("Тест проверяет появление ошибок под полями при попытке оформить зявку на этапе \"Оформление\" с пустыми полями")
    @Owner("Бусыгин Виталий")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/36424")
    @Order(1)
    @Test
    @Severity(value = SeverityLevel.CRITICAL)
    public void emptyFieldsChecker () {
        buildingsPage.getSendButton().click();
        Assertions.assertFalse(buildingsPage.getStartDateFieldError().getText().isEmpty());
        Assertions.assertFalse(buildingsPage.getEndDateFieldError().getText().isEmpty());
        Assertions.assertFalse(buildingsPage.getCheckBoxError().getText().isEmpty());
    }

    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка валидации данных в поле \"Дата начала страхования\"")
    @Description("Тест проверяет валидацию данных, появление ошибок в поле \"Дата начала страхования\"")
    @Owner("Бусыгин Виталий")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/36424")
    @Order(2)
    @ParameterizedTest
    @Severity(value = SeverityLevel.CRITICAL)
    @ValueSource(strings = {"аБвГ", "~@#$%^&*()_+}", "abc", "999999"})
    public void invalidStartInsuranceDate(String date) {
        buildingsPage.setInsuranceStartDate(date);
        buildingsPage.getSendButton().click();
        Assertions.assertFalse(buildingsPage.getStartDateFieldError().getText().isEmpty());
    }


    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка валидации данных в поле \"Дата окончания страхования\"")
    @Description("Тест проверяет валидацию данных, появление ошибок  в поле \"Дата окончания страхования\"")
    @Owner("Бусыгин Виталий")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/36424")
    @Order(3)
    @ParameterizedTest
    @Severity(value = SeverityLevel.CRITICAL)
    @ValueSource(strings = {"аБвГ", "~@#$%^&*()_+}", "abc", "999999"})
    public void invalidEndInsuranceDate(String date) {
        buildingsPage.setInsuranceEndDate(date);
        buildingsPage.getSendButton().click();
        Assertions.assertFalse(buildingsPage.getEndDateFieldError().getText().isEmpty());
    }


    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка валидации данных в поле \"Дата окончания страхования\" относительно данных в поле \"Дата начала страхования\"")
    @Description("Тест проверяет валидацию данных, когда дата окончания страхования предшествует дате начала страхования")
    @Owner("Бусыгин Виталий")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/36424")
    @Order(4)
    @Test
    @Severity(value = SeverityLevel.CRITICAL)
    public void wrongDatesChecker() {
        buildingsPage.setInsuranceStartDate(datesForTests.getNextWeekDate());
        buildingsPage.setInsuranceEndDate(datesForTests.getCurrentDate());
        buildingsPage.checkCheckbox(buildingsPage.getAgreementCheckbox());
        buildingsPage.getSendButton().click();
        Assertions.assertFalse(buildingsPage.getStartDateFieldError().getText().isEmpty());
    }
}
