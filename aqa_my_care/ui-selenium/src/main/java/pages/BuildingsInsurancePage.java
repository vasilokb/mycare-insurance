package pages;
import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ActionsUtil;
import utils.DatesForTests;

import java.util.List;

@Getter
public class BuildingsInsurancePage extends BasePage {
    ActionsUtil actions = new ActionsUtil(driver);
    DatesForTests dates = new DatesForTests();

    public BuildingsInsurancePage() {
        PageFactory.initElements(driver, this); //инициализируем данный класс
        open("http://172.17.1.83/corporate-insurance/building/form");
    }

/*----------------------------------------Элементы поля "Расчёт"------------------------------------------------------*/

    //Поле "Местонахождение"
    @FindBy(xpath = "//div[@id='demo-simple-select']")
    private WebElement locationField;

    //Листы элементов всех выпадающих списков
    @FindBy(xpath = "//ul//li")
    private List <WebElement> elements;

    //Поле "Год постройки"
    @FindBy(xpath = "//input[@name='yearOfConstruction']")
    private WebElement yearOfConstruction;

    //Календарь в поле "Год постройки"
    @FindBy(css = "button > svg[data-testid = CalendarIcon]")
    private WebElement calendarIcon;


    //Поле "Площадь здания"
    @FindBy(xpath = "//input[@name='buildingsSquare']")
    WebElement buildingsSquare;

    //Чек-бокс "Затопление"
    @FindBy(xpath = "//input[@name='typeRisk.water']")
    WebElement floodingCheckbox;

    //Чек-бокс "Пожар"
    @FindBy(xpath = "//input[@name='typeRisk.fire']")
    WebElement fireCheckbox;

    //Периодичность оплаты:
    //Раз в месяц
    @FindBy(xpath = "//input[@value = 1]")
    private WebElement oncePerMonth;

    //Раз в 3 месяца
    @FindBy(xpath = "//input[@value = 3]")
    private WebElement oncePerThreeMonths;

    //Раз в 6 месяцев
    @FindBy(xpath = "//input[@value = 6]")
    private WebElement oncePerSixMonths;

    //Раз в 12 месяцев
    @FindBy(xpath = "//input[@value = 12]")
    private WebElement oncePerTwelveMonths;

    //Радио-кнопки "Периодичность оплаты"
    @FindBy(xpath = "//input[@name ='paymentFrequency']")
    List <WebElement> frequencies;


    //Кнопка оформления
    @FindBy(xpath = "//button[contains(text(), 'Оформить заявку')]")
    private WebElement sendApplicationButton;


/*--------------------------------------Ошибки под полями на этапе "Расчёт"-------------------------------------------*/

    @FindBy(xpath = "//fieldset[1]/div[1]/div[1]/p")
    private WebElement emptyLocationFieldError;

    @FindBy(xpath = "//fieldset[1]/div[1]/div[2]/p")
    private WebElement wrongYearError;

    @FindBy(xpath = "//p[starts-with(@id, ':r') and contains(@id, '-helper-text')]")
    private WebElement wrongBuildingSquareError;

    @FindBy(xpath = "//fieldset[2]/div/div/div[2]/p")
    private WebElement emptyCheckboxesError;

/*--------------------------------------Элементы панели быстрого расчёта----------------------------------------------*/

    //Город страхования
    @FindBy(xpath = "//div[text()='Город страхования:']//div")
    private WebElement chosenCity;

    //Год постройки
    @FindBy(xpath = "//div[text()='Год постройки:']//div")
    private WebElement chosenYear;

    //Площадь здания
    @FindBy(xpath = "//div[text()='Площадь здания:']//div")
    private WebElement chosenSquare;

    //Страховые риски
    @FindBy(xpath = "//div[text()='Страховые риски:']//div")
    private WebElement chosenRisks;

    //Точный расчёт
    @FindBy(xpath = "//span[text() = '₽']")
    private WebElement exactCalculation;

/*============================================Элементы поля "Оформление"==============================================*/

/*--------------------------------------------Неизменяемые поля-------------------------------------------------------*/

    //Поле "имя"
    @FindBy(xpath = "//input[@name = 'firstName']")
    private WebElement firstNameField;

    //Поле "фамилия"
    @FindBy(xpath = "//input[@name = 'lastName']")
    private WebElement lastNameField;

    //Поле "отчество"
    @FindBy(xpath = "//input[@name = 'middle']")
    private WebElement secondNameField;

    //Поле "дата рождения"
    @FindBy(xpath = "//input[@name = 'dateOfBirth']")
    private WebElement dateOfBirthField;

    //Поле "должность"
    @FindBy(xpath = "//input[@name = 'jobTitle']")
    private WebElement jobTitleField;

    //Поле "серия пасспорта"
    @FindBy(xpath = "//input[@name = 'seriesPassport']")
    private WebElement passportSeriesField;

    //Поле "номер пасспорта"
    @FindBy(xpath = "//input[@name = 'numberPassport']")
    private WebElement passportNumberField;

    //Поле "кем выдан"
    @FindBy(xpath = "//input[@name = 'nameFacilityIssued']")
    private WebElement issuedByField;

    //Поле "дата выдачи"
    @FindBy(xpath = "//input[@name = 'dateOfBirthIssued']")
    private WebElement dateOfIssueField;

    //Поле "действителен до"
    @FindBy(xpath = "//input[@name = 'dateIssuedDocument']")
    private WebElement issuedUntilField;

    //Поле "тип документа"
    @FindBy(xpath = "//div[@id = 'demo-simple-select']")
    private WebElement documentTypeField;

    //Типы документов для выбора в поле "тип документа"
    @FindBy(xpath = "//ul//li")
    private List <WebElement> documentTypes;

    //Поле "номер документа"
    @FindBy(xpath = "//input[@name = 'numberDocument']")
    private WebElement documentNumberField;

    //Поле "дата начала действия"
    @FindBy(xpath = "//input[@name = 'startDateDocument']")
    private WebElement startDocumentDateField;

    //Поле "дата окончания действия"
    @FindBy(xpath = "//input[@name = 'endDateDocument']")
    private WebElement endDocumentDateField;

    //Поле "дата полное наименование"
    @FindBy(xpath = "//input[@name = 'fullNameCompany']")
    private WebElement fullNameCompanyField;

    //Поле "дата сокращённое наименование"
    @FindBy(xpath = "//input[@name = 'shortNameCompany']")
    private WebElement shortNameCompanyField;

    //Поле "ИНН"
    @FindBy(xpath = "//input[@name = 'inn']")
    private WebElement INNField;

    //Поле "ОГРН"
    @FindBy(xpath = "//input[@name = 'ogrn']")
    private WebElement OGRNField;

    //Поле "КПП"
    @FindBy(xpath = "//input[@name = 'kpp']")
    private WebElement KPPField;

    //Поле "Страна"
    @FindBy(xpath = "//input[@name = 'country']")
    private WebElement countryField;

    //Поле "Регион"
    @FindBy(xpath = "//input[@name = 'region']")
    private WebElement regionField;

    //Поле "Город"
    @FindBy(xpath = "//input[@name = 'city']")
    private WebElement cityField;

    //Поле "Район"
    @FindBy(xpath = "//input[@name = 'district']")
    private WebElement districtField;

    //Поле "Улица"
    @FindBy(xpath = "//input[@name = 'street']")
    private WebElement streetField;

    //Поле "Дом"
    @FindBy(xpath = "//input[@name = 'houseNumber']")
    private WebElement houseField;

    //Поле "Корпус"
    @FindBy(xpath = "//input[@name = 'buildNumber']")
    private WebElement buildField;

    //Поле "Квартира"
    @FindBy(xpath = "//input[@name = 'apartNumber']")
    private WebElement apartField;

    //Поле "Email"
    @FindBy(xpath = "//input[@name = 'email']")
    private WebElement emailField;

    //Поле "Номер телефона"
    @FindBy(xpath = "//input[@name = 'phoneNumber']")
    private WebElement phoneNumberField;

    //Кнопка "Отправить"
    @FindBy(xpath = "//button[contains(text(),'Отправить')]")
    private WebElement sendButton;

/*------------------------------------------Изменяемые поля-----------------------------------------------------------*/

    //Поле "Дата начала"
    @FindBy(xpath = "//input[@name = 'insurancePeriod.insuranceStartDate']")
    private WebElement insuranceStartDateField;

    //Поле "Дата окончания"
    @FindBy(xpath = "//input[@name = 'insurancePeriod.insuranceEndDate']")
    private WebElement insuranceEndDateField;

    //Чек-бокс согласия на обработку персональных данных
    @FindBy(xpath = "//input[@name = 'agreement']")
    private WebElement agreementCheckbox;

/*-----------------------------------Ошибки под полями на этапе "Оформление"-----------------------------------------*/

    @FindBy(xpath = "//fieldset[7]/div/div[1]/p")
    private WebElement startDateFieldError;

    @FindBy(xpath = "//fieldset[7]/div/div[2]/p")
    private WebElement endDateFieldError;

    //Ошибка под чек-боксом
    @FindBy(xpath = "//*[@id=\"personal\"]/div/p")
    private WebElement checkBoxError;

    //Заголовок в модальном окне об успешной отправке заявки
    @FindBy(xpath = "//h2[@id='transition-modal-title']")
    private WebElement successfulSending;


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

    @Step(value = "Заполнение поля \"Год постройки\"")
    public void setYearOfConstruction(String square){
        actions.altSetValue(yearOfConstruction, square);
    }


    @Step(value = "Заполнение поля \"Площадь здания\"")
    public void setBuildingsSquare(String square){
        actions.setValue(buildingsSquare, square);
    }

    @Step(value = "Заполнение поля \"Дата начала страхования\"")
    public void setInsuranceStartDate(String startDate){
        actions.setValue(insuranceStartDateField, startDate);
    }

    @Step(value = "Заполнение поля \"Дата окончания страхования\"")
    public void setInsuranceEndDate(String endDate){
        actions.setValue(insuranceEndDateField, endDate);
    }


    public void setFirstValidData() {
        chooseElementFromList(locationField, elements, "Челябинск");
        actions.altSetValue(yearOfConstruction, "2024");
        actions.setValue(buildingsSquare, "99999");
        checkCheckbox(fireCheckbox);
        checkCheckbox(floodingCheckbox);
        oncePerMonth.click();

    }

    public void setCalculatorValidData() {
        chooseElementFromList(locationField, elements, "Москва");
        actions.altSetValue(yearOfConstruction, "1930");
        actions.setValue(buildingsSquare, "100");
        checkCheckbox(floodingCheckbox);
        oncePerTwelveMonths.click();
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
        actions.setValue(issuedUntilField, "05102020");
        chooseElementFromList(getDocumentTypeField(), getDocumentTypes(), "доверенность");
        actions.setValue(documentNumberField, "АБВГ");
        actions.setValue(startDocumentDateField, "01092000");
        actions.setValue(endDocumentDateField, "01092006");
        actions.setValue(fullNameCompanyField, "КрошкаКартошка");
        actions.setValue(shortNameCompanyField, "КК");
        actions.setValue(INNField, "0911");
        actions.setValue(OGRNField, "0307");
        actions.setValue(KPPField, "1703");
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
