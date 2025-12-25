package pages;
import io.qameta.allure.Step;
import lombok.Getter;
import org.joda.time.LocalDate;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ActionsUtil;
import utils.DatesForTests;

import java.util.List;
import java.util.stream.Stream;

@Getter
public class CargoInsurancePage extends BasePage {

    ActionsUtil actions = new ActionsUtil(driver);
    DatesForTests dates = new DatesForTests();
    LocalDate currentDate = LocalDate.now();

    public CargoInsurancePage() {
        PageFactory.initElements(driver, this);
        open("http://172.17.1.36/corporate-insurance/insurance-cargo/form");
    }

    /*--------------------------------------------------Расчёт------------------------------------------------------------*/

    // Радио-кнопки "Периодичность грузоперевозок"
    @FindBy(xpath = "//input[@name ='typePeriod']")
    List <WebElement> periods;

    // Стоимость груза
    @FindBy(xpath = "//input[@name ='cargoCost']")
    private WebElement cargoCostField;

    // Тип груза
    @FindBy(xpath = "//div[@tabindex ='0' and @aria-controls=':r5:']")
    private WebElement cargoTypeField;

    // Регион доставки
    @FindBy(xpath = "//div[@tabindex ='0' and @aria-controls=':r6:']")
    private WebElement deliveryRegionField;

    // Тип транспорта
    @FindBy(xpath = "//div[@tabindex ='0' and @aria-controls=':r7:']")
    private WebElement transportTypeField;

    // Элементы всех выпадающих списков
    @FindBy(xpath = "//ul//li")
    List<WebElement> lists;

    // Радио-кнопки "Периодичность оплаты"
    @FindBy(xpath = "//input[@name ='paymentFrequency']")
    List <WebElement> frequencies;

    // Кнопка оформления
    @FindBy(xpath = "//button[contains(text(), 'Оформить заявку')]")
    private WebElement sendApplicationButton;

    /*-----------------------------------Сообщения об ошибке------------------------------------------*/

    // Ошибка под полем "Стоимость груза"
    @FindBy(xpath = "//p[@id=':r4:-helper-text']")
    private WebElement cargoCostFieldError;

    // Ошибка под полем "Тип груза"
    @FindBy(xpath = "//fieldset[1]/div[2]/div[2]/p")
    private WebElement cargoTypeEmptyError;

    // Ошибка под полем "Регион доставки"
    @FindBy(xpath = "//fieldset[1]/div[3]/div[1]/p")
    private WebElement cargoDeliveryRegionEmptyError;

    // Ошибка под полем "Тип доставки"
    @FindBy(xpath = "//fieldset[1]/div[3]/div[2]/p")
    private WebElement transportTypeEmptyError;

    /*-----------------------------------Элементы панели быстрого расчёта------------------------------------------*/

    // Выбранная периодичность грузоперевозки
    @FindBy(xpath = "//p[text()='Периодичность грузоперевозок: ']/span")
    private WebElement chosenPeriod;

    // Выбранная стоимость груза
    @FindBy(xpath = "//p[text()='Стоимость груза: ']/span")
    private WebElement chosenCost;

    // Выбранный тип груза
    @FindBy(xpath = "//p[text()='Тип груза: ']/span")
    private WebElement chosenCargoType;

    // Выбранный регион доставки
    @FindBy(xpath = "//p[text()='Регион доставки: ']/span")
    private WebElement chosenRegion;

    // Выбранный тип транспорта(доставки)
    @FindBy(xpath = "//p[text()='Тип транспорта: ']/span")
    private WebElement chosenTransport;

    // Точный расчёт
    @FindBy(xpath = "//p[contains(text(),'Точный расчет')]/span")
    private WebElement exactCalculation;

    /*=========================================Элементы этапа "Оформление"================================================*/

    // Неизменяемые поля

    // Поле "имя"
    @FindBy(xpath = "//input[@name = 'firstName']")
    private WebElement firstNameField;

    // Поле "фамилия"
    @FindBy(xpath = "//input[@name = 'lastName']")
    private WebElement lastNameField;

    // Поле "отчество"
    @FindBy(xpath = "//input[@name = 'middle']")
    private WebElement secondNameField;

    // Поле "дата рождения"
    @FindBy(xpath = "//input[@name = 'dateOfBirth']")
    private WebElement dateOfBirthField;

    // Поле "должность"
    @FindBy(xpath = "//input[@name = 'jobTitle']")
    private WebElement jobTitleField;

    // Поле "серия пасспорта"
    @FindBy(xpath = "//input[@name = 'seriesPassport']")
    private WebElement passportSeriesField;

    // Поле "номер пасспорта"
    @FindBy(xpath = "//input[@name = 'numberPassport']")
    private WebElement passportNumberField;

    // Поле "кем выдан"
    @FindBy(xpath = "//input[@name = 'nameFacilityIssued']")
    private WebElement issuedByField;

    // Поле "дата выдачи"
    @FindBy(xpath = "//input[@name = 'dateOfBirthIssued']")
    private WebElement dateOfIssueField;

    // Поле "действителен до"
    @FindBy(xpath = "//input[@name = 'dateIssuedDocument']")
    private WebElement issuedUntilField;

    // Поле "Тип документа"
    @FindBy(xpath = "//*[@id='demo-simple-select']")
    private WebElement documentTypeField;

    // Список элементов поля "Тип документа"
    @FindBy(xpath = "//ul//li")
    private List <WebElement> documentTypes;

    // Поле "номер документа"
    @FindBy(xpath = "//input[@name = 'numberDocument']")
    private WebElement documentNumberField;

    // Поле "дата начала действия"
    @FindBy(xpath = "//input[@name = 'startDateDocument']")
    private WebElement startDocumentDateField;

    // Поле "дата окончания действия"
    @FindBy(xpath = "//input[@name = 'endDateDocument']")
    private WebElement endDocumentDateField;

    // Поле "полное наименование"
    @FindBy(xpath = "//input[@name = 'fullNameCompany']")
    private WebElement fullNameCompanyField;

    // Поле "сокращённое наименование"
    @FindBy(xpath = "//input[@name = 'shortNameCompany']")
    private WebElement shortNameCompanyField;

    // Поле "ИНН"
    @FindBy(xpath = "//input[@name = 'inn']")
    private WebElement INNField;

    // Поле "ОГРН"
    @FindBy(xpath = "//input[@name = 'ogrn']")
    private WebElement OGRNField;

    // Поле "КПП"
    @FindBy(xpath = "//input[@name = 'kpp']")
    private WebElement KPPField;

    // Поле "Страна"
    @FindBy(xpath = "//input[@name = 'country']")
    private WebElement countryField;

    // Поле "Регион"
    @FindBy(xpath = "//input[@name = 'region']")
    private WebElement regionField;

    // Поле "Город"
    @FindBy(xpath = "//input[@name = 'city']")
    private WebElement cityField;

    // Поле "Район"
    @FindBy(xpath = "//input[@name = 'district']")
    private WebElement districtField;

    // Поле "Улица"
    @FindBy(xpath = "//input[@name = 'street']")
    private WebElement streetField;

    // Поле "Дом"
    @FindBy(xpath = "//input[@name = 'houseNumber']")
    private WebElement houseField;

    // Поле "Корпус"
    @FindBy(xpath = "//input[@name = 'buildNumber']")
    private WebElement buildField;

    // Поле "Квартира"
    @FindBy(xpath = "//input[@name = 'apartNumber']")
    private WebElement apartField;

    // Поле "Email"
    @FindBy(xpath = "//input[@name = 'email']")
    private WebElement emailField;

    // Поле "Номер телефона"
    @FindBy(xpath = "//input[@name = 'phoneNumber']")
    private WebElement phoneNumberField;

    // Изменяемые поля

    // Поле "Дата начала"
    @FindBy(xpath = "//input[@name = 'insurancePeriod.insuranceStartDate']")
    private WebElement insuranceStartDateField;

    // Поле "Дата окончания"
    @FindBy(xpath = "//input[@name = 'insurancePeriod.insuranceEndDate']")
    private WebElement insuranceEndDateField;

    // Чек-бокс согласия на обработку персональных данных
    @FindBy(xpath = "//input[@name = 'agreement']")
    private WebElement agreementCheckbox;

    // Кнопка "Отправить"
    @FindBy(xpath = "//button[contains(text(),'Отправить')]")
    private WebElement sendButton;

    // Заголовок в модальном окне об успешной отправке заявки
    @FindBy(xpath = "//h2[@id='transition-modal-title']")
    private WebElement successfulSending;

    /*----------------------------------Ошибки на этапе оформление-------------------------------------------------*/

    // Ошибка под полем "Дата начала"
    @FindBy(xpath = "//fieldset[7]/div/div[1]/p")
    private WebElement startDateError;

    // Ошибка под полем "Дата окончания"
    @FindBy(xpath = "//fieldset[7]/div/div[2]/p")
    private WebElement endDateError;

    // Ошибка под чек-боксом
    @FindBy(xpath = "//*[@id=\"personal\"]/div/p")
    private WebElement checkBoxError;

    // Стрим веб-элементов этапа "Оформление"
    Stream <WebElement> elementProvider(){
        return Stream.of(
                firstNameField,
                lastNameField,
                secondNameField,
                dateOfBirthField,
                jobTitleField,
                passportSeriesField,
                passportNumberField,
                issuedByField,
                dateOfIssueField,
                issuedUntilField,
                documentTypeField,
                documentNumberField,
                startDocumentDateField,
                endDocumentDateField,
                fullNameCompanyField,
                shortNameCompanyField,
                INNField,
                OGRNField,
                KPPField,
                countryField,
                regionField,
                cityField,
                districtField,
                streetField,
                houseField,
                buildField,
                apartField,
                emailField,
                phoneNumberField
        );
    }

    /*--------------------------------------Методы заполнения полей--------------------------------------*/

    @Step(value = "Выбор и нажатие радиокнопки")
    public void chooseRadioButton(List <WebElement> elements, String element){
        elements.stream().filter(x -> x.getAttribute("value").equals(element)).toList().getFirst().click();
    }

    @Step(value = "Выбор элемента из выпадающего списка")
    public void chooseElementFromList(WebElement field, List <WebElement> elements, String element){
    field.click();
    elements.stream().filter(x -> x.getText().equals(element)).toList().getFirst().click();
    }

    @Step(value = "Активация чек-бокса")
    public void checkCheckbox(WebElement checkbox) {
        if (!checkbox.isSelected()) {
            checkbox.click();
        } else {
            System.out.println("Чек-бокс уже активен");
        }
    }

    @Step(value = "Деактивация чек-бокса")
    public void uncheckCheckbox(WebElement checkbox) {
        if (checkbox.isSelected()) {
            checkbox.click();
        } else {
            System.out.println("Чек-бокс уже неактивен");
        }
    }

    @Step(value = "Заполнение поля \"Стоимость груза\"")
    public void setCargoCost(String cost){
        actions.setValue(cargoCostField, cost);
    }

    @Step(value = "Заполнение всех элементов на странице \"Расчёт\" валидными данными")
    public void setValidData() {
        chooseRadioButton(periods, "Постоянная");
        actions.setValue(cargoCostField, "100000.00");
        chooseElementFromList(cargoTypeField, lists, "Скоропортящийся");
        chooseElementFromList(deliveryRegionField, lists, "Китай");
        chooseElementFromList(transportTypeField, lists, "комбинированный");
        chooseRadioButton(frequencies, "6");
    }

    @Step(value = "Заполнение всех элементов на странице \"Расчёт\" валидными данными для проверки быстрого калькулятора")
    public void setCalculatorValidData(){
        actions.setValue(cargoCostField, "100000.00");
        chooseElementFromList(cargoTypeField, lists, "Cтандартный");
        chooseElementFromList(deliveryRegionField, lists, "РФ");
        chooseElementFromList(transportTypeField, lists, "железнодорожный");
        chooseRadioButton(frequencies, "12");
    }

    @Step(value = "Заполнение поля \"Дата начала страхования\"")
    public void setInsuranceStartDate(String startDate){
        actions.setValue(insuranceStartDateField, startDate);
    }

    @Step(value = "Заполнение поля \"Дата окончания страхования\"")
    public void setInsuranceEndDate(String endDate){
        actions.setValue(insuranceEndDateField, endDate);
    }

    @Step(value = "Заполнение всех элементов на странице \"Оформление\" валидными данными")
        public void setSecondValidData() {
        actions.setValue(firstNameField, "Иван");
        actions.setValue(lastNameField, "Иванов");
        actions.setValue(secondNameField, "Иванович");
        actions.setValue(dateOfBirthField,"03071995");
        actions.setValue(jobTitleField, "Тракторист");
        actions.setValue(passportSeriesField, "1337");
        actions.setValue(passportNumberField, "113377");
        actions.setValue(issuedByField, "Отделом УФМС");
        actions.setValue(dateOfIssueField, "05102005");
        actions.setValue(issuedUntilField, dates.getNextWeekDate());
        chooseElementFromList(getDocumentTypeField(), getDocumentTypes(), "доверенность");
        actions.setValue(documentNumberField, "АБВГ");
        actions.setValue(startDocumentDateField, dates.getCurrentDate());
        actions.setValue(endDocumentDateField, currentDate.plusMonths(2).toString("dd.MM.yyyy"));
        actions.setValue(fullNameCompanyField, "КрошкаКартошка");
        actions.setValue(shortNameCompanyField, "КК");
        actions.setValue(INNField, "012345678900");
        actions.setValue(OGRNField, "0123456789123");
        actions.setValue(KPPField, "123456789");
        actions.setValue(regionField, "Ленинградская область");
        actions.setValue(cityField, "Санкт-Петербург");
        actions.setValue(districtField, "Дыбенко");
        actions.setValue(streetField, "Ленина");
        actions.setValue(houseField, "8");
        actions.setValue(buildField, "4");
        actions.setValue(apartField, "10");
        actions.setValue(emailField, "ivanov@ivan.ru");
        actions.altSetValue(phoneNumberField, "9044716888");
        actions.setValue(insuranceStartDateField, dates.getCurrentDate());
        actions.setValue(insuranceEndDateField, dates.getNextWeekDate());
        checkCheckbox(agreementCheckbox);
    }
}