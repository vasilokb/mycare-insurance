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
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pages.PropertyInsurancePage;
import waits.WaitsUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static com.codeborne.selenide.logevents.SelenideLogger.step;
import static dictionary.MyCareAnnotation.POSITIVE;

@TypeOfTest(POSITIVE)
@Epic(value = "UI")
@Feature(value = "PROPERTY SERVICE")
@Story(value = "US-7.1.0")
@Owner(value = "Фигурина Наташа")
@Link(value = "MYCR-1727", url = "https://jira.astondevs.ru/browse/MYCR-1727")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class QuicklyCalculatorPropertyInsuranceTests extends BaseTests {

    private static PropertyInsurancePage propertyInsurancePage;

    @BeforeAll
    public static void preconditions() {
        propertyInsurancePage = new PropertyInsurancePage();
        WaitsUtils waitsUtils = new WaitsUtils();
    }

    public static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of("Москва", "23", "До 100 тыс.", "1969", "До 500 тыс.", new ArrayList<>(Arrays.asList("Кража")), "Целиком"),
                Arguments.of("Санкт-Петербург", "100", "100 тыс. - 200 тыс.", "1999", "500 тыс. - 1 млн.", new ArrayList<>(Arrays.asList("Кража","Пожар")), "раз в месяц"),
                Arguments.of("Екатеринбург", "125", "Более 200 тыс.", "1969", "До 500 тыс.", new ArrayList<>(Arrays.asList("Кража","Пожар", "Затопление")), "раз в 3 месяца"),
                Arguments.of("Хабаровск", "300", "Более 200 тыс.", "1930", "Более 1 млн.", new ArrayList<>(Arrays.asList("Кража","Пожар", "Затопление", "Стихийные бедствия")), "раз в 6 месяцев")
        );
    }

    @Description("Проверка корректности расчета итоговой суммы")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @MethodSource("testData")
    public void checkCalculationTest(String city, String flatSquare, String propertyValue, String yearBuild, String finishingValue, List<String> riskLevel, String paymentPeriod) {
        BigDecimal result = propertyInsurancePage.getCalculationSum(city, flatSquare, propertyValue, yearBuild, finishingValue, riskLevel, paymentPeriod);
        String expectedSum = String.format("%.2f", result);
        String actualSum = propertyInsurancePage.getPreciseCalculation().getText().replace(" ₽", "").replace(".", ",");

        step("Проверка корректности расчета итоговой суммы", () -> {
            Assertions.assertEquals(expectedSum, actualSum, "Итоговая сумма не соответствует ожидаемой");
        });
    }
}
