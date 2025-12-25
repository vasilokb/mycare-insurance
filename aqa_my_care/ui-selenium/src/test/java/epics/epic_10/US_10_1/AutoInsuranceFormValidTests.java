package epics.epic_10.US_10_1;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import core.BaseTests;
import epics.epic_10.US_10_1.Data.InsuranceTestData;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import io.qameta.allure.TmsLink;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.AutoInsurancePage;
import java.math.BigDecimal;

@DisplayName("Тесты на заполнение форм страхования автомобиля валидными данными")
public class AutoInsuranceFormValidTests extends BaseTests {

    private AutoInsurancePage autoInsurancePage;

    @BeforeEach
    public void setup() {
        autoInsurancePage = new AutoInsurancePage();
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @Feature("Оформление полиса АВТО")
    @Story("US-7.4 Оформление страхования имущества предприятий")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/38573&group_by=cases:section_id&group_order=asc&display_deleted_cases=0&group_id=7101")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Михаил Кобцев")
    @DisplayName("Оформление полиса Авто с данными: Москва, 2020, ОСАГО, BASIC, Целиком")
    @Description("Мск,2019,КАСКО,COMPREHENSIVE1, раз в месяц")
    @Test
    public void insuranceCalculationMoscow2020OsagoBasicFullPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2020");
        data.setRegistrationLocation("Москва, Санкт-Петербург");
        data.setInsuranceType("ОСАГО");
        data.setInsuranceProgram("BASIC");
        data.setPaymentFrequency("Целиком");
        data.setExpectedSum("151000.0 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Столицы регионов, 2019, ОСАГО, MAXIMUM, раз в месяц")
    @Test
    public void insuranceCalculationRegionalCapitals2019OsagoMaximumMonthlyPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2019");
        data.setRegistrationLocation("Столицы регионов");
        data.setInsuranceType("ОСАГО");
        data.setInsuranceProgram("MAXIMUM");
        data.setPaymentFrequency("раз в месяц");
        data.setExpectedSum("29270.83 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Другие города, 2020, ОСАГО, BASIC, раз в 3 месяца")
    @Test
    public void insuranceCalculationOtherCities2019KaskoBasicQuarterlyPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2020");
        data.setRegistrationLocation("Другие города");
        data.setInsuranceType("ОСАГО");
        data.setInsuranceProgram("BASIC");
        data.setPaymentFrequency("раз в 3 месяца");
        data.setExpectedSum("37843.75 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Москва, 2024, ОСАГО, COMPREHENSIVE, раз в 3 месяца")
    @Description("Столицы регионов,2024,ОСАГО,MAXIMUM, Целиком")
    @Test
    public void insuranceCalculationMoscow2024OsagoComprehensiveQuarterlyPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2024");
        data.setRegistrationLocation("Москва, Санкт-Петербург");
        data.setInsuranceType("ОСАГО");
        data.setInsuranceProgram("COMPREHENSIVE");
        data.setPaymentFrequency("раз в 3 месяца");
        data.setExpectedSum("62750.0 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Москва, 2014, ОСАГО, MAXIMUM, раз в 6 месяцев")
    @Test
    public void insuranceCalculationMoscow2014OsagoBasicSemiAnnualPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2014");
        data.setRegistrationLocation("Москва, Санкт-Петербург");
        data.setInsuranceType("ОСАГО");
        data.setInsuranceProgram("MAXIMUM");
        data.setPaymentFrequency("раз в 6 месяцев");
        data.setExpectedSum("175500.0 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Столицы Регионов, 2022, ОСАГО, BASIC, раз в 6 месяцев")
    @Test
    public void insuranceCalculationRegionalCapitals2022OsagoBasicSemiAnnualPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2022");
        data.setRegistrationLocation("Столицы регионов");
        data.setInsuranceType("ОСАГО");
        data.setInsuranceProgram("BASIC");
        data.setPaymentFrequency("раз в 6 месяцев");
        data.setExpectedSum("75625.0 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Другие города, 2022, ОСАГО, COMPREHENSIVE, Целиком")
    @Test
    public void insuranceCalculationOtherCities2022_OsagoComprehensiveFullPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2022");
        data.setRegistrationLocation("Другие города");
        data.setInsuranceType("ОСАГО");
        data.setInsuranceProgram("COMPREHENSIVE");
        data.setPaymentFrequency("Целиком");
        data.setExpectedSum("251375.00 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Столицы регионов, 2020, КАСКО, COMPREHENSIVE, раз в 3 месяца")
    @Test
    public void insuranceCalculationRegionalCapitals2020KaskoComprehensiveQuarterlyPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2020");
        data.setRegistrationLocation("Столицы регионов");
        data.setInsuranceType("КАСКО");
        data.setInsuranceProgram("COMPREHENSIVE");
        data.setPaymentFrequency("раз в 3 месяца");
        data.setExpectedSum("37687.50 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Москва, 2018, КАСКО, BASIC, раз в 6 месяцев")
    @Test
    public void insuranceCalculationMoscow2019KaskoBasicSemiAnnualPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2018");
        data.setRegistrationLocation("Москва, Санкт-Петербург");
        data.setInsuranceType("КАСКО");
        data.setInsuranceProgram("BASIC");
        data.setPaymentFrequency("раз в 6 месяцев");
        data.setExpectedSum("45300.0 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Столицы регионов, 2008, КАСКО, BASIC, Целиком")
    @Test
    public void insuranceCalculationRegionalCapitals2008KaskoComprehensiveFullPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2008");
        data.setRegistrationLocation("Столицы регионов");
        data.setInsuranceType("КАСКО");
        data.setInsuranceProgram("BASIC");
        data.setPaymentFrequency("Целиком");
        data.setExpectedSum("90750.0 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Москва, 2020, КАСКО, MAXIMUM, раз в месяц")
    @Test
    public void insuranceCalculationMoscow2019KaskoMaximumMonthlyPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2020");
        data.setRegistrationLocation("Москва, Санкт-Петербург");
        data.setInsuranceType("КАСКО");
        data.setInsuranceProgram("MAXIMUM");
        data.setPaymentFrequency("раз в месяц");
        data.setExpectedSum("17550.00 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Другие города, 2021, Green/Blue card, MAXIMUM, раз в 6 месяцев")
    @Test
    public void insuranceCalculationOtherCities2021GreenMaximumSemiAnnualPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2021");
        data.setRegistrationLocation("Другие города");
        data.setInsuranceType("Green/Blue card");
        data.setInsuranceProgram("MAXIMUM");
        data.setPaymentFrequency("раз в 6 месяцев");
        data.setExpectedSum("245962.50 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Москва, 2019, Green/Blue card, COMPREHENSIVE, раз в 12 месяцев")
    @Test
    public void insuranceCalculationMoscow2019GreenComprehensiveFullPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2019");
        data.setRegistrationLocation("Москва, Санкт-Петербург");
        data.setInsuranceType("Green/Blue card");
        data.setInsuranceProgram("COMPREHENSIVE");
        data.setPaymentFrequency("Целиком");
        data.setExpectedSum("351400.0 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Другие города, 2009, Green/Blue card, BASIC, раз в месяц")
    @Test
    public void insuranceCalculationOtherCities2009GreenBasicMonthlyPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2009");
        data.setRegistrationLocation("Другие города");
        data.setInsuranceType("Green/Blue card");
        data.setInsuranceProgram("BASIC");
        data.setPaymentFrequency("раз в месяц");
        data.setExpectedSum("17660.42 ₽");

        performInsuranceCalculation(data);
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_10)
    @DisplayName("Оформление полиса Авто с данными: Столицы регионов, 2009, Green/Blue card, COMPREHENSIVE, раз в 3 месяца")
    @Test
    public void insuranceCalculationRegionalCapitals2021GreenComprehensiveQuarterlyPaymentTest() {
        InsuranceTestData data = new InsuranceTestData();
        data.setProductionDate("2021");
        data.setRegistrationLocation("Столицы регионов");
        data.setInsuranceType("Green/Blue card");
        data.setInsuranceProgram("COMPREHENSIVE");
        data.setPaymentFrequency("раз в 3 месяца");
        data.setExpectedSum("87937.50 ₽");

        performInsuranceCalculation(data);
    }


    @Step("Выполнение расчета страховки с заданными данными")
    private void performInsuranceCalculation(InsuranceTestData data) {
        autoInsurancePage.open("http://172.17.1.83/insurance/car/filling");

        autoInsurancePage.setInsuranceData(
                data.getProductionDate(),
                data.getRegistrationLocation(),
                data.getInsuranceType(),
                data.getInsuranceProgram(),
                data.getPaymentFrequency()
        );

        BigDecimal displayedSumValue = BigDecimal.valueOf(Double.parseDouble(
             autoInsurancePage.getDisplayedInsuranceSumString().replaceAll("[^0-9\\.\\,]", "").replace(",", ".")
        ));
        BigDecimal expectedSumValue = data.getExpectedSum();
        verifyInsuranceSum(displayedSumValue, expectedSumValue);
    }

    @Step("Проверка соответствия ожидаемой и фактической суммы страховки")
    private void verifyInsuranceSum(BigDecimal displayedSum, BigDecimal expectedSum) {
        Assertions.assertTrue(displayedSum.compareTo(expectedSum) == 0, "Ожидаемая и фактическая сумма не совпадают.");
    }
}
