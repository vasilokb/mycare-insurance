package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.ActionsUtil;
import java.util.ArrayList;
import java.util.List;

public class PropertyServiceSendApplicationHousePage extends BasePage {

    // Constants
    public static final String sendApplicationHouseCalculatePageLink = "http://172.17.1.61/insurance/house/filling";
    public static final String dateOfBirthPath = "//input[@name='dateOfBirth']";
    public static final String cityFieldPath = "//div[@aria-controls=':r5:']";
    public static final String cityOptionFieldsPath = "//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']//li";
    public static final String cityMoscowFieldPath = "//li[@data-value='Москва']";
    public static final String yearBuiltFieldPath = "//input[@name='flatBirth']";
    public static final String wallsFieldPath = "//div[@aria-controls=':r8:']";
    public static final String wallsWoodFieldPath = "//li[@data-value='Дерево']";
    public static final String locationFieldPath = "//div[@aria-controls=':r9:']";
    public static final String locationSuburbFieldPath = "//li[@data-value='Пригород']";
    public static final String insuranceProgramButtonPath = "//fieldset[@class='YhWWNAeU']//button[2]";
    public static final String pressedInsuranceProgramButtonPath =
            "//fieldset[@class='YhWWNAeU']//button[contains(@class, 'MuiButton-contained')]";
    public static final String paymentIntervalsButtonPath = "//span/input[@value='3']";
    public static final String pressedPaymentIntervalsButtonPath = "//span[contains(@class, 'Mui-checked')]";
    public static final String applicationButtonPath = "//button[text()='Оформить заявку']";
    public static final String applicationHouseProcessingFlagPath = "//legend[text()='Личные данные:']";
    public static final String ageOfPropertyFieldPath = "//div[@aria-controls=':ra:']";
    public static final String ageOfPropertyOverFiveYearsFieldPath = "//li[@data-value='Старее 5 лет']";
    public static final String errorAgeDateOfBirthPath = "//p[contains(text(), 'Допустимый возраст от 18 до 70 лет')]";
    public static final String errorMinimumYearBuiltPath = "//p[contains(text(), 'Минимальный год - 1950')]";
    public static final String errorMaximumYearBuiltPath = "//p[contains(text(), 'Максимальный год - текущий')]";
    public static final String errorEmptyFieldDateOfBirthPath = "//p[contains(text(), 'Пожалуйста, заполните поле')]";
    public static final String errorEmptyFieldYearBuiltPath = "//p[contains(text(), 'Необходимо заполнить форму')]";
    public static final String errorEmptyFieldLocationPath = "//p[contains(text(), 'Необходимо заполнить форму')]";
    public static final String errorEmptyFieldCityPath = "//p[contains(text(), 'Необходимо заполнить форму')]";
    public static final String errorEmptyFieldWallPath = "//p[contains(text(), 'Необходимо заполнить форму')]";
    public static final String calculationPath = "//span[@class='MuiTypography-root MuiTypography-subtitle1 css-ujzeow']";
    public static final String regionFieldPath = "//input[@name='region']";
    public static final String cityFormalizationFieldPath = "//input[@name='city']";
    public static final String districtFieldPath = "//input[@name='district']";
    public static final String streetFieldPath = "//input[@name='street']";
    public static final String houseFieldPath = "//input[@name='houseNumber']";
    public static final String hullFieldPath = "//input[@name='buildNumber']";
    public static final String insuranceStartDateFieldPath = "//input[@name='insuranceStartDate']";
    public static final String insuranceEndDateFieldPath = "//input[@name='insuranceEndDate']";
    public static final String consentCheckboxPath = "//input[@name='agreement']";

    // Methods
    public PropertyServiceSendApplicationHousePage() {
        PageFactory.initElements(driver, this);
        open(sendApplicationHouseCalculatePageLink);
    }

    public WebElement getDateOfBirthField() {
        return driver.findElement(By.xpath(dateOfBirthPath));
    }

    public WebElement getCityField() {
        return driver.findElement(By.xpath(cityFieldPath));
    }

    public WebElement getCityOptionField() {
        return driver.findElement(By.xpath(cityMoscowFieldPath));
    }

    public WebElement getYearBuiltField() {
        return driver.findElement(By.xpath(yearBuiltFieldPath));
    }

    public WebElement getWallsField() {
        return driver.findElement(By.xpath(wallsFieldPath));
    }

    public WebElement getWallsOptionField() {
        return driver.findElement(By.xpath(wallsWoodFieldPath));
    }

    public WebElement getLocationField() {
        return driver.findElement(By.xpath(locationFieldPath));
    }

    public WebElement getLocationOptionField() {
        return driver.findElement(By.xpath(locationSuburbFieldPath));
    }

    public WebElement getInsuranceProgramButton() {
        return driver.findElement(By.xpath(insuranceProgramButtonPath));
    }

    public WebElement getPressedInsuranceProgramButton() {
        return driver.findElement(By.xpath(pressedInsuranceProgramButtonPath));
    }

    public WebElement getPaymentIntervalsButton() {
        return driver.findElement(By.xpath(paymentIntervalsButtonPath));
    }

    public WebElement getPressedPaymentIntervalsButtonButton() {
        return driver.findElement(By.xpath(pressedPaymentIntervalsButtonPath));
    }

    public WebElement getApplicationButton() {
        return driver.findElement(By.xpath(applicationButtonPath));
    }

    public WebElement getApplicationHouseProcessingFlag() {
        return driver.findElement(By.xpath(applicationHouseProcessingFlagPath));
    }

    public WebElement getAgeOfPropertyField() {
        return driver.findElement(By.xpath(ageOfPropertyFieldPath));
    }

    public WebElement getAgeOfPropertyOptionField() {
        return driver.findElement(By.xpath(ageOfPropertyOverFiveYearsFieldPath));
    }

    public void settingValues() {
        WebElement dateOfBirthField = getDateOfBirthField();
        dateOfBirthField.click();
        dateOfBirthField.sendKeys("15.11.2006");
        getCityField().click();
        getCityOptionField().click();
        WebElement yearBuiltField = getYearBuiltField();
        yearBuiltField.click();
        yearBuiltField.sendKeys("2020");
        getWallsField().click();
        getWallsOptionField().click();
        getLocationField().click();
        getLocationOptionField().click();
        getAgeOfPropertyField().click();
        getAgeOfPropertyOptionField().click();
        getPaymentIntervalsButton().click();
        getPressedPaymentIntervalsButtonButton().click();
    }

    public WebElement getErrorAgeDateOfBirth() {
        return driver.findElement(By.xpath(errorAgeDateOfBirthPath));
    }

    public WebElement getErrorMinimumYearBuilt() {
        return driver.findElement(By.xpath(errorMinimumYearBuiltPath));
    }

    public WebElement getErrorMaximumYearBuilt() {
        return driver.findElement(By.xpath(errorMaximumYearBuiltPath));
    }

    public WebElement getErrorEmptyFieldDateOfBirth() {
        return driver.findElement(By.xpath(errorEmptyFieldDateOfBirthPath));
    }

    public WebElement getErrorEmptyFieldYearBuilt() {
        return driver.findElement(By.xpath(errorEmptyFieldYearBuiltPath));
    }

    public WebElement getErrorEmptyFieldLocation() {
        return driver.findElement(By.xpath(errorEmptyFieldLocationPath));
    }

    public WebElement getErrorEmptyFieldCity() {
        return driver.findElement(By.xpath(errorEmptyFieldCityPath));
    }

    public WebElement getEmptyFieldWall() {
        return driver.findElement(By.xpath(errorEmptyFieldWallPath));
    }

    public List<WebElement> getAllErrorEmptyFields() {
        List<WebElement> errorEmptyFields = new ArrayList<>();
        errorEmptyFields.add(getErrorEmptyFieldDateOfBirth());
        errorEmptyFields.add(getErrorEmptyFieldYearBuilt());
        errorEmptyFields.add(getErrorEmptyFieldLocation());
        errorEmptyFields.add(getErrorEmptyFieldCity());
        errorEmptyFields.add(getEmptyFieldWall());
        return errorEmptyFields;
    }

    public List<WebElement> getCityOptionFields() {
        return driver.findElements(By.xpath(cityOptionFieldsPath));
    }

    public WebElement getWallsOptionField(String wall) {
        return driver.findElement(By.xpath("//li[@data-value='" + wall + "']"));
    }

    public WebElement getLocationOptionField(String location) {
        return driver.findElement(By.xpath("//li[@data-value='" + location + "']"));
    }

    public WebElement getAgeOfPropertyOptionField(String ageOfProperty) {
        return driver.findElement(By.xpath("//li[@data-value='" + ageOfProperty + "']"));
    }

    public WebElement getInsuranceProgramButtons(String insuranceProgram) {
        return driver.findElement(By.xpath("//button//span[contains(text(), '" + insuranceProgram +"')]"));
    }

    public WebElement getPaymentIntervalButtons(String paymentInterval) {
        return driver.findElement(By.xpath("//span[contains(text(), '" + paymentInterval +"')]"));
    }
    public WebElement getCalculation() {
        return driver.findElement(By.xpath(calculationPath));
    }

    public void setAllFields(List<String> data) {
        ActionsUtil actions = new ActionsUtil(driver);
        WebElement dateOfBirthField = getDateOfBirthField();
        dateOfBirthField.click();
        dateOfBirthField.sendKeys(data.get(0));
        WebElement yearBuiltField = getYearBuiltField();
        yearBuiltField.click();
        yearBuiltField.sendKeys(data.get(1));
        WebElement cityField = getCityField();
        cityField.click();
        actions.alternativeSelectElementFromDropdown(getCityOptionFields(), data.get(2));
        WebElement wallField = getWallsField();
        wallField.click();
        WebElement wallOptionField = getWallsOptionField(data.get(3));
        wallOptionField.click();
        WebElement locationField = getLocationField();
        locationField.click();
        WebElement locationOption = getLocationOptionField(data.get(4));
        locationOption.click();
        WebElement ageOfPropertyField = getAgeOfPropertyField();
        ageOfPropertyField.click();
        WebElement ageOfPropertyOptionField = getAgeOfPropertyOptionField(data.get(5));
        ageOfPropertyOptionField.click();
        WebElement insuranceProgramButton = getInsuranceProgramButtons(data.get(6));
        insuranceProgramButton.click();
        WebElement paymentIntervalsButton = getPaymentIntervalButtons(data.get(7));
        paymentIntervalsButton.click();
    }

    public void switchToFormalizationPage() {
        settingValues();
        getApplicationButton().click();
    }

    public WebElement getRegionFieldPath() {
        return driver.findElement(By.xpath(regionFieldPath));
    }

    public WebElement getCityFormalizationField() {
        return driver.findElement(By.xpath(cityFormalizationFieldPath));
    }

    public WebElement getDistrictField() {
        return driver.findElement(By.xpath(districtFieldPath));
    }

    public WebElement getStreetField() {
        return driver.findElement(By.xpath(streetFieldPath));
    }

    public WebElement getHouseField() {
        return driver.findElement(By.xpath(houseFieldPath));
    }

    public WebElement getHullField() {
        return driver.findElement(By.xpath(hullFieldPath));
    }

    public WebElement getInsuranceStartDateField() {
        return driver.findElement(By.xpath(insuranceStartDateFieldPath));
    }

    public WebElement getInsuranceEndDateField() {
        return driver.findElement(By.xpath(insuranceEndDateFieldPath));
    }

    public WebElement getConsentCheckbox() {
        return driver.findElement(By.xpath(consentCheckboxPath));
    }
}