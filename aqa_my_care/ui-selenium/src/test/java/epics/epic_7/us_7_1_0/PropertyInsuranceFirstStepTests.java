package epics.epic_7.us_7_1_0;

import core.BaseTests;
import dictionary.TypeOfTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.PropertyInsurancePage;

import static dictionary.MyCareAnnotation.NEGATIVE;
import static io.qameta.allure.Allure.step;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TypeOfTest(NEGATIVE)
@Epic(value = "UI")
@Feature(value = "PROPERTY SERVICE")
@Story(value = "US-7.1.0")
@Owner(value = "Фигурина Наташа")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-1727", url = "https://jira.astondevs.ru/browse/MYCR-1727")
public class PropertyInsuranceFirstStepTests extends BaseTests {

    private static PropertyInsurancePage propertyInsurancePage;

    @BeforeAll

        public static void setUp() {
            // Обеспечьте правильную инициализацию драйвера, если это необходимо
            propertyInsurancePage = new PropertyInsurancePage();
    }

    @Description("Проверка отправки заявки с пустыми полями на этапе РАСЧЕТ")
    @Test
    public void checkEmptyFieldsTest() {
        step("Проверка отображения сообщений об ошибке при незаполненном поле", () -> {
            Assertions.assertAll(
                    () -> assertTrue(propertyInsurancePage.getCity().isDisplayed(),
                            "Отсутствует ошибка под полем ГОРОД"),
                    () -> assertTrue(propertyInsurancePage.getFlatSquareElement().isDisplayed(),
                            "Отсутствует ошибка под полем ПЛОЩАДЬ КВАРТИРЫ"),
                    () -> assertTrue(propertyInsurancePage.getPropertyValue().isDisplayed(),
                            "Отсутствует ошибка под полем СТОИМОСТЬ ИМУЩЕСТВА"),
                    () -> assertTrue(propertyInsurancePage.getRisksCovered().isDisplayed(),
                            "Отсутствует ошибка под полем ПОКРЫВАЕМЫЕ РИСКИ")
            );
        });
    }

    @Description("Проверка валидации поля ПЛОЩАДЬ КВАРТИРЫ")
    @ParameterizedTest
    @ValueSource(strings = {"1", "17", "1000", "20005", "-7", "!", "gh", "ми6р"})
    public void checkFieldFlatSquareInvalidValueTest(String squareValue) {
        propertyInsurancePage.setFlatSquare(squareValue);
        propertyInsurancePage.getSubmitButton().click();

        step("Проверка валидации поля ПЛОЩАДЬ КВАРТИРЫ", () -> {
            Assertions.assertFalse(propertyInsurancePage.getFlatSquareErrorMessage().getText().isEmpty(), "Отсутствует валидация по полю");
        });
    }
}
