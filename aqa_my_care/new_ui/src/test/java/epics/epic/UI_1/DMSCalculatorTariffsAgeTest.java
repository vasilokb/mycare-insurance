package epics.epic.UI_1;


import com.codeborne.selenide.WebDriverRunner;
import core.BaseTest;
import org.junit.jupiter.api.*;
import pages.DMSPage;
import utils.dmsConstants.AgeEnum;
import utils.dmsConstants.CityName;
import utils.dmsConstants.SwitchAge;

import static utils.dmsConstants.AgeTariff.*;
import static utils.dmsConstants.CityTarifName.Moscow;
import static utils.dmsConstants.SwitchCity.getCityTariff;
import static utils.dmsConstants.TarifName.BasicTarif;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DMSCalculatorTariffsAgeTest extends BaseTest {


    private DMSPage dmsPage;

    SwitchAge switchAge = new SwitchAge();


    @BeforeEach
    public void preconditions() {
        dmsPage = new DMSPage();
    }


    @AfterEach
    public void postConditions() {
        WebDriverRunner.closeWindow();
    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки возраста: до года составляет 5")
    @Test
    public void checkBelowYearCoef () {
        dmsPage.openDmsPage()
                .chooseCity(CityName.Moscow)
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear));
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Moscow) + belowYearAgeCoef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки возраста: от года до 17 лет составляет 2")


    @Test
    public void checkUnder18Coef() {
        dmsPage.openDmsPage()
                .chooseCity(CityName.Moscow)
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.under18));
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Moscow) + under18Coef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки возраста: от от 18 до 49 лет составляет 1.2")


    @Test
    public void checkOver18Under49Coef() {
        dmsPage.openDmsPage()
                .chooseCity(CityName.Moscow)
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.over18under49));
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Moscow) + over18under49Coef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки возраста: от 50 до 59 составляет 2")


    @Test
    public void checkOver50Under59Coef() {
        dmsPage.openDmsPage()
                .chooseCity(CityName.Moscow)
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.over50under59));
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Moscow) + over50under59Coef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки возраста: от 60 до 69 составляет 2.5")
    @Test
    public void checkover60under69Coef() {
        dmsPage.openDmsPage()
                .chooseCity(CityName.Moscow)
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.over60under69));
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Moscow) + over60under69Coef) * BasicTarif));

    }
}



