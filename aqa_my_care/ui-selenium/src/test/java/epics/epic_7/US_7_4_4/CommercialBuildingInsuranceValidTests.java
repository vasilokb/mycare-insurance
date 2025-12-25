package epics.epic_7.US_7_4_4;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import core.BaseTests;
import epics.epic_7.US_7_4_4.Data.CommercialInsuranceTestData;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.CommercialBuildingInsurancePage;
import java.math.BigDecimal;

@DisplayName("Тесты на заполнение форм страхования коммерческой недвижимости валидными данными")
public class CommercialBuildingInsuranceValidTests extends BaseTests {

    private CommercialBuildingInsurancePage commercialBuildingInsurancePage;

    @BeforeEach
    public void setup() {commercialBuildingInsurancePage = new CommercialBuildingInsurancePage();}

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @Feature("Оформление страхования Коммерческой недвижимости")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Михаил Кобцев")
    @DisplayName("Оформление полиса Коммерческой недвижимости данными: Красноярск, Торг. помещения, раз в 3 месяца, Пожар")
    @Description("Проверка заполнения и расчета формы страхования для коммерческой недвижимости")
    @Test
    public void commercialInsuranceCalculationKrasnoyarskRetailFloodingQuarterlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Красноярск");
        data.setCommercialPropertyType("Торговые помещения (Магазины)");
        data.setFloodingRisk(true);
        data.setFireRisk(false);
        data.setMovableProperty(false);
        data.setPaymentFrequency("раз в 3 месяца");
        data.setExpectedSum(BigDecimal.valueOf(666.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческой недвижимости данными: Производственное помещение, пожар + затопление, раз в 6 месяцев, Красноярск")
    @Test
    public void commercialInsuranceCalculationKrasnoyarskIndustrialFireFloodingSemiAnnualPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Красноярск");
        data.setCommercialPropertyType("Производственные помещения");
        data.setFloodingRisk(true);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 6 месяцев");
        data.setExpectedSum(BigDecimal.valueOf(1504.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Помещение для досуга, пожар, раз в 12 месяцев, Красноярск")
    @Test
    public void commercialInsuranceCalculationKrasnoyarskLeisurePropertyFireAnnualPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Красноярск");
        data.setCommercialPropertyType("Помещения для досуга (Бары,рестораны,кафе,караоке и тд)");
        data.setFloodingRisk(false);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 12 месяцев");
        data.setExpectedSum(BigDecimal.valueOf(3080.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Склад, пожар + затопление, раз в 6 месяцев, Красноярск")
    @Test
    public void commercialInsuranceCalculationKrasnoyarskWarehouseFireSemiAnnualPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Красноярск");
        data.setCommercialPropertyType("Склад");
        data.setFloodingRisk(false);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 6 месяцев");
        data.setExpectedSum(BigDecimal.valueOf(1504.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Офис, затопление, раз в 12 месяц, Красноярск")
    @Test
    public void commercialInsuranceCalculationKrasnoyarskOfficeFloodingMonthlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Красноярск");
        data.setCommercialPropertyType("Офис");
        data.setFloodingRisk(true);
        data.setFireRisk(false);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 12 месяцев");
        data.setExpectedSum(BigDecimal.valueOf(2792.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Торговое помещение, пожар, раз в 1 месяц, Красноярск")
    @Test
    public void commercialInsuranceCalculationKrasnoyarskRetailFireMonthlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Красноярск");
        data.setCommercialPropertyType("Торговые помещения (Магазины)");
        data.setFloodingRisk(false);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в месяц");
        data.setExpectedSum(BigDecimal.valueOf(238.67));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Производственные помещения, затопление, раз в  месяц, Красноярск")
    @Test
    public void commercialInsuranceCalculationKrasnoyarskLeisurePropertyFireFloodingQuarterlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Красноярск");
        data.setCommercialPropertyType("Производственные помещения");
        data.setFloodingRisk(true);
        data.setFireRisk(false);
        data.setMovableProperty(false);
        data.setPaymentFrequency("раз в месяц");
        data.setExpectedSum(BigDecimal.valueOf(228.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Помещение для досуга, пожар + затопление, раз в 3 месяца, Красноярск")
    @Test
    public void commercialInsuranceCalculationKrasnoyarskLeisurePropertyFireFloodingQuarterlyPaymentTestTest(){
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Красноярск");
        data.setCommercialPropertyType("Помещения для досуга (Бары,рестораны,кафе,караоке и тд)");
        data.setFloodingRisk(true);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 3 месяца");
        data.setExpectedSum(BigDecimal.valueOf(788.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Торговое помещение, пожар + затопление, раз в 12 месяцев, Екатеринбург")
    @Test
    public void commercialInsuranceCalculationYekaterinburgRetailFireFloodingAnnualPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Екатеринбург");
        data.setCommercialPropertyType("Торговые помещения (Магазины)");
        data.setFloodingRisk(true);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 12 месяцев");
        data.setExpectedSum(BigDecimal.valueOf(2720.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Производственное помещение, пожар, раз в 1 месяц, Екатеринбург")
    @Test
    public void commercialInsuranceCalculationYekaterinburgIndustrialFireMonthlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Екатеринбург");
        data.setCommercialPropertyType("Производственные помещения");
        data.setFloodingRisk(false);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в месяц");
        data.setExpectedSum(BigDecimal.valueOf(226.67));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Склад, пожар, раз в 3 месяца, Екатеринбург")
    @Test
    public void commercialInsuranceCalculationYekaterinburgLeisurePropertyFloodingMonthlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Екатеринбург");
        data.setCommercialPropertyType("Склад");
        data.setFloodingRisk(false);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 3 месяца");
        data.setExpectedSum(BigDecimal.valueOf(698.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Офис, затопление, раз в 3 месяца, Екатеринбург")
    @Test
    public void commercialInsuranceCalculationYekaterinburgWarehouseFireQuarterlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Екатеринбург");
        data.setCommercialPropertyType("Офис");
        data.setFloodingRisk(true);
        data.setFireRisk(false);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 3 месяца");
        data.setExpectedSum(BigDecimal.valueOf(644.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Помещения для досуга, затопление, раз в месяц, Екатеринбург")
    @Test
    public void commercialInsuranceCalculationYekaterinburgOfficeFloodingSemiAnnualPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Екатеринбург");
        data.setCommercialPropertyType("Помещения для досуга (Бары,рестораны,кафе,караоке и тд)");
        data.setFloodingRisk(true);
        data.setFireRisk(false);
        data.setMovableProperty(false);
        data.setPaymentFrequency("раз в месяц");
        data.setExpectedSum(BigDecimal.valueOf(222.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Помещения для досуга, затопление, раз в 3 месяца, Москва")
    @Test
    public void commercialInsuranceCalculationMoscowLeisurePropertyFloodingMonthlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Москва");
        data.setCommercialPropertyType("Помещения для досуга (Бары,рестораны,кафе,караоке и тд)");
        data.setFloodingRisk(true);
        data.setFireRisk(false);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 3 месяца");
        data.setExpectedSum(BigDecimal.valueOf(950.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Склад, пожар + затопление, раз в 1 месяц, Москва")
    @Test
    public void commercialInsuranceCalculationMoscowWarehouseFireFloodingMonthlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Москва");
        data.setCommercialPropertyType("Склад");
        data.setFloodingRisk(true);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в месяц");
        data.setExpectedSum(BigDecimal.valueOf(316.67));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Офис, пожар, раз в 3 месяца, Москва")
    @Test
    public void commercialInsuranceCalculationMoscowOfficeFireQuarterlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Москва");
        data.setCommercialPropertyType("Офис");
        data.setFloodingRisk(false);
        data.setFireRisk(true);
        data.setMovableProperty(false);
        data.setPaymentFrequency("раз в 3 месяца");
        data.setExpectedSum(BigDecimal.valueOf(828.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Торговое помещение, затопление, раз в 6 месяцев, Москва")
    @Test
    public void commercialInsuranceCalculationMoscowRetailFloodingSemiAnnualPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Москва");
        data.setCommercialPropertyType("Торговые помещения (Магазины)");
        data.setFloodingRisk(true);
        data.setFireRisk(false);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 6 месяцев");
        data.setExpectedSum(BigDecimal.valueOf(1792.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Производственное помещение, пожар, раз в 12 месяцев, Москва")
    @Test
    public void commercialInsuranceCalculationMoscowIndustrialFireAnnualPaymentTest() {
        // Логика теста для изменения данных:
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Москва");
        data.setCommercialPropertyType("Производственные помещения");
        data.setFloodingRisk(false);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 12 месяцев");
        data.setExpectedSum(BigDecimal.valueOf(3656.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Производственное помещение, затопление, раз в 3 месяца, Санкт-Петербург ")
    @Test
    public void commercialInsuranceCalculationSaintPetersburgIndustrialFloodingQuarterlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Санкт-Петербург");
        data.setCommercialPropertyType("Производственные помещения");
        data.setFloodingRisk(true);
        data.setFireRisk(false);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 3 месяца");
        data.setExpectedSum(BigDecimal.valueOf(824.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Помещение для досуга, пожар, раз в 6 месяцев, Санкт-Петербург ")
    @Test
    public void commercialInsuranceCalculationSaintPetersburgLeisurePropertyFireSemiAnnualPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Санкт-Петербург");
        data.setCommercialPropertyType("Помещения для досуга (Бары,рестораны,кафе,караоке и тд)");
        data.setFloodingRisk(false);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 6 месяцев");
        data.setExpectedSum(BigDecimal.valueOf(1720.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Склад, затопление, раз в 12 месяцев, Санкт-Петербург ")
    @Test
    public void commercialInsuranceCalculationSaintPetersburgWarehouseFloodingAnnualPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Санкт-Петербург");
        data.setCommercialPropertyType("Склад");
        data.setFloodingRisk(true);
        data.setFireRisk(false);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в 12 месяцев");
        data.setExpectedSum(BigDecimal.valueOf(3368.00));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Офис, пожар + затопление, раз в 1 месяц, Санкт-Петербург ")
    @Test
    public void commercialInsuranceCalculationSaintPetersburgOfficeFireFloodingMonthlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Санкт-Петербург");
        data.setCommercialPropertyType("Офис");
        data.setFloodingRisk(true);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в месяц");
        data.setExpectedSum(BigDecimal.valueOf(268.67));

        performCommercialInsuranceCalculationTest(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @DisplayName("Оформление полиса Коммерческая недвижимость с данными: Торговое помещение, пожар, раз в 1 месяц, Санкт-Петербург ")
    @Test
    public void commercialInsuranceCalculationSaintPetersburgRetailFireMonthlyPaymentTest() {
        CommercialInsuranceTestData data = new CommercialInsuranceTestData();
        data.setBuildingSquare("60");
        data.setLocation("Санкт-Петербург");
        data.setCommercialPropertyType("Торговые помещения (Магазины)");
        data.setFloodingRisk(false);
        data.setFireRisk(true);
        data.setMovableProperty(true);
        data.setMovablePropertySum("50000");
        data.setPaymentFrequency("раз в месяц");
        data.setExpectedSum(BigDecimal.valueOf(268.67));

        performCommercialInsuranceCalculationTest(data);
    }

    @Step("Выполнение расчета страховки с заданными данными")
    private void performCommercialInsuranceCalculationTest(CommercialInsuranceTestData data) {
        // Открываем страницу
        commercialBuildingInsurancePage.open("http://172.17.1.36/corporate-insurance/commercial/form");

        // Заполняем форму страхования данными из текущего тестового случая
        commercialBuildingInsurancePage.setInsuranceData(
                data.getBuildingSquare(),
                data.getCommercialPropertyType(),
                data.getLocation(),
                data.isFloodingRisk(),
                data.isFireRisk(),
                data.isMovableProperty(),
                data.getMovablePropertySum(),
                data.getPaymentFrequency()
        );

        BigDecimal displayedSumValue = BigDecimal.valueOf(Double.parseDouble(
                commercialBuildingInsurancePage.getDisplayedInsuranceSumString().replaceAll("[^0-9\\.\\,]", "").replace(",", ".")
        ));
        BigDecimal expectedSumValue = data.getExpectedSum();
        verifyInsuranceSum(displayedSumValue, expectedSumValue);
    }

    @Step("Проверка соответствия ожидаемой и фактической суммы страховки")
    private void verifyInsuranceSum(BigDecimal displayedSum, BigDecimal expectedSum) {
        Assertions.assertTrue(displayedSum.compareTo(expectedSum) == 0, "Ожидаемая и фактическая сумма не совпадают.");
    }
}

