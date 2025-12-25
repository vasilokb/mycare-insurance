package pages;

import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.io.File;

public class CommercialRealEstateCalculationPage extends MainPageNew {

    @FindBy(xpath = "(//div[@role='combobox'])[1]")
    private WebElement cityInsuranceDropDownList;

    @FindBy(xpath = "//input[@name='insuranceSquare']")
    private WebElement areaOfThePremisesTextField;

    @FindBy(xpath = "(//div[@role='combobox'])[2]")
    private WebElement objectTypeDropDownList;

    @FindBy(xpath = "//input[@name='insuranceSum']")
    private WebElement insuredAmountOfTheObjectTextField;

    @FindBy(xpath = " //input[@name='paymentFrequency' and @value='1']")
    private WebElement paymentFrequencyOneMonthRadioButton;

    @FindBy(xpath = " //input[@name='paymentFrequency' and @value='3']")
    private WebElement paymentFrequencyIsOnceEveryThreeMonthsRadioButton;

    @FindBy(xpath = " //input[@name='paymentFrequency' and @value='6']")
    private WebElement paymentFrequencyIsOnceEverySixMonthsRadioButton;

    @FindBy(xpath = " //input[@name='paymentFrequency' and @value='12']")
    private WebElement paymentFrequencyOfPaymentInFullRadioButton;

    @FindBy(xpath = "//*[text()='Оформить заявку']")
    private WebElement submitAnApplicationButton;

    //Данные представителя компании
    @FindBy(xpath = "//input[@name='firstName']")
    private WebElement firstNameTextField;

    @FindBy(xpath = "//input[@name='lastName']")
    private WebElement lastNameTextField;

    @FindBy(xpath = "//input[@name='middle']")
    private WebElement middleNameTextField;

    @FindBy(xpath = "//input[@name='dateOfBirth']")
    private WebElement dateOfBirthTextField;

    @FindBy(xpath = "//input[@name='jobTitle']")
    private WebElement jobTitleTextField;

    //Паспортные данные представителя компании
    @FindBy(xpath = "//input[@name='seriesPassport']")
    private WebElement seriesPassportTextField;

    @FindBy(xpath = "//input[@name='numberPassport']")
    private WebElement numberPassportTextField;

    @FindBy(xpath = "//input[@name='nameFacilityIssued']")
    private WebElement nameFacilityIssuedTextField;

    @FindBy(xpath = "//input[@name='dateOfBirthIssued']")
    private WebElement dateOfBirthIssuedTextField;

    @FindBy(xpath = "//input[@name='dateIssuedDocument']")
    private WebElement dateIssuedDocumentTextField;

    //документ-основания
    @FindBy(xpath = "//div[@role='combobox']")
    private WebElement documentTypeDropDownList;

    @FindBy(xpath = "//input[@name='numberDocument']")
    private WebElement numberDocumentTextField;

    @FindBy(xpath = "//input[@name='startDateDocument']")
    private WebElement startDateDocumentTextField;

    @FindBy(xpath = "//input[@name='endDateDocument']")
    private WebElement endDateDocumentTextField;

    //Данные компании
    @FindBy(xpath = "//input[@name='fullNameCompany']")
    private WebElement fullNameCompanyTextField;

    @FindBy(xpath = "//input[@name='shortNameCompany']")
    private WebElement shortNameCompanyTextField;

    @FindBy(xpath = "//input[@name='inn']")
    private WebElement innTextField;

    @FindBy(xpath = "//input[@name='ogrn']")
    private WebElement ogrnTextField;

    @FindBy(xpath = "//input[@name='kpp']")
    private WebElement kppTextField;

    //Юридический адрес компании
    @FindBy(xpath = "//input[@name='country']")
    private WebElement countryTextField;

    @FindBy(xpath = "//input[@name='region']")
    private WebElement regionTextField;

    @FindBy(xpath = "//input[@name='city']")
    private WebElement cityTextField;

    @FindBy(xpath = "//input[@name='district']")
    private WebElement districtTextField;

    @FindBy(xpath = "//input[@name='street']")
    private WebElement streetTextField;

    @FindBy(xpath = "//input[@name='houseNumber']")
    private WebElement houseNumberTextField;

    @FindBy(xpath = "//input[@name='buildNumber']")
    private WebElement buildNumberTextField;

    @FindBy(xpath = "//input[@name='apartNumber']")
    private WebElement apartNumberTextField;

    //Контактные данные
    @FindBy(xpath = "//input[@name='email']")
    private WebElement emailTextField;

    @FindBy(xpath = "//input[@name='phoneNumber']")
    private WebElement phoneNumberTextField;

    //Кнопка выбрать файл
    @FindBy(xpath = "//button[text()='Выбрать файл']")
    private WebElement selectFileButton;

    @FindBy(xpath = "//input[@type='file']")
    private WebElement fileInput;

    //Срок страхования
    @FindBy(xpath = "//input[@name='insurancePeriod.insuranceStartDate']")
    private WebElement insuranceStartDateTextField;

    @FindBy(xpath = "//input[@name='insurancePeriod.insuranceEndDate']")
    private WebElement insuranceEndDateTextField;

    @FindBy(xpath = "//*[text()='Даю согласие на сбор и обработку персональных данных']")
    private WebElement agreementCheckbox;

    @FindBy(xpath = "//button[text()='Отправить']")
    private WebElement sendButton;

    @Getter
    public enum City {
        MOSCOW("Москва"),
        ST_PETERSBURG("Санкт-Петербург"),
        NIZHNY_NOVGOROD("Нижний Новгород"),
        YEKATERINBURG("Екатеринбург"),
        NOVOSIBIRSK("Новосибирск"),
        ROSTOV_ON_DON("Ростов-на-дону");

        private final String name;

        City(String name) {
            this.name = name;
        }
    }

    @Getter
    public enum ObjectType {
        UNFINISHED_CONSTRUCTION_PROJECT("Объект незавершенного строительства"),
        CONSTRUCTION_SITES("Стройплощадки"),
        RESIDENTIAL_BUILDINGS_RECONSTRUCTION("Жилые здания (реконструкция)"),
        NON_RESIDENTIAL_BUILDINGS_RECONSTRUCTION("Не жилые здания (реконструкция)");

        private final String type;

        ObjectType(String type) {
            this.type = type;
        }
    }

    @Getter
    public enum TypeOfRisk {
        BASIC("Базовый"),
        COMPREHENSIVE("Полный"),
        MAXIMUM("Максимальный");

        private final String type;

        TypeOfRisk(String type) {
            this.type = type;
        }
    }

    @Getter
    public enum PaymentFrequency {
        ONCE_A_MONTH("раз в месяц"),
        ONCE_EVERY_THREE_MONTHS("раз в 3 месяца"),
        ONCE_EVERY_SIX_MONTHS("раз в 6 месяцев"),
        IN_FULL("Целиком");

        private final String frequency;

        PaymentFrequency(String frequency) {
            this.frequency = frequency;
        }
    }

    @Getter
    public enum DocumentType {
        POWER_OF_ATTORNEY("доверенность"),
        CHARTER("устав");

        private final String type;

        DocumentType(String type) {
            this.type = type;
        }
    }


    public CommercialRealEstateCalculationPage selectCityInsuranceDropDownList(City cityName) {
        customWaits.waitForClickable(cityInsuranceDropDownList).click();
        WebElement cityNameWebElement = customWaits.waitForClickable(By.xpath("//*[text()='" + cityName.getName() + "']"));
        cityNameWebElement.click();
        return this;
    }

    public CommercialRealEstateCalculationPage sendTextToAreaOfThePremisesTextField(String square) {
        customWaits.waitForClickable(areaOfThePremisesTextField).sendKeys(square);
        return this;
    }

    public CommercialRealEstateCalculationPage selectObjectType(ObjectType objectType) {
        customWaits.waitForClickable(objectTypeDropDownList).click();
        WebElement objectTypeWebElement = customWaits.waitForClickable(By.xpath("//*[text()='" + objectType.getType() + "']"));
        objectTypeWebElement.click();
        return this;
    }

    public CommercialRealEstateCalculationPage selectTypeOfRisc(TypeOfRisk riskType) {
        WebElement riskTypeWebElement = customWaits.waitForClickable(By.xpath("//*[text()='" + riskType.getType() + "']"));
        riskTypeWebElement.click();
        return this;
    }

    public CommercialRealEstateCalculationPage sendTextToInsuredAmountOfTheObjectTextField(String sum) {
        customWaits.waitForClickable(insuredAmountOfTheObjectTextField).sendKeys(sum);
        return this;
    }

    public CommercialRealEstateCalculationPage selectPaymentFrequency(PaymentFrequency frequency) {
        WebElement paymentFrequencyWebElement = customWaits.waitForClickable(By.xpath("//*[text()='" + frequency.getFrequency() + "']"));
        paymentFrequencyWebElement.click();
        return this;
    }

    public CommercialRealEstateCalculationPage clickToSubmitAnApplicationButton() {
        customWaits.waitForClickable(submitAnApplicationButton).click();
        return this;
    }

    public CommercialRealEstateCalculationPage sendDateOfBirth(String dateOfBirth) {
        customWaits.waitForClickable(dateOfBirthTextField).click();
        customWaits.waitForClickable(dateOfBirthTextField).sendKeys(dateOfBirth);
        return this;
    }

    public CommercialRealEstateCalculationPage sendDateOfBirthIssued(String date) {
        customWaits.waitForClickable(dateOfBirthIssuedTextField).click();
        customWaits.waitForClickable(dateOfBirthIssuedTextField).sendKeys(date);
        return this;
    }

    public CommercialRealEstateCalculationPage sendDateIssuedDocument(String date) {
        customWaits.waitForClickable(dateIssuedDocumentTextField).click();
        customWaits.waitForClickable(dateIssuedDocumentTextField).sendKeys(date);
        return this;
    }

    public CommercialRealEstateCalculationPage choosingADocumentType(DocumentType type) {
        customWaits.waitForClickable(documentTypeDropDownList).click();
        WebElement documentTypeWebElement = customWaits.waitForClickable(By.xpath("//*[text()='" + type.getType() + "']"));
        documentTypeWebElement.click();
        return this;
    }

    public CommercialRealEstateCalculationPage choosingStartDateDocument(String date) {
        customWaits.waitForClickable(startDateDocumentTextField).click();
        customWaits.waitForClickable(startDateDocumentTextField).sendKeys(date);
        return this;
    }

    public CommercialRealEstateCalculationPage choosingEndDateDocument(String date) {
        customWaits.waitForClickable(endDateDocumentTextField).click();
        customWaits.waitForClickable(endDateDocumentTextField).sendKeys(date);
        return this;
    }

    public CommercialRealEstateCalculationPage sendCountry(String country) {
        customWaits.waitForClickable(countryTextField).sendKeys(country);
        return this;
    }

    public CommercialRealEstateCalculationPage addAttachment() {
        File file = new File("src/test/resources/images/iTakSojdet.jpg");
        String absolutePath = file.getAbsolutePath();
        fileInput.sendKeys(absolutePath);
        return this;
    }

    public CommercialRealEstateCalculationPage sendInsuranceStartDate(String date) {
        customWaits.waitForClickable(insuranceStartDateTextField).click();
        customWaits.waitForClickable(insuranceStartDateTextField).sendKeys(date);
        return this;
    }

    public CommercialRealEstateCalculationPage sendInsuranceEndDate(String date) {
        customWaits.waitForClickable(insuranceEndDateTextField).click();
        customWaits.waitForClickable(insuranceEndDateTextField).sendKeys(date);
        return this;
    }

    public CommercialRealEstateCalculationPage sendAgreementCheckbox() {
        customWaits.waitForClickable(agreementCheckbox).click();
        return this;
    }

    public CommercialRealEstateCalculationPage clickSendButton() {
        customWaits.waitForClickable(sendButton).click();
        return this;
    }
}
