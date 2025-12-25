package epics.epic_7.US_7_2_0_1;
import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import io.qameta.allure.Epic;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.Feature;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.Link;
import io.qameta.allure.TmsLink;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import pages.PropertyServiceSendApplicationHousePage;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

@Tag(MyCareAnnotation.POSITIVE)
@Tag(AnnotationForTag.UI)
@Epic(AnnotationForEpic.EPIC_7)
@Feature(value = "PROPERTY SERVICE")
@Severity(SeverityLevel.NORMAL)
@Owner(value = "Хашаев Мовлади")
@Story(value = "US-7.2.0.1 Отправка заявки на оформление страхования (Дом) - Рассчет")
@Link(value = "MYCR-1915", url = "https://jira.astondevs.ru/browse/MYCR-1915")
@TmsLink("https://testrailaston.testrail.io/index.php?/suites/view/3&group_by=cases:section_id&group_id=7023")
@DisplayName("Проверка правильной работы калькулятора страхования дома (страница расчета)")
public class SendApplicationHouseQuickCalculatorTests extends BaseTests {

    private static PropertyServiceSendApplicationHousePage houseCalculatePage;

    @BeforeAll
    public static void preconditions() {
        houseCalculatePage = new PropertyServiceSendApplicationHousePage();
    }

    @DisplayName("Проверка расчетов базовой программы страхования")
    @ParameterizedTest
    @MethodSource("basicInsuranceData")
    public void checkingCalculationOfBasicInsuranceProgram(List<String> basicData) {
        houseCalculatePage.setAllFields(basicData);
        Assertions.assertEquals(basicData.get(8), houseCalculatePage.getCalculation().getText(),
                "Сумма расчитана неверно.");
    }

    @DisplayName("Проверка расчетов полной программы страхования")
    @ParameterizedTest
    @MethodSource("fullInsuranceData")
    public void checkingCalculationOfFullInsuranceProgram(List<String> fullData) {
        houseCalculatePage.setAllFields(fullData);
        Assertions.assertEquals(fullData.get(8), houseCalculatePage.getCalculation().getText(),
                "Сумма расчитана неверно.");
    }

    @DisplayName("Проверка расчетов максимальной программы страхования")
    @ParameterizedTest
    @MethodSource("maxInsuranceData")
    public void checkingCalculationOfMaxInsuranceProgram(List<String> maxData) {
        houseCalculatePage.setAllFields(maxData);
        Assertions.assertEquals(maxData.get(8), houseCalculatePage.getCalculation().getText(),
                "Сумма расчитана неверно.");
    }

    public static Stream<List<String>> basicInsuranceData() {
        return Stream.of(
                Arrays.asList("10.10.1968", "2018", "Санкт-Петербург", "Смешаный", "Пригород", "Старее 20 лет", "Базовая", "Целиком", "445000.00 ₽"),
                Arrays.asList("10.10.1957", "2013", "Нижний Новгород", "Дерево", "Окраина город", "Старее 10 лет", "Базовая", "Целиком", "455000.00 ₽"),
                Arrays.asList("10.10.2002", "2003", "Красноярск", "Кирпич", "Удаленные районы", "Старее 20 лет", "Базовая", "раз в 6 месяцев", "172500.00 ₽"),
                Arrays.asList("10.10.2002", "2003", "Санкт-Петербург", "Дерево", "Центр города", "Старее 20 лет", "Базовая", "Целиком", "420000.00 ₽"),
                Arrays.asList("10.10.1957", "2018", "Нижний Новгород", "Кирпич", "Центр города", "Старее 5 лет", "Базовая", "раз в 3 месяца", "105000.00 ₽"),
                Arrays.asList("10.10.2002", "2013", "Красноярск", "Смешаный", "Пригород", "Старее 20 лет", "Базовая", "Целиком", "335000.00 ₽"),
                Arrays.asList("10.10.1957", "2001", "Москва", "Кирпич", "Окраина город", "До 5 лет", "Базовая", "раз в 6 месяцев", "210000.00 ₽"),
                Arrays.asList("10.10.1968", "2019", "Москва", "Смешаный", "Удаленные районы", "Старее 20 лет", "Базовая", "Целиком", "475000.00 ₽")
                );
    }

    public static Stream<List<String>> fullInsuranceData() {
        return Stream.of(
                Arrays.asList("10.10.1968", "2023", "Нижний Новгород", "Смешаный", "Удаленные районы", "Старее 5 лет", "Полная", "Целиком", "882000.00 ₽"),
                Arrays.asList("10.10.1968", "2019", "Красноярск", "Кирпич", "Центр города", "Старее 10 лет", "Полная", "Целиком", "714000.00 ₽"),
                Arrays.asList("10.10.1957", "2002", "Москва", "Дерево", "Пригород", "Старее 20 лет", "Полная", "раз в 6 месяцев", "509250.00 ₽"),
                Arrays.asList("10.10.2002", "2023", "Санкт-Петербург", "Кирпич", "Окраина город", "Старее 20 лет", "Полная", "Целиком", "840000.00 ₽"),
                Arrays.asList("10.10.1957", "2023", "Красноярск", "Смешаный", "Окраина город", "Старее 5 лет", "Полная", "раз в 3 месяца", "194250.00 ₽"),
                Arrays.asList("10.10.2002", "2019", "Москва", "Дерево", "Удаленные районы", "Старее 20 лет", "Полная", "Целиком", "934500.00 ₽"),
                Arrays.asList("10.10.1957", "2013", "Москва", "Кирпич", "Центр города", "До 5 лет", "Полная", "раз в 6 месяцев", "435750.00 ₽"),
                Arrays.asList("10.10.1968", "2002", "Санкт-Петербург", "Смешаный", "Центр города", "Старее 10 лет", "Полная", "Целиком", "892500.00 ₽"),
                Arrays.asList("10.10.2002", "2023", "Нижний Новгород", "Кирпич", "Пригород", "Старее 20 лет", "Полная", "Целиком", "798000.00 ₽")
        );
    }

    public static Stream<List<String>> maxInsuranceData() {
        return Stream.of(
                Arrays.asList("10.10.1968", "2023", "Москва", "Кирпич", "Пригород", "Старее 5 лет", "Максимальная", "Целиком", "1343000.00 ₽"),
                Arrays.asList("10.10.2002", "2018", "Москва", "Смешаный", "Окраина город", "Старее 10 лет", "Максимальная", "Целиком", "1343000.00 ₽"),
                Arrays.asList("10.10.1968", "2012", "Санкт-Петербург", "Кирпич", "Удаленные районы", "Старее 20 лет", "Максимальная", "раз в 6 месяцев", "773500.00 ₽"),
                Arrays.asList("10.10.2002", "2002", "Нижний Новгород", "Смешаный", "Центр города", "Старее 20 лет", "Максимальная", "Целиком", "1360000.00 ₽"),
                Arrays.asList("10.10.1957", "2023", "Красноярск", "Дерево", "Центр города", "Старее 5 лет", "Максимальная", "раз в 3 месяца", "318750.00 ₽")
        );
    }
}