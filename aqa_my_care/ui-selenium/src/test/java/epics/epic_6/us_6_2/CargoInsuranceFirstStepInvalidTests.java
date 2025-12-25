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

import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag(AnnotationForTag.UI)
@TypeOfTest(MyCareAnnotation.NEGATIVE)
@Epic(AnnotationForEpic.EPIC_6)
@Feature(value = "Страхование грузов")
@Story(value = "US-6.2 Создание заявки на оформление полиса страхования грузов")
@Owner(value = "Бусыгин Виталий")
@TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/34261")
@Severity(value = SeverityLevel.CRITICAL)
@DisplayName("Негативные тесты оформления полиса страхования грузов на этапе - Расчёт")
public class CargoInsuranceFirstStepInvalidTests extends BaseTests {

    private CargoInsurancePage cargoPage;

    @BeforeEach
    public void preconditions() {
        cargoPage = new CargoInsurancePage();
    }

    @Test
    @DisplayName("Проверка отправки заявки с пустыми полями на этапе \"Расчёт\"")
    public void checkEmptyFieldsTest() {
        cargoPage.getSendApplicationButton().click();
        Assertions.assertAll(
                () -> assertTrue(cargoPage.getCargoCostFieldError().isDisplayed(),
                        "Отсутствует ошибка под полем \"Стоимость груза\""),
                () -> assertTrue(cargoPage.getCargoTypeEmptyError().isDisplayed(),
                        "Отсутствует ошибка под полем \"Тип груза\""),
                () -> assertTrue(cargoPage.getCargoDeliveryRegionEmptyError().isDisplayed(),
                        "Отсутствует ошибка под полем \"Регион доставки\""),
                () -> assertTrue(cargoPage.getTransportTypeEmptyError().isDisplayed(),
                        "Отсутствует ошибка под полем \"Тип доставки\"")
        );
    }

    @ParameterizedTest
    @DisplayName("Проверка валидации поля \"Стоимость груза\"")
    @ValueSource(strings = {"0", "Абв", "äöüÄÖÜß", "àâçéèêë", "NÑO", "éàòù", "한국의", "中国的", "日本の",
            "1000000000000000", "~@#$%^&*(€)_+|-", "10.9999"})
    public void checkCargoCostFieldTest(String cost) {
        cargoPage.setCargoCost(cost);
        cargoPage.getSendApplicationButton().click();
        assertTrue(cargoPage.getCargoCostFieldError().isDisplayed(), "Отсутствует валидация у поля \"Стоимость груза\"");
    }
}