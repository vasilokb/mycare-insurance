package pages;


import com.codeborne.selenide.SelenideElement;
import com.github.javafaker.Faker;
import core.BasePage;
import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.Keys;


import java.util.Calendar;
import java.util.Locale;


import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.logevents.SelenideLogger.step;
import static constants.Constants.BASE_URI;

@Setter
@Getter
public class DMSPage extends BasePage {
    private final SelenideElement healthMenuLink = $x("//button[text()='Здоровье']");
    private final SelenideElement dmsLink = $x("//a[@href='/insurance/dms']");
    private final SelenideElement arrangeInsuranceButton = $x("//a[text()='Оформить']");
    private final SelenideElement calendarInput = $x("//label[text()='Дата рождения*']//..//..//descendant::button");


    private final SelenideElement calendarOfInsuredInput = $x("//legend[text()='Застрахованный:']/.././descendant::button");


    private final SelenideElement calendarInsuranceStart = $x("//legend[text()='Срок страхования:']/../descendant::button");


    private final SelenideElement cityChoiceInput = $x("//label[text()='Город страхования*']/following-sibling::div");


    private final SelenideElement confirmArrangeInsuranceButton = $x("//button[text()='Оформить заявку']");


    private final SelenideElement currentDateTextField = $x("//button[contains(@class,'CalendarHeader')]");
    private final SelenideElement firstName = $x("//input[@name='firstName']");


    private final SelenideElement lastName = $x("//input[@name='lastName']");
    private final SelenideElement middleName = $x("//input[@name='middleName']");

    private final SelenideElement firstNameOfInsured = $x("//input[@name='firstNameOfInsured']");


    private final SelenideElement lastNameOfInsured = $x("//input[@name='lastNameOfInsured']");


    private final SelenideElement middleNameOfInsured = $x("//input[@name='middleNameOfInsured']");
    private final SelenideElement region = $x("//input[@name='region']");
    private final SelenideElement district = $x("//input[@name='district']");
    private final SelenideElement street = $x("//input[@name='street']");
    private final SelenideElement houseNumber = $x("//input[@name='houseNumber']");


    private final SelenideElement buildNumber = $x("//input[@name='buildNumber']");


    private final SelenideElement apartNumber = $x("//input[@name='apartNumber']");
    private final SelenideElement privateButton = $x("//button[contains(text(),'Частным')]");


    private final SelenideElement cityOfInsured = $x("//input[@name='city']");


    private final SelenideElement email = $x("//input[@name='email']");
    private final SelenideElement passwordNumber = $x("//input[@name='documentNum']");
    private final SelenideElement phoneNumber = $x("//input[@name='phoneNumber']");


    private final SelenideElement nameFacilityIssued = $x("//input[@name='nameFacilityIssued']");


    private final SelenideElement dateOfPasswordInsured = $x("//legend[text()='Паспортные данные']/../descendant::button");


    private final SelenideElement middleNameOfInsurerCheckbox = $x("//legend[contains(text(),'Страхователь')]/../descendant::input[@type='checkbox']");
    private final SelenideElement middleNameOfInsuredCheckbox = $x("//legend[contains(text(),'Застрахованный')]/../descendant::input[@type='checkbox']");


    private final SelenideElement monthLeftArrow = $x("//button[@title='Предыдущий месяц']");
    private final SelenideElement monthRightArrow = $x("//button[@title='Следующий месяц']");
    private final SelenideElement calendarSecondPage = $x("//label[text()='Дата рождения*']/../descendant::button");


    private final SelenideElement instantHospitalisationCheckbox = $x("//input[@name='emergencyHospitalization']");
    private final SelenideElement dentalCareCheckbox = $x("//input[@name='dentalCare']");
    private final SelenideElement emergencyMedicalCareCheckbox = $x("//input[@name='emergencyMedicalCare']");


    private final SelenideElement tariffName = $x("//p[text()='Рекомендуется пакет:']/following-sibling::p");
    private final SelenideElement tariffPrice = $x("//p[contains(text(),'Точный расчет')]/span");


    private final SelenideElement maleGender = $x("//li[@data-value='MALE']");
    private final SelenideElement femaleGender = $x("//li[@data-value='FEMALE']");


    private final SelenideElement agreementCheckbox = $x("//span[contains(text(),'Даю согласие')]/../descendant::input");


    private final SelenideElement sendButton = $x("//button[text()='Отправить']");


    private final SelenideElement genderOfInsuredInput = $x("//legend[contains(text(),'Застрахованный')]/../descendant::span[contains(text(),'Пол')]/ancestor::div[contains(@class,'MuiFormControl')]");
    private final SelenideElement genderOfInsurerInput = $x("//legend[contains(text(),'Страхователь')]/../descendant::span[contains(text(),'Пол')]/ancestor::div[contains(@class,'MuiFormControl')]");


    private final SelenideElement purpleCheckIcon = $x("//*[@data-testid='CheckCircleIcon']");
    private final SelenideElement exactPrice = $x("//p[contains(text(),'Точный расчет')]/span");


    private final SelenideElement packageName = $x("//p[contains(text(),'пакет')]/following-sibling::p");


    public DMSPage openDmsPage() {
        open(BASE_URI + "insurance/dms/application-filling");
        return this;
    }


    private DMSPage setValue(SelenideElement element, String value) {
        element.sendKeys(Keys.CONTROL + "A");
        element.sendKeys(Keys.DELETE);
        element.setValue(value);
        return this;
    }


    public SelenideElement getErrorField(SelenideElement element) {
        String elementXpath = element.getSearchCriteria();
        return $x(elementXpath.substring(9) + "/../../p");
    }


    public SelenideElement getH2(String h2) {
        String ours = String.format("//h2[contains(normalize-space(), '%s')]", h2);
        return $x(ours);
    }


    public DMSPage setName(String value) {
        return setValue(firstName, value);
    }


   public DMSPage setLastName(String value) {
        return setValue(lastName, value);
    }


    public DMSPage setLastNameOfInsured(String value) {
        return setValue(lastNameOfInsured, value);
    }




    public DMSPage setNameOfInsured(String value) {
        return setValue(firstNameOfInsured, value);
    }


    public DMSPage setMiddleName(String value) {
        return setValue(middleName, value);
    }


    public DMSPage setMiddleNameOfInsured(String value) {
        return setValue(middleNameOfInsured, value);
    }


    public DMSPage setEmailOfInsured(String value) {
        return setValue(email, value);
    }


    public DMSPage setPhoneOfInsured(String value) {
        phoneNumber.click();
        phoneNumber.sendKeys(Keys.CONTROL + "A");
        phoneNumber.sendKeys(Keys.BACK_SPACE);
        phoneNumber.sendKeys(value);
        return this;


    }


    public DMSPage setPasswordOfInsured(String value) {
        return setValue(passwordNumber, value);
    }


    public DMSPage setNameFacilityIssued(String value) {
        nameFacilityIssued.setValue(value);
        return setValue(nameFacilityIssued, value);
    }

    public DMSPage setGender(String value) {
        if (value.equals("male")) {
            maleGender.click();
        } else if (value.equals("female")) {
            femaleGender.click();
        }
        return this;
    }


    public DMSPage chooseCity(String cityName) {
        getCityChoiceInput().click();
        String xpath = String.format("//li[text()='%s']", cityName);
        $x(xpath).click();
        return this;
    }


    public DMSPage setRegion(String value) {
        return setValue(region, value);
    }


    public DMSPage setDistrict(String value) {
        return setValue(district, value);
    }


    public DMSPage setStreet(String value) {
        return setValue(street, value);
    }


    public DMSPage setHouseNumber(String value) {
        return setValue(houseNumber, value);
    }


    public DMSPage setBuildNumber(String value) {
        return setValue(buildNumber, value);
    }


    public DMSPage setApartNumber(String value) {
        return setValue(apartNumber, value);
    }


    public DMSPage setCityOfInsured(String value) {
        return setValue(cityOfInsured, value);
    }


    public SelenideElement getCalendarErrorField(String blockName, String inputName) {
        String xpath = String.format("//legend[contains(text(),'%s')]/../descendant::label[contains(text(),'%s')]/../../descendant::p", blockName, inputName);
        return $x(xpath);
    }


    public DMSPage setDateManually(String blockName, String inputName, int year, int month, int day) {


        String xpath = String.format("//legend[contains(text(),'%s')]/../descendant::label[contains(text(),'%s')]/../descendant::button", blockName, inputName); // our calendar button locator
        //set year
        SelenideElement element = $x(xpath);
        element.click();
        SelenideElement yearmenu = $x("//div[contains(@class,'MuiPickersFadeTransitionGroup-root') and contains(@class, 'css-1bx5ylf')]/..//descendant::*[@data-testid='ArrowDropDownIcon']");
        yearmenu.hover();
        yearmenu.click();
        String yearXpath = String.format("//button[text()='%s']", year);
        SelenideElement yearElement = $x(yearXpath);
        yearElement.click();


        //set  month
        int currentMonth = Calendar.getInstance().get(Calendar.MONTH);


        if (month < currentMonth) {
            int clickNumber = currentMonth - month;
            for (int i = 0; i < clickNumber; i++) {
                $x("//button[@title='Предыдущий месяц']").click();
            }
        } else if (month > currentMonth) {
            int clickNumber = month - currentMonth;
            for (int i = 0; i < clickNumber; i++) {
                $x("//button[@title='Следующий месяц']").click();
            }
        }
//set day


        $x("//div[contains(@class,'DayCalendar')]/button[text()=" + day + "]").click();


        return this;


    }


    public DMSPage setDateByDigits(String blockName, String inputName, String keySet) {
        String xpath = String.format("//legend[contains(text(),'%s')]/../descendant::label[contains(text(),'%s')]/../descendant::input", blockName, inputName);
        SelenideElement element = $x(xpath);
        executeJavaScript("arguments[0].click();", element);


        element.sendKeys(Keys.CONTROL + "A");
        element.sendKeys(Keys.BACK_SPACE);
        element.sendKeys(keySet);
        return this;
    }


    public DMSPage setDateByDigitsFirstPage(String blockName, String inputName, String keySet) {
        String xpath = String.format("//legend[contains(text(),'%s')]/../descendant::label[contains(text(),'%s')]/../descendant::input", blockName, inputName);
        SelenideElement element = $x(xpath);
        element.click();


        element.sendKeys(Keys.CONTROL + "A");
        element.sendKeys(Keys.BACK_SPACE);
        element.sendKeys(keySet);
        return this;
    }


    public void setAllValidFields() {
        Faker fakerRu = new Faker(new Locale("ru"));
        Faker faker = new Faker();
        DMSPage dmsPage = new DMSPage();
        step("Get to dms page and fill in 1st page", () -> {
            dmsPage
                    .openDmsPage()
                    .setDateManually("параметры страховки", "Дата рождения", 1990, 9, 5)
                    .chooseCity("Хабаровск");
            dmsPage.getConfirmArrangeInsuranceButton().click();
        });
        step("Fill in 2nd page: Insurer data", () -> {
            dmsPage.setName("Данила")
                    .setLastName("Попов");
            dmsPage.getMiddleNameOfInsurerCheckbox().click();
            dmsPage.setMiddleName("Андреевич")


                    .setDateManually("Страхователь", "Дата рождения", 1990, 9, 5);
dmsPage.getGenderOfInsurerInput().click();
            dmsPage.setGender("male");
        });


        step("Fill in 2nd page: Insured person data", () -> {
            dmsPage.setNameOfInsured("Саша")
                    .setLastNameOfInsured("Попова")
                    .getMiddleNameOfInsuredCheckbox().click();
            dmsPage.setMiddleNameOfInsured("Даниловна")
                    .setDateManually("Застрахованный", "Дата рождения", 2022, 9, 5);
            dmsPage.getGenderOfInsuredInput().click();
            dmsPage.setGender("female");
        });
        step("Fill in 2nd page: Registration Address", () -> {
            dmsPage.setRegion("Пресненский район")
                    .setCityOfInsured("Сити")
                    .setStreet("Пресненская набережная")
                    .setDistrict("Пресненский")
                    .setHouseNumber(fakerRu.address().buildingNumber())
                    .setBuildNumber(fakerRu.address().buildingNumber())
                    .setApartNumber(fakerRu.address().buildingNumber());
        });
        step("Fill in 2nd page: Contact data", () -> {
            dmsPage
                    .setEmailOfInsured(faker.internet().emailAddress())
                    .setPhoneOfInsured(faker.numerify("##########"));
        });
        step("Fill in 2nd page: Passport data", () -> {
            dmsPage
                    .setPasswordOfInsured("4510456836")
                    .setNameFacilityIssued("УФМС")
                    .setDateManually("Паспортные данные", "Дата выдачи", 2014, 2, 3);


        });
        step("Fill in 2nd page: Insurance start data", () -> {
            dmsPage
                    .setDateManually("Срок страхования", "Дата начала", 2033, 7, 3);


        });
    }
}

