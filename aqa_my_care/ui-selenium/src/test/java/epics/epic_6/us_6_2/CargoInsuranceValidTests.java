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
import org.openqa.selenium.NoSuchElementException;
import pages.CargoInsurancePage;
import utils.DatesForTests;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag(AnnotationForTag.UI)
@TypeOfTest(MyCareAnnotation.POSITIVE)
@Epic(AnnotationForEpic.EPIC_6)
@Feature(value = "Страхование грузов")
@Story(value = "US-6.2 Создание заявки на оформление полиса страхования грузов")
@Owner(value = "Бусыгин Виталий")
@TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/34155")
@Severity(value = SeverityLevel.CRITICAL)
@DisplayName("Позитивные тесты на заполнение форм валидными данными")
public class CargoInsuranceValidTests extends BaseTests {

    private CargoInsurancePage cargoPage;
    private DatesForTests datesForTests;

    @BeforeEach
    public void preconditions() {
        cargoPage = new CargoInsurancePage();
        datesForTests = new DatesForTests();
        cargoPage.setValidData();
    }

    @Test
    @DisplayName("Проверка расчёта стоимости полиса по заданным коэффициентам")
    public void firstStepPolicyRegTest() {
        Assertions.assertAll(
                () -> assertEquals(cargoPage.getChosenPeriod().getText(),
                        "Постоянная", "Не соответствует периодичность грузоперевозок"),
                () -> assertEquals(cargoPage.getChosenCost().getText(),
                        "100000.00", "Не соответствует стоимость груза"),
                () -> assertEquals(cargoPage.getChosenCargoType().getText(),
                        "Скоропортящийся", "Не соответствует тип груза"),
                () -> assertEquals(cargoPage.getChosenTransport().getText(),
                        "комбинированный", "Не соответствуют тип транспорта"),
                () -> assertEquals(cargoPage.getExactCalculation().getText(),
                        "507.00 ₽", "Точный расчёт неверен")
        );
    }

    @Test
    @DisplayName("Проверка перехода на этап \"Оформление\"")
    public void secondStageTransitionTest() {
        cargoPage.getSendApplicationButton().click();
        Assertions.assertTrue(cargoPage.getFirstNameField().isDisplayed(),
                "Переход на этап оформления не произошел");
    }

    @Test
    @DisplayName("Проверка отправки заявки с валидными данными")
    public void secondStepPolicyRegTest() {
        cargoPage.getSendApplicationButton().click();
        cargoPage.setSecondValidData();
        cargoPage.setInsuranceStartDate(datesForTests.getCurrentDate());
        cargoPage.setInsuranceEndDate(datesForTests.getNextWeekDate());
        try {
            Assertions.assertTrue(cargoPage.getSuccessfulSending().isDisplayed());
        } catch (NoSuchElementException exception) {
            Assertions.fail("Заявка не отправлена");
        }
    }
}