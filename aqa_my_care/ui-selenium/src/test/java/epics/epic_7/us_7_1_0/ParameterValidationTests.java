package epics.epic_7.us_7_1_0;

import core.BaseTests;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import pages.PropertyInsurancePage;
import waits.WaitsUtils;
import java.util.Arrays;
import java.util.List;

import static com.codeborne.selenide.logevents.SelenideLogger.step;
import static dictionary.MyCareAnnotation.POSITIVE;

@TypeOfTest(POSITIVE)
@Epic("UI")
@Feature("PROPERTY SERVICE")
@Story("US-7.1.0")
@Owner("Домбровская Елизавета")
@Link(name = "MYCR-2356", url = "https://jira.astondevs.ru/browse/MYCR-2356")
public class ParameterValidationTests extends BaseTests {

    private static PropertyInsurancePage propertyInsurancePage;

    @BeforeAll
    public static void preconditions() {
        propertyInsurancePage = new PropertyInsurancePage();
        new WaitsUtils();
    }

    @Description("Проверка наличия всех значений в выпадающем списке 'Город'")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkAllCityOptions() {
        List<String> expectedCities = Arrays.asList("Москва", "Санкт-Петербург", "Нижний Новгород", "Екатеринбург");

        step("Проверка всех значений выпадающего списка 'Город'", () -> {
            boolean allValuesPresent = propertyInsurancePage.areAllDropDownValuesPresent(propertyInsurancePage.getCity(), expectedCities);
            Assertions.assertTrue(allValuesPresent, "Не все значения присутствуют в выпадающем списке 'Город'");
        });
    }
    @Description("Проверка корректности параметра 'Площадь квартиры'")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkFlatSquareParameter() {
        step("Ввод корректной площади квартиры '23'", () -> {
            propertyInsurancePage.enterFlatSquare("23");

            // Проверяем значение поля с площадью
            String flatSquare = propertyInsurancePage.getFlatSquare();
            Assertions.assertEquals("23", flatSquare, "Площадь не соответствует ожидаемой: " + flatSquare);
        });
    }

    @Description("Проверка корректности всех параметров выпадающего списка 'Стоимость имущества'")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkAllPropertyValueParameters() {
        List<String> expectedValues = Arrays.asList("До 100 тыс.", "100 тыс. - 200 тыс.", "Более 200 тыс.");

        step("Проверка всех значений выпадающего списка 'Стоимость имущества'", () -> {
            for (String value : expectedValues) {
                propertyInsurancePage.selectPropertyValue(value);
                Assertions.assertTrue(propertyInsurancePage.isPropertyValueSelected(value),
                        "Стоимость имущества не выбрана корректно: " + value);
                System.out.println("Параметр 'Стоимость имущества' успешно выбран: " + value);
            }
        });
    }

    @Description("Проверка корректности параметра 'Год постройки'")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkYearBuildParameter() {
        step("Ввод корректного года постройки '1969'", () -> {
            propertyInsurancePage.enterYearBuild("1969");
            Assertions.assertEquals("1969", propertyInsurancePage.getYearBuild(),
                    "Год постройки не соответствует ожидаемому");
            Assertions.assertTrue(propertyInsurancePage.getYearBuildElement().isDisplayed(),
                    "Поле 'Год постройки' не отображается на странице");
        });
    }


    @Description("Проверка корректности всех параметров выпадающего списка 'Отделка'")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkAllFinishingValueParameters() {
        List<String> expectedValues = Arrays.asList("До 500 тыс.", "500 тыс. - 1 млн.", "Более 1 млн.");

        step("Проверка всех значений выпадающего списка 'Отделка'", () -> {
            for (String value : expectedValues) {
                propertyInsurancePage.selectFinishingValue(value);
                Assertions.assertTrue(propertyInsurancePage.isFinishingValueSelected(value),
                        "Отделка не выбрана корректно: " + value);
                System.out.println("Параметр 'Отделка' успешно выбран: " + value);
            }
        });
    }
    @Description("Проверка наличия всех значений в выпадающем списке 'Уровень риска'")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkAllRiskOptions() {
        List<String> expectedRisks = Arrays.asList("Кража", "Пожар", "Затопление", "Стихийные бедствия");

        step("Проверка всех значений выпадающего списка 'Уровень риска'", () -> {
            boolean allValuesPresent = propertyInsurancePage.areAllDropDownValuesPresent(propertyInsurancePage.getRisksCovered(), expectedRisks);
            Assertions.assertTrue(allValuesPresent, "Не все значения присутствуют в выпадающем списке 'Уровень риска'");
        });
    }
}
