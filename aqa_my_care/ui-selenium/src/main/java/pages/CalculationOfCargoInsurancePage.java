package pages;

import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CalculationOfCargoInsurancePage extends MainPageNew {

    @FindBy(xpath = "//input[@name='cargoCost']")
    private WebElement cargoCoastTextField;

    @FindBy(xpath = "(//div[@role='combobox'])[1]")
    private WebElement typeOfCargoDropdownList;

    @FindBy(xpath = "(//div[@role='combobox'])[2]")
    private WebElement deliveryRegionDropdownList;

    @FindBy(xpath = "(//div[@role='combobox'])[3]")
    private WebElement deliveryTypeDropdownList;

    @FindBy(xpath = "//input[@name='paymentFrequency' and @value='1']")
    private WebElement paymentFrequencyOneMonthRadioButton;

    @FindBy(xpath = "//input[@name='paymentFrequency' and @value='3']")
    private WebElement paymentFrequencyIsOnceEveryThreeMonthsRadioButton;

    @FindBy(xpath = "//input[@name='paymentFrequency' and @value='6']")
    private WebElement paymentFrequencyIsOnceEverySixMonthsRadioButton;

    @FindBy(xpath = "//input[@name='paymentFrequency' and @value='12']")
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
    public enum TimeFrequencyOfCargoTransportation {
        ONE_TIME("Разовая"),
        CONSTANT("Постоянная");

        private final String frequency;

        TimeFrequencyOfCargoTransportation(String frequency) {
            this.frequency = frequency;
        }
    }

    @Getter
    public enum TypeOfCargo {
        STANDARD("Стандартный"),
        OVERSIZED("Негабаритный"),
        PERISHABLE("Скоропортящийся"),
        DANGEROUS("Опасный");

        private final String cargoType;

        TypeOfCargo(String cargoType) {
            this.cargoType = cargoType;
        }
    }

    @Getter
    public enum DeliveryRegion {
        RUSSIAN_FEDERATION("РФ"),
        EURASIAN_ECONOMIC_UNION("ЕАЭС"),
        CHINA("Китай");

        private final String region;

        DeliveryRegion(String region) {
            this.region = region;
        }
    }

    @Getter
    public enum DeliveryType {
        RAIL("железнодорожный"),
        AIR("воздушный"),
        ROAD("автомобильный"),
        COMBINED("комбинированный");

        private final String type;

        DeliveryType(String type) {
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

    public CalculationOfCargoInsurancePage selectTheFrequencyOfCargoTransportation(TimeFrequencyOfCargoTransportation frequency) {
        WebElement timeFrequencyWebElement = customWaits.waitForClickable(By.xpath("//*[text()='" + frequency.getFrequency() + "']"));
        timeFrequencyWebElement.click();
        return this;
    }

    public CalculationOfCargoInsurancePage sendCargoCoast(String coast) {
        customWaits.waitForClickable(cargoCoastTextField).click();
        customWaits.waitForClickable(cargoCoastTextField).sendKeys(coast);
        return this;
    }

    public CalculationOfCargoInsurancePage selectTypeOfCargo(TypeOfCargo type) {
        customWaits.waitForClickable(typeOfCargoDropdownList).click();
        WebElement typeOfCargoWebElement = customWaits.waitForClickable(By.xpath("//*[text()='" + type.getCargoType() + "']"));
        typeOfCargoWebElement.click();
        return this;
    }

    public CalculationOfCargoInsurancePage selectDeliveryRegion(DeliveryRegion region) {
        customWaits.waitForClickable(deliveryRegionDropdownList).click();
        WebElement deliveryRegionWebElement = customWaits.waitForClickable(By.xpath("//*[text()='" + region.getRegion() + "']"));
        deliveryRegionWebElement.click();
        return this;
    }

    public CalculationOfCargoInsurancePage selectDeliveryType(DeliveryType type) {
        customWaits.waitForClickable(deliveryTypeDropdownList).click();
        WebElement deliveryTypeWebElement = customWaits.waitForClickable(By.xpath("//*[text()='" + type.getType() + "']"));
        deliveryTypeWebElement.click();
        return this;
    }

    public CalculationOfCargoInsurancePage selectPaymentFrequency(PaymentFrequency frequency) {
        WebElement paymentFrequencyWebElement = customWaits.waitForClickable(By.xpath("//*[text()='" + frequency.getFrequency() + "']"));
        paymentFrequencyWebElement.click();
        return this;
    }

    public CalculationOfCargoInsurancePage clickToSubmitAnApplicationButton() {
        customWaits.waitForClickable(submitAnApplicationButton).click();
        return this;
    }

    public CalculationOfCargoInsurancePage sendDateOfBirth(String dateOfBirth) {
        customWaits.waitForClickable(dateOfBirthTextField).click();
        customWaits.waitForClickable(dateOfBirthTextField).sendKeys(dateOfBirth);
        return this;
    }

    public CalculationOfCargoInsurancePage sendDateOfBirthIssued(String date) {
        customWaits.waitForClickable(dateOfBirthIssuedTextField).click();
        customWaits.waitForClickable(dateOfBirthIssuedTextField).sendKeys(date);
        return this;
    }

    public CalculationOfCargoInsurancePage sendDateIssuedDocument(String date) {
        customWaits.waitForClickable(dateIssuedDocumentTextField).click();
        customWaits.waitForClickable(dateIssuedDocumentTextField).sendKeys(date);
        return this;
    }

    public CalculationOfCargoInsurancePage choosingADocumentType(CommercialRealEstateCalculationPage.DocumentType type) {
        customWaits.waitForClickable(documentTypeDropDownList).click();
        WebElement documentTypeWebElement = customWaits.waitForClickable(By.xpath("//*[text()='" + type.getType() + "']"));
        documentTypeWebElement.click();
        return this;
    }

    public CalculationOfCargoInsurancePage choosingStartDateDocument(String date) {
        customWaits.waitForClickable(startDateDocumentTextField).click();
        customWaits.waitForClickable(startDateDocumentTextField).sendKeys(date);
        return this;
    }

    public CalculationOfCargoInsurancePage choosingEndDateDocument(String date) {
        customWaits.waitForClickable(endDateDocumentTextField).click();
        customWaits.waitForClickable(endDateDocumentTextField).sendKeys(date);
        return this;
    }

    public CalculationOfCargoInsurancePage sendCountry(String country) {
        customWaits.waitForClickable(countryTextField).sendKeys(country);
        return this;
    }

    public CalculationOfCargoInsurancePage sendInsuranceStartDate(String date) {
        customWaits.waitForClickable(insuranceStartDateTextField).click();
        customWaits.waitForClickable(insuranceStartDateTextField).sendKeys(date);
        return this;
    }

    public CalculationOfCargoInsurancePage sendInsuranceEndDate(String date) {
        customWaits.waitForClickable(insuranceEndDateTextField).click();
        customWaits.waitForClickable(insuranceEndDateTextField).sendKeys(date);
        return this;
    }

    public CalculationOfCargoInsurancePage sendAgreementCheckbox() {
        customWaits.waitForClickable(agreementCheckbox).click();
        return this;
    }

    public CalculationOfCargoInsurancePage clickSendButton() {
        customWaits.waitForClickable(sendButton).click();
        return this;
    }
}
