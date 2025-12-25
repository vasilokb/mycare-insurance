package epics.epic.UI_1;

import com.codeborne.selenide.WebDriverRunner;
import core.BaseTest;
import org.junit.jupiter.api.*;
import pages.DMSPage;
import utils.dmsConstants.*;

import static utils.dmsConstants.AgeTariff.*;
import static utils.dmsConstants.CityTarifName.Moscow;
import static utils.dmsConstants.SwitchCity.getCityTariff;
import static utils.dmsConstants.TarifName.*;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DMSCalculatorServicesTest extends BaseTest {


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

    @DisplayName("При выборе услуг: Вызов врача и Поликлиническое обслуживание название тарифа: \"Базовый\", тариф соответствует своей цене")
    @Test
    public void checkBasicTariff () {
        dmsPage.openDmsPage()
                .chooseCity(CityName.Moscow)
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear));
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertEquals(dmsPage.getTariffName().getText(),"Базовый");
        Assertions.assertTrue((displayedPrice == (getCityTariff(Moscow) + belowYearAgeCoef) * BasicTarif));
    }


    @DisplayName("При выборе доп.услуг: базовые+ Экстренная госпитализация, Скорая медицинская помощь название тарифа: \"Полный\", тариф соответствует своей цене")
    @Test
    public void checkFullTariff() {
        dmsPage.openDmsPage()
                .chooseCity(CityName.Moscow)
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .getInstantHospitalisationCheckbox().click();
        dmsPage.getEmergencyMedicalCareCheckbox().click();
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        System.out.println(displayedPrice);
        Assertions.assertEquals(dmsPage.getTariffName().getText(),"Полный");
        Assertions.assertTrue((displayedPrice == (getCityTariff(Moscow) + belowYearAgeCoef) * Full));
    }


    @DisplayName("При выборе доп.услуг:  полные+ Стоматология название тарифа: \"Максимальный\", тариф соответствует своей цене")
    @Test
    public void checkMaxtariff() {
        dmsPage.openDmsPage()
                .chooseCity(CityName.Moscow)
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .getInstantHospitalisationCheckbox().click();
        dmsPage.getEmergencyMedicalCareCheckbox().click();
        dmsPage.getDentalCareCheckbox().click();
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertEquals(dmsPage.getTariffName().getText(),"Максимальный");
        Assertions.assertTrue(displayedPrice == (getCityTariff(Moscow) + belowYearAgeCoef) * Max);
    }


}



