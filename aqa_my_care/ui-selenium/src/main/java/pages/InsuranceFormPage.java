package pages;

import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ActionsUtil;
import utils.DatesForTests;
import waits.WaitsUtils;

import java.util.ArrayList;
import java.util.List;

@Getter
public class InsuranceFormPage extends BasePage {

    DatesForTests dates = new DatesForTests();
    ActionsUtil action = new ActionsUtil(driver);

    @FindBy(xpath = "//ul[@role='listbox']//li")
    private List<WebElement> downList;

    @FindBy(xpath = "//input[@name='insuranceCity']/preceding-sibling::div")
    private WebElement locationField;

    @FindBy(xpath = "//input[@name='insuranceType']/preceding-sibling::div")
    private WebElement objectTypeField;

    @FindBy(xpath = "//input[@name='insuranceSquare']")
    private WebElement roomAreaField;

    @FindBy(xpath = "//input[@value='Базовый']")
    private WebElement basicRiskType;

    @FindBy(xpath = "//input[@value='Полный']")
    private WebElement fullRiskType;

    @FindBy(xpath = "//input[@value='Максимальный']")
    private WebElement maximumRiskType;

    @FindBy(xpath = "//input[@name='insuranceSum']")
    private WebElement sumInsured;

    @FindBy(xpath = "//input[@value='1']")
    private WebElement paymentPerMonth;

    @FindBy(xpath = "//input[@value='3']")
    private WebElement paymentInThreeMonths;

    @FindBy(xpath = "//input[@value='6']")
    private WebElement paymentInSixMonths;

    @FindBy(xpath = "//input[@value='12']")
    private WebElement paymentInTwelveMonths;

    @FindBy(xpath = "//button[text()='Оформить заявку']")
    private WebElement checkoutButton;

    @FindBy(xpath = "//form//span/span/*[not(self::span)]")
    private List<WebElement> iconSteps;

    @FindBy(xpath = "//section//p")
    private List<WebElement> inputErrorsForFirstStep;

    // Точный расчёт
    @FindBy(xpath = "//p[contains(text(),'Точный расчет')]/span")
    private WebElement exactCalculation;

    // Радио-кнопки "Периодичность оплаты"
    @FindBy(xpath = "//input[@name ='paymentFrequency']")
    List<WebElement> frequencies;

    // Радио-кнопки "Тип риска"
    @FindBy(xpath = "//input[@name ='typeRisk']")
    List<WebElement> risks;

    //--------Вторая часть формы-------

    // Данные представителя компании
    @FindBy(xpath = "//input[@name='firstName']")
    private WebElement fieldFirstName;

    @FindBy(xpath = "//input[@name='lastName']")
    private WebElement fieldLastName;

    @FindBy(xpath = "//input[@name='middle']")
    private WebElement fieldMiddleName;

    @FindBy(xpath = "//input[@name='jobTitle']")
    private WebElement fieldPosition;

    @FindBy(xpath = "//input[@name='dateOfBirth']")
    private WebElement birthdayField;

    // Паспортные данные представителя компании
    @FindBy(xpath = "//input[@name='seriesPassport']")
    private WebElement seriesPassportField;

    @FindBy(xpath = "//input[@name='numberPassport']")
    private WebElement numberPassportField;

    @FindBy(xpath = "//input[@name='nameFacilityIssued']")
    private WebElement nameFacilityIssuedField;

    @FindBy(xpath = "//input[@name='dateOfBirthIssued']")
    private WebElement dateOfBirthIssuedField;

    @FindBy(xpath = "//input[@name='dateIssuedDocument']")
    private WebElement dateIssuedDocumentField;

    // Докумет основания
    @FindBy(xpath = "//input[@name='typeDocument']/preceding-sibling::div")
    private WebElement typeDocumentField;

    @FindBy(xpath = "//input[@name='numberDocument']")
    private WebElement numberDocumentField;

    @FindBy(xpath = "//input[@name='startDateDocument']")
    private WebElement startDateDocumentField;

    @FindBy(xpath = "//input[@name='endDateDocument']")
    private WebElement endDateDocumentField;

    // Данные компании
    @FindBy(xpath = "//input[@name='fullNameCompany']")
    private WebElement fullNameCompanyField;

    @FindBy(xpath = "//input[@name='shortNameCompany']")
    private WebElement shortNameCompanyField;

    @FindBy(xpath = "//input[@name='inn']")
    private WebElement innField;

    @FindBy(xpath = "//input[@name='ogrn']")
    private WebElement ogrField;

    @FindBy(xpath = "//input[@name='kpp']")
    private WebElement kppField;

    // Юридический адрес компании
    @FindBy(xpath = "//input[@name='region']")
    private WebElement regionField;

    @FindBy(xpath = "//input[@name='city']")
    private WebElement cityField;

    @FindBy(xpath = "//input[@name='district']")
    private WebElement districtField;

    @FindBy(xpath = "//input[@name='street']")
    private WebElement streetField;

    @FindBy(xpath = "//input[@name='houseNumber']")
    private WebElement houseNumberField;

    @FindBy(xpath = "//input[@name='buildNumber']")
    private WebElement buildNumberField;

    @FindBy(xpath = "//input[@name='apartNumber']")
    private WebElement apartNumberField;

    // Контактные данные
    @FindBy(xpath = "//input[@name='email']")
    private WebElement emailField;

    @FindBy(xpath = "//input[@name='phoneNumber']")
    private WebElement phoneNumberField;

    // Срок страхования
    @FindBy(xpath = "//*[@id=':r1b:']")
    private WebElement insuranceStartDateField;

    @FindBy(xpath = "//*[@id=':r1d:']")
    private WebElement insuranceEndDateField;

    @FindBy(xpath = "//input[@type='checkbox']")
    private WebElement checkBox;

    @FindBy(xpath = "//button[@type='submit' and text()='Отправить']")
    private WebElement sendButton;

    public InsuranceFormPage() {
        PageFactory.initElements(driver, this);
        open("http://172.17.1.36/corporate-insurance/construction-installation-work/form");
    }

    @Step("Заполнение формы валидными данными")
    public void setValidDataForm() {
        setValidDataForFirstStep("Москва", "200", "1500000.00", "Базовый", "раз в 12 месяцев");
        fillRepresentativeData("Иван", "Иванов", "Иванович", "Менеджер", "20.04.1985");
        fillRepresentativePassportData("1234", "123456", "ГУ МВД по г Москва", dates.getNextWeekDate(), "15.10.2025");
        fillSupportingDocumentData("АК", dates.getCurrentDate(), dates.getNextWeekDate());
        fillCompanyData("ООО Вектор", "Вект", "012345678900", "0123456789123", "123456789");
        fillLegalAddressData("Московская область", "Москва", "Московский", "Солнечная", "23", "3", "146");
        fillContactData("ivanov@mail.ru", "8942365478");
        fillInsurancePeriodData(dates.getCurrentDate(), dates.getNextWeekDate());
    }

    @Step("Заполнение этапа рачета валидными данными")
    public void setValidDataForFirstStep(String locationValue, String roomAreaValue, String sumInsuredValue, String riskValue, String frequencyValue) {
        chooseElementFromList(locationField, downList, locationValue);
        action.setValue(roomAreaField, roomAreaValue);
        setObjectTypeField();
        setRiskTypeField(riskValue);
        action.setValue(sumInsured, sumInsuredValue);
        setFrequencyTypeField(frequencyValue);
    }

    @Step(value = "Просмотр выполнения первого этапа")
    public String getIconStepOne() {
        return iconSteps.getFirst().getAttribute("data-testid");
    }

    @Step(value = "Просмотр значения в поле 'Страховая сумма объекта'")
    public String getValueSumInsured() {
        return sumInsured.getAttribute("value");
    }

    @Step(value = "Просмотр значения в поле 'Площадь помещения'")
    public String getRoomAreaField() {
        return roomAreaField.getAttribute("value");
    }

    @Step(value = "Просмотр наличия ошибки в поле 'Страховая сумма объекта'")
    public String checkErrorInSumInsuredField() {
        return inputErrorsForFirstStep.get(3).getText();
    }

    @Step(value = "Просмотр наличия ошибки в поле 'Площадь помещения'")
    public String checkErrorInRoomAreaField() {
        return inputErrorsForFirstStep.get(1).getText();
    }

    @Step("Заполнение данных представителя компании")
    public void fillRepresentativeData(String FirstName, String LastName, String MiddleName, String Position, String birthday) {
        fieldFirstName.sendKeys(FirstName);
        fieldLastName.sendKeys(LastName);
        fieldMiddleName.sendKeys(MiddleName);
        fieldPosition.sendKeys(Position);
        action.setValue(birthdayField, birthday);
    }

    @Step("Заполнение паспортных данных представителя компании")
    public void fillRepresentativePassportData(String seriesPassport, String numberPassport, String nameFacilityIssued, String dateOfBirthIssued, String dateIssuedDocument) {
        seriesPassportField.sendKeys(seriesPassport);
        numberPassportField.sendKeys(numberPassport);
        nameFacilityIssuedField.sendKeys(nameFacilityIssued);
        action.setValue(dateOfBirthIssuedField, dateOfBirthIssued);
        action.setValue(dateIssuedDocumentField, dateIssuedDocument);
    }

    @Step("Заполнение документа-основания")
    public void fillSupportingDocumentData(String numberDocument, String startDateDocument, String endDateDocument) {
        numberDocumentField.sendKeys(numberDocument);
        action.setValue(startDateDocumentField, startDateDocument);
        action.setValue(endDateDocumentField, endDateDocument);
        setTypeDocumentField();
    }

    @Step("Заполнение данных компании")
    public void fillCompanyData(String fullNameCompany, String shortNameCompany, String innValue, String ogrValue, String kppValue) {
        fullNameCompanyField.sendKeys(fullNameCompany);
        shortNameCompanyField.sendKeys(shortNameCompany);
        innField.sendKeys(innValue);
        ogrField.sendKeys(ogrValue);
        kppField.sendKeys(kppValue);
    }

    @Step("Заполнение юридического адреса компании")
    public void fillLegalAddressData(String region, String city, String district, String street, String houseNumber, String buildNumber, String apartNumber) {
        regionField.sendKeys(region);
        cityField.sendKeys(city);
        districtField.sendKeys(district);
        streetField.sendKeys(street);
        houseNumberField.sendKeys(houseNumber);
        buildNumberField.sendKeys(buildNumber);
        apartNumberField.sendKeys(apartNumber);
    }

    @Step("Заполнение контактных данных")
    public void fillContactData(String email, String phoneNumber) {
        emailField.sendKeys(email);
        action.altSetValue(phoneNumberField, phoneNumber);
    }

    @Step("Заполнение срока страхования на 2 шаге")
    public void fillInsurancePeriodData(String insuranceStartDate, String insuranceEndDate) {
        action.setValue(insuranceStartDateField, insuranceStartDate);
        action.setValue(insuranceEndDateField, insuranceEndDate);
        clickCheckBox();
        clickSendButton();
    }

    @Step("Выбор типа документа - Устав")
    public void setTypeDocumentField() {
        typeDocumentField.click();
        WaitsUtils.waitElementsIsClickable(typeDocumentField);
        downList.stream().filter(x -> x.getText().equals("устав")).toList().getFirst().click();
    }

    @Step("Выбор типа объекта - Стройплощадки")
    public void setObjectTypeField() {
        objectTypeField.click();
        WaitsUtils.waitElementsIsClickable(objectTypeField);
        downList.stream().filter(x -> x.getText().equals("Стройплощадки")).toList().getFirst().click();
    }

    @Step("Выбор типа риска")
    public void setRiskTypeField(String typeRisk) {
        switch (typeRisk) {
            case "Базовый" -> risks.getFirst().click();
            case "Полный" -> risks.get(1).click();
            case "Максимальный" -> risks.get(2).click();
        }
    }

    @Step("Выбор периодичности оплаты")
    public void setFrequencyTypeField(String typeFrequency) {
        switch (typeFrequency) {
            case "раз в месяц" -> frequencies.getFirst().click();
            case "раз в 3 месяца" -> frequencies.get(1).click();
            case "раз в 6 месяцев" -> frequencies.get(2).click();
            case "раз в 12 месяцев" -> frequencies.get(3).click();
        }
    }

    @Step("Выбор местонахождения")
    public void chooseElementFromList(WebElement locationField, List<WebElement> elements, String element) {
        locationField.click();
        WaitsUtils.waitElementsIsClickable(locationField);
        elements.stream().filter(x -> x.getText().equals(element)).toList().getFirst().click();
    }

    @Step("Клик по кнопке - Оформить заявку")
    public void clickCheckoutButton() {
        checkoutButton.click();
    }

    @Step("Клик по чекбоксу")
    public void clickCheckBox() {
        checkBox.click();
    }

    @Step("Клик по кнопке - Отправить")
    public void clickSendButton() {
        sendButton.click();
    }

    public List<WebElement> getAllEmptyFieldErrorsFirstStep() {
        List<WebElement> emptyFieldErrors = new ArrayList<>();
        emptyFieldErrors.add(inputErrorsForFirstStep.getFirst());
        emptyFieldErrors.add(inputErrorsForFirstStep.get(1));
        emptyFieldErrors.add(inputErrorsForFirstStep.get(2));
        emptyFieldErrors.add(inputErrorsForFirstStep.get(3));
        return emptyFieldErrors;
    }
}