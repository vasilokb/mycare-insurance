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
import pages.CargoInsurancePage;

import java.util.Map;

@Tag(AnnotationForTag.UI)
@TypeOfTest(MyCareAnnotation.POSITIVE)
@Epic(AnnotationForEpic.EPIC_6)
@Feature(value = "Страхование грузов")
@Story(value = "US-6.2 Создание заявки на оформление полиса страхования грузов")
@Owner(value = "Бусыгин Виталий")
@TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/33958")
@Severity(value = SeverityLevel.CRITICAL)
@DisplayName("Проверка быстрого калькулятора с изменением коэффициентов")
public class QuickCalculatorTests extends BaseTests {

    private CargoInsurancePage cargoPage;

    @BeforeEach
    public void preconditions() {
        cargoPage = new CargoInsurancePage();
        cargoPage.setCalculatorValidData();
    }

    private Map<String, String> regionData = Map.of(
            "ЕАЭС", "550.00 ₽",
            "Китай", "600.00 ₽"
    );

    private Map<String, String> cargoTypeData = Map.of(
            "Негабаритный", "550.00 ₽",
            "Скоропортящийся", "650.00 ₽",
            "Опасный", "750.00 ₽"
    );

    private Map<String, String> transportTypeData = Map.of(
            "воздушный", "550.00 ₽",
            "автомобильный", "600.00 ₽",
            "комбинированный", "650.00 ₽"
    );

    @Test
    @DisplayName("Проверка расчёта с изменением - региона доставки")
    public void regionChangingTest() {
        cargoPage.setCalculatorValidData();
        Assertions.assertEquals("500.00 ₽", cargoPage.getExactCalculation().getText());
        regionData.forEach((region, expectedPrice) -> {
            cargoPage.chooseElementFromList(cargoPage.getDeliveryRegionField(), cargoPage.getLists(), region);
            Assertions.assertEquals(expectedPrice, cargoPage.getExactCalculation().getText(),
                    "Не корректный расчёт при изменении региона");
        });
    }

    @Test
    @DisplayName("Проверка расчёта с изменением - типа груза")
    @Severity(value = SeverityLevel.CRITICAL)
    public void cargoTypeChangingTest() {
        cargoPage.setCalculatorValidData();
        Assertions.assertEquals("500.00 ₽", cargoPage.getExactCalculation().getText());
        cargoTypeData.forEach((cargoType, expectedPrice) -> {
            cargoPage.chooseElementFromList(cargoPage.getCargoTypeField(), cargoPage.getLists(), cargoType);
            Assertions.assertEquals(expectedPrice, cargoPage.getExactCalculation().getText(),
                    "Не корректный расчёт при изменении типа груза");
        });
    }

    @Test
    @DisplayName("Проверка расчёта с изменением - типа доставки")
    public void transportTypeChangingTest() {
        cargoPage.setCalculatorValidData();
        Assertions.assertEquals("500.00 ₽", cargoPage.getExactCalculation().getText());
        transportTypeData.forEach((transportType, expectedPrice) -> {
            cargoPage.chooseElementFromList(cargoPage.getTransportTypeField(), cargoPage.getLists(), transportType);
            Assertions.assertEquals(expectedPrice, cargoPage.getExactCalculation().getText(),
                    "Не корректный расчёт при изменении типа доставки(транспорта)");
        });
    }

    @Test
    @DisplayName("Проверка расчёта с изменением - периодичности оплаты")
    public void frequencyChangingTest() {
        cargoPage.setCalculatorValidData();
        cargoPage.chooseRadioButton(cargoPage.getFrequencies(), "12");
        Assertions.assertEquals("500.00 ₽", cargoPage.getExactCalculation().getText(),
                "Не корректный расчёт при оплате раз в 12 месяцев");
        cargoPage.chooseRadioButton(cargoPage.getFrequencies(), "6");
        Assertions.assertEquals("250.00 ₽", cargoPage.getExactCalculation().getText(),
                "Не корректный расчёт при оплате раз в 6 месяцев");
        cargoPage.chooseRadioButton(cargoPage.getFrequencies(), "3");
        Assertions.assertEquals("125.00 ₽", cargoPage.getExactCalculation().getText(),
                "Не корректный расчёт при оплате раз в 3 месяца");
        cargoPage.chooseRadioButton(cargoPage.getFrequencies(), "1");
        Assertions.assertEquals("41.67 ₽", cargoPage.getExactCalculation().getText(),
                "Не корректный расчёт при оплате раз в месяц");
    }
}