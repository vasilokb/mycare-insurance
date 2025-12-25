package epics.epic_6.us_6_2;

import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import dictionary.TypeOfTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.TmsLink;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.CargoInsurancePage;
import utils.DatesForTests;

@Tag(AnnotationForTag.UI)
@TypeOfTest(MyCareAnnotation.NEGATIVE)
@Epic(AnnotationForEpic.EPIC_6)
@Feature(value = "Страхование грузов")
@Story(value = "US-6.2 Создание заявки на оформление полиса страхования грузов")
@Owner(value = "Бусыгин Виталий")
@TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/35012")
@Severity(value = SeverityLevel.CRITICAL)
@DisplayName("Негативные тесты оформления полиса страхования грузов на этапе - Оформление")
public class CargoInsuranceSecondStepInvalidTests extends BaseTests {

    private CargoInsurancePage cargoPage;
    private DatesForTests datesForTests;

    @BeforeEach
    public void preconditions() {
        cargoPage = new CargoInsurancePage();
        datesForTests = new DatesForTests();
        cargoPage.setValidData();
        cargoPage.getSendApplicationButton().click();
    }

    @Test
    @DisplayName("Отправка заявки с незаполненными полями, на этапе \"Оформление\"")
    public void emptyFieldsCheckerTest() {
        cargoPage.getSendButton().click();
        Assertions.assertFalse(cargoPage.getStartDateError().getText().isEmpty(), "Отсутствует ошибка под полем \"Дата начала страхования\"");
        Assertions.assertFalse(cargoPage.getEndDateError().getText().isEmpty(), "Отсутствует ошибка под полем \"Дата окончания страхования\"");
        Assertions.assertFalse(cargoPage.getCheckBoxError().getText().isEmpty(), "Отсутствует ошибка под чекбоксом \"Даю согласие на сбор и обработку персональных данных\"");
    }

    @ParameterizedTest
    @DisplayName("Проверка валидации данных в поле \"Дата начала страхования\"")
    @ValueSource(strings = {"аБвГ", "~@#$%^&*()_+}", "abc"})
    public void invalidStartInsuranceDateTest(String date) {
        cargoPage.setInsuranceStartDate(date);
        cargoPage.getSendButton().click();
        Assertions.assertFalse(cargoPage.getStartDateError().getText().isEmpty(), "В поле \"Дата начала страхования\" присутствует возможность вводить спецсимволы и буквы");
    }

    @ParameterizedTest
    @DisplayName("Проверка валидации данных в поле \"Дата окончания страхования\"")
    @ValueSource(strings = {"аБвГ", "~@#$%^&*()_+}", "abc"})
    public void invalidEndInsuranceDateTest(String date) {
        cargoPage.setInsuranceEndDate(date);
        cargoPage.getSendButton().click();
        Assertions.assertFalse(cargoPage.getEndDateError().getText().isEmpty(), "В поле \"Дата окончания страхования\" присутствует возможность вводить спецсимволы и буквы");
    }

    @Test
    @DisplayName("Проверка валидации данных в поле \"Дата окончания страхования\" относительно данных в поле \"Дата начала страхования\"")
    public void wrongDatesCheckerTest() {
        cargoPage.setInsuranceStartDate(datesForTests.getNextWeekDate());
        cargoPage.setInsuranceEndDate(datesForTests.getCurrentDate());
        cargoPage.checkCheckbox(cargoPage.getAgreementCheckbox());
        cargoPage.getSendButton().click();
        Assertions.assertFalse(cargoPage.getEndDateError().getText().isEmpty(), "Отсутствует ошибка под полем \"Дата окончания страхования\"");
    }
}