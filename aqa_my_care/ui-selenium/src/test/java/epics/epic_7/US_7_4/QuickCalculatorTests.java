package epics.epic_7.US_7_4;

import core.BaseTests;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pages.BuildingsInsurancePage;

import java.util.Map;

    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("Тесты на заполнение форм валидными данными")
    public class QuickCalculatorTests extends BaseTests {
    static BuildingsInsurancePage buildingsPage;

    @BeforeAll
    public static void preConditions() {
        buildingsPage = new BuildingsInsurancePage();
    }

    @BeforeEach
    public void setData() {
        buildingsPage.setCalculatorValidData();
    }

        private static final Map<String, String> cityData = Map.of(
                "Санкт-Петербург", "5040.00 ₽",
                "Челябинск", "4080.00 ₽",
                "Екатеринбург", "4080.00 ₽",
                "Нижний Новгород", "4080.00 ₽",
                "Ростов-на-Дону", "4080.00 ₽",
                "Казань", "4080.00 ₽",
                "Саратов", "4080.00 ₽",
                "Владивосток", "4440.00 ₽",
                "Красноярск", "4440.00 ₽",
                "Хабаровск", "4440.00 ₽");

        private static final Map<String, String> yearData = Map.of(
                "1969", "5640.00 ₽",
                "1970", "5520.00 ₽",
                "1999", "5520.00 ₽",
                "2000", "5400.00 ₽",
                "2024", "5400.00 ₽");

        private static final Map<String, String> squareData = Map.of(
        "1", "56.40 ₽",
        "300", "16920.00 ₽",
        "99999", "5639943.60 ₽"
        );


    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка расчёта с изменением коэффициента города")
    @Description("Тест проверяет правильность точного расчёта при изменении города")
    @Order(1)
    @Owner("Бусыгин Виталий")
    @Test
    @Severity(value = SeverityLevel.CRITICAL)
    public void cityChangingTest() {
        Assertions.assertEquals("5640.00 ₽", buildingsPage.getExactCalculation().getText());
        cityData.forEach((city, expectedPrice) -> {
            buildingsPage.chooseElementFromList(buildingsPage.getLocationField(), buildingsPage.getElements(), city);
            Assertions.assertEquals(expectedPrice, buildingsPage.getExactCalculation().getText(),
                    "Не корректный расчёт при изменении города");
        });
    }

    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка расчёта с изменением года постройки здания")
    @Description("Тест проверяет правильность точного расчёта при изменении года постройки")
    @Order(2)
    @Owner("Бусыгин Виталий")
    @Test
    @Severity(value = SeverityLevel.CRITICAL)
    public void yearChangingTest() {
            Assertions.assertEquals("5640.00 ₽", buildingsPage.getExactCalculation().getText());
            yearData.forEach((year, expectedPrice) -> {
                buildingsPage.setYearOfConstruction(year);
                Assertions.assertEquals(expectedPrice, buildingsPage.getExactCalculation().getText(),
                        "Не корректный расчёт при изменении года постройки");
            });
        }


    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка расчёта с изменением площади постройки")
    @Description("Тест проверяет правильность точного расчёта при изменении площади здания")
    @Order(3)
    @Owner("Бусыгин Виталий")
    @Test
    @Severity(value = SeverityLevel.CRITICAL)
    public void squareChangingTest() {
    Assertions.assertEquals("5640.00 ₽", buildingsPage.getExactCalculation().getText());
    squareData.forEach((square, expectedPrice) -> {
    buildingsPage.setBuildingsSquare(square);
    Assertions.assertEquals(expectedPrice, buildingsPage.getExactCalculation().getText(),
                        "Не корректный расчёт при изменении площади постройки");
            });
    }

    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка расчёта с изменением рисков")
    @Description("Тест проверяет правильность точного расчёта при изменении рисков")
    @Order(4)
    @Owner("Бусыгин Виталий")
    @Test
    @Severity(value = SeverityLevel.CRITICAL)
    public void risksChangingTest() {
            Assertions.assertEquals("5640.00 ₽", buildingsPage.getExactCalculation().getText(),
                    "Не корректный расчёт при выборе риска \"Затопление\"");
            buildingsPage.checkCheckbox(buildingsPage.getFireCheckbox());
            Assertions.assertEquals("5760.00 ₽", buildingsPage.getExactCalculation().getText(),
                    "Не корректный расчёт при выборе всех рисков");
            buildingsPage.uncheckCheckbox(buildingsPage.getFloodingCheckbox());
            Assertions.assertEquals("5640.00 ₽", buildingsPage.getExactCalculation().getText(),
                    "Не корректный расчёт при выборе риска \"Пожар\"");
            buildingsPage.uncheckCheckbox(buildingsPage.getFireCheckbox());
    }


    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка расчёта с изменением периодичности оплаты")
    @Description("Тест проверяет правильность точного расчёта при изменении периодичности оплаты")
    @Order(5)
    @Owner("Бусыгин Виталий")
    @Test
    @Severity(value = SeverityLevel.CRITICAL)
    public void frequencyChangingTest() {
    Assertions.assertEquals("5640.00 ₽", buildingsPage.getExactCalculation().getText(),
                    "Не корректный расчёт при оплате раз в 12 месяцев");
    buildingsPage.chooseRadioButton(buildingsPage.getFrequencies(), "6");
    Assertions.assertEquals("2820.00 ₽", buildingsPage.getExactCalculation().getText(),
                    "Не корректный расчёт при оплате раз в 6 месяцев");
    buildingsPage.chooseRadioButton(buildingsPage.getFrequencies(), "3");
    Assertions.assertEquals("1410.00 ₽", buildingsPage.getExactCalculation().getText(),
                    "Не корректный расчёт при оплате раз в 3 месяца");
    buildingsPage.chooseRadioButton(buildingsPage.getFrequencies(), "1");
    Assertions.assertEquals("470.00 ₽", buildingsPage.getExactCalculation().getText(),
                "Не корректный расчёт при оплате раз в месяц");
    }
}
