package epics.epic_6.us_6_1;

import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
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
import pages.InsuranceFormPage;

import java.util.Map;

import static dictionary.MyCareAnnotation.POSITIVE;

@Tag(AnnotationForTag.UI)
@TypeOfTest(POSITIVE)
@Epic(AnnotationForEpic.EPIC_6)
@Feature(value = "Оформление полиса СМР")
@Story(value = "US-6.1 Создание заявки на страхование строительно-монтажных работ")
@Owner(value = "Сергеева Анастасия")
@Link(value = "MYCR-1935", url = "https://jira.astondevs.ru/browse/MYCR-1935")
@TmsLink(value = "https://testrailaston.testrail.io/index.php?/suites/view/3&group_by=cases:section_id&group_order=asc&display_deleted_cases=0&group_id=6111")
@Severity(SeverityLevel.CRITICAL)
@DisplayName("Проверка быстрого калькулятора при оформлении полиса СМР")
public class ConstructionAndInstallationInsuranceQuickCalculatorTests extends BaseTests {

    private InsuranceFormPage formPage;

    @BeforeEach
    public void preconditions() {
        formPage = new InsuranceFormPage();
    }

    private Map<String, String> regionData = Map.of(
            "Санкт-Петербург", "15000.00 ₽",
            "Красноярск", "11250.00 ₽",
            "Екатеринбург", "9000.00 ₽"
    );

    private Map<String, String> riskTypeData = Map.of(
            "Базовый", "18750.00 ₽",
            "Полный", "20625.00 ₽",
            "Максимальный", "22500.00 ₽"
    );

    private Map<String, String> areaData = Map.of(
            "1", "18750.00 ₽",
            "201", "20625.00 ₽",
            "400", "20625.00 ₽",
            "401", "22500.00 ₽",
            "99998", "954375.00 ₽",
            "99999", "954375.00 ₽"
    );

    private Map<String, String> frequencyData = Map.of(
            "раз в месяц", "1562.50 ₽",
            "раз в 3 месяца", "4687.50 ₽",
            "раз в 6 месяцев", "9375.00 ₽",
            "раз в 12 месяцев", "18750.00 ₽"
    );

    private Map<String, String> sumInsuredData = Map.of(
            "1", "0.01 ₽",
            "1,01", "0.01 ₽",
            "1000", "12.50 ₽",
            "9999999999998", "124999999999.97 ₽",
            "9999999999999", "124999999999.99 ₽"
    );

    @Test
    @DisplayName("Проверка расчета стоимости полиса с изменением коэффициента местонахождения")
    public void policyCostByRegionTest() {
        regionData.forEach((region, expectedPrice) -> {
            formPage.setValidDataForFirstStep(region, "150", "1500000.00", "Базовый", "раз в 12 месяцев");
            Assertions.assertEquals(expectedPrice, formPage.getExactCalculation().getText(),
                    "Не корректный расчёт при изменении региона - " + region);
        });
    }

    @Test
    @DisplayName("Проверка расчета стоимости полиса с изменением коэффициента рисков")
    public void policyCostByRiskTypeTest() {
        riskTypeData.forEach((risk, expectedPrice) -> {
            formPage.setValidDataForFirstStep("Москва", "150", "1500000.00", risk, "раз в 12 месяцев");
            Assertions.assertEquals(expectedPrice, formPage.getExactCalculation().getText(),
                    "Не корректный расчёт при изменении типа риска - " + risk);
        });
    }

    @Test
    @DisplayName("Проверка расчета стоимости полиса с изменением коэффициента площади")
    public void policyCostByAreaTest() {
        areaData.forEach((area, expectedPrice) -> {
            formPage.setValidDataForFirstStep("Москва", area, "1500000.00", "Базовый", "раз в 12 месяцев");
            Assertions.assertEquals(expectedPrice, formPage.getExactCalculation().getText(),
                    "Не корректный расчёт при коэффициенте площади - " + area);
        });
    }

    @Test
    @DisplayName("Проверка расчета стоимости полиса с изменением периодичности оплаты")
    public void policyCostByPaymentFrequencyTest() {
        frequencyData.forEach((frequency, expectedPrice) -> {
            formPage.setValidDataForFirstStep("Москва", "150", "1500000.00", "Базовый", frequency);
            Assertions.assertEquals(expectedPrice, formPage.getExactCalculation().getText(),
                    "Не корректный расчёт при периодичности оплаты - " + frequency);
        });
    }

    @Test
    @DisplayName("Проверка расчета стоимости полиса с изменением страховой суммы")
    public void policyCostBySumInsuredTest() {
        sumInsuredData.forEach((sumInsured, expectedPrice) -> {
            formPage.setValidDataForFirstStep("Москва", "150", sumInsured, "Базовый", "раз в 12 месяцев");
            Assertions.assertEquals(expectedPrice, formPage.getExactCalculation().getText(),
                    "Не корректный расчёт при страховой сумме - " + sumInsured);
        });
    }
}