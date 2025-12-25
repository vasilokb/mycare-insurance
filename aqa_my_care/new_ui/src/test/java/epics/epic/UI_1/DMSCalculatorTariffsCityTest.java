package epics.epic.UI_1;


import com.codeborne.selenide.WebDriverRunner;
import core.BaseTest;
import org.junit.jupiter.api.*;
import pages.DMSPage;
import utils.dmsConstants.AgeEnum;
import utils.dmsConstants.CityName;
import utils.dmsConstants.SwitchAge;

import static utils.dmsConstants.AgeTariff.belowYearAgeCoef;
import static utils.dmsConstants.CityTarifName.*;
import static utils.dmsConstants.SwitchCity.getCityTariff;
import static utils.dmsConstants.TarifName.BasicTarif;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DMSCalculatorTariffsCityTest extends BaseTest {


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


    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Москва составляет 2.5")
    @Test
    public void checkMoscowTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.Moscow);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Moscow) + belowYearAgeCoef) * BasicTarif));
    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Санкт-Петербург составляет 2.4")
    @Test
    public void piterTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.SaintPetersburg);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(SaintPetersburg) + belowYearAgeCoef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Нижний Новгород составляет 2.2")
    @Test
    public void nizhnyTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.NizhniyNovgorod);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(NizhniyNovgorod) + belowYearAgeCoef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Новосибирск составляет 2.2")
    @Test
    public void novosibTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.Novosibirsk);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Novosibirsk) + belowYearAgeCoef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Ростов-на-Дону составляет 2.2")
    @Test
    public void rostovTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.RostovOnDon);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(RostovOnDon) + belowYearAgeCoef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Казань составляет 2.2")
    @Test
    public void kazanTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.Kazan);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Kazan) + belowYearAgeCoef) * BasicTarif));
    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Саратов составляет 2.2")
    @Test
    public void saratovTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.Saratov);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Saratov) + belowYearAgeCoef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Самара составляет 2.2")


    @Test
    public void samaraTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.Samara);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Samara) + belowYearAgeCoef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Челябинск составляет 2.2")
    @Test
    public void chelyabinskTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.Chelyabinsk);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Chelyabinsk) + belowYearAgeCoef) * BasicTarif));

    }

    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Екатеринбург составляет 2.2")
    @Test
    public void eburgTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.Ekaterinburg);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Ekaterinburg) + belowYearAgeCoef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Хабаровск составляет 2.6")
    @Test
    public void khabarovskTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.Khabarovsk);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Khabarovsk) + belowYearAgeCoef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Красноярск составляет 2.6")
    @Test
    public void krasnoyarskTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.Krasnoyarsk);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Krasnoyarsk) + belowYearAgeCoef) * BasicTarif));

    }


    @DisplayName("При оформлении полиса ДМС коэффицент наценки города: Владивосток составляет 2.6")
    @Test
    public void vladivostokTestBasic() {
        dmsPage.openDmsPage()
                .setDateByDigitsFirstPage("параметры", "Дата рождения", switchAge.setAge(AgeEnum.belowYear))
                .chooseCity(CityName.Vladivostok);
        int displayedPrice = Integer.parseInt(dmsPage.getExactPrice().getText().substring(0, dmsPage.getExactPrice().getText().length() - 2));
        Assertions.assertTrue((displayedPrice == (getCityTariff(Vladivostok) + belowYearAgeCoef) * BasicTarif));

    }
}



