package pages;

import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ActionsUtil;
import utils.DatesForTests;
import waits.WaitsUtils;
import java.time.Duration;
import java.util.List;
@Deprecated
@Getter
public class CommercialBuildingInsurancePage extends BasePage {

    ActionsUtil actions = new ActionsUtil(driver);
    DatesForTests dates = new DatesForTests();

    public CommercialBuildingInsurancePage() {
        PageFactory.initElements(driver, this);
        open("http://172.17.1.36/corporate-insurance/commercial/form");
    }


    /*------------------------------Элементы поля "Расчёт"-----------------------*/

    //Поле "Местонахождение"
    @FindBy(xpath = "(//div[@id='demo-simple-select'])[1]")
    private WebElement locationField;

    //Листы элементов всех выпадающих списков
    @FindBy(xpath = "//ul[@role='listbox']//li")
    private List<WebElement> dropdownOptions;

    //Поле "Площадь помещения"
    @FindBy(xpath = "//input[@name='insuranceSquare']")
    private WebElement buildingsSquareField;

    //Поле "Тип коммерческой недвижимости"
    @FindBy(xpath = "(//div[@id='demo-simple-select'])[2]")
    private WebElement commercialPropertyTypeField;

    //Чек-бокс "Затопление"
    @FindBy(xpath = "//input[@name='typeRisk.water']")
    private WebElement floodingCheckbox;

    //Чек-бокс "Пожар"
    @FindBy(xpath = "//input[@name='typeRisk.fire']")
    private WebElement fireCheckbox;

    //Чек бокс "Движимое имущество"
    @FindBy(xpath = "//input[@name='moveAbleTransport.moveAble']")
    private WebElement movablePropertyField;

    //Поле "Страховая сумма для движимого имущества"
    @FindBy(xpath = "//input[@name='moveAbleTransport.insuranceSumMoveable']")
    private WebElement sumMovablePropertyField;

    //Периодичность страхования
    @FindBy(xpath = "//input[@name='paymentFrequency']")
    private List<WebElement> paymentFrequencyRadios;

    // Локатор для суммы страхования
    @FindBy(xpath = "//span[@class = 'MuiTypography-root MuiTypography-subtitle1 css-ujzeow']")
    private WebElement insuranceSumElement;

    //Кнопка оформления
    @FindBy(xpath = "//button[contains(text(), 'Оформить заявку')]")
    private WebElement sendApplicationButton;

    /*--------------------------------------Ошибки под полями на этапе "Расчёт"-------------------------------------------*/

    @FindBy(xpath = "//fieldset[1]/div[1]/div[1]/p")
    private WebElement emptyLocationFieldError;

    @FindBy(xpath = "//fieldset[1]/div[1]/div[2]/p")
    private WebElement buildingsSquareError;

    @FindBy(xpath = "//p[@id = ':re:-helper-text']")
    private WebElement commercialPropertyTypeError;

    @FindBy(xpath = "//fieldset[2]/div/div/div[2]/p")
    private WebElement emptyCheckboxesError;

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

    //Поле "серия паспорта"
    @FindBy(xpath = "//input[@name = 'seriesPassport']")
    private WebElement passportSeriesField;

    //Поле "номер паспорта"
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
    private List<WebElement> documentTypes;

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
    private WebElement innField;

    //Поле "ОГРН"
    @FindBy(xpath = "//input[@name = 'ogrn']")
    private WebElement ogrnField;

    //Поле "КПП"
    @FindBy(xpath = "//input[@name = 'kpp']")
    private WebElement kppField;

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

    /*----------------------Методы заполнения полей оформления-------------------------------------------------*/

    @Step(value = "Заполнение поля \"Площадь помещения\"")
    public void setBuildingsSquare(String buildingsSquare) {
        actions.setValue(buildingsSquareField, buildingsSquare);
    }

    @Step(value = "Заполнение поля \"Тип коммерческой недвижимости\"")
    public void setCommercialPropertyType(String propertyType) {
        WaitsUtils.waitElementsIsClickable(commercialPropertyTypeField).click();  // Открытие выпадающего списка
        WaitsUtils.waitElementsAreVisible(dropdownOptions).stream()
                .filter(option -> option.getText().equals(propertyType))
                .findFirst()
                .ifPresent(WebElement::click);
    }

    @Step(value = "Заполнение поля \"Местонахождение\"")
    public void selectLocationField(String location) {
        WaitsUtils.waitElementsIsClickable(locationField).click();  // Открытие выпадающего списка
        WaitsUtils.waitElementsAreVisible(dropdownOptions).stream()
                .filter(option -> option.getText().equals(location))
                .findFirst()
                .ifPresent(WebElement::click);
    }

    @Step(value = "Установка Флага \"Затопление\"")
    public void setFloodingCheckbox(boolean isFlooding) {
        actions.setCheckbox(floodingCheckbox, isFlooding);
    }

    @Step(value = "Установка Флага \"Пожар\"")
    public void setFireCheckbox(boolean isFire) {
        actions.setCheckbox(fireCheckbox, isFire);
    }

    @Step(value = "Установка флага \"Движимое имущество\"")
    public void setMovablePropertyField(boolean isMovableProperty) {
        actions.setCheckbox(movablePropertyField, isMovableProperty);
    }


    @Step(value = "Заполнение поля \"Страховая сумма для движимого имущества\"")
    public void setSumMovablePropertyField(String sumMovableProperty) {
        actions.setValue(sumMovablePropertyField, sumMovableProperty);
    }

    @Step(value = "Выбор частоты платежей")
    public void selectPaymentFrequency(String frequency) {
        WebElement label = driver.findElement(By.xpath("//label[span[contains(text(), '" + frequency + "')]]"));
        label.click();
    }

    @Step("Получение отображаемой суммы страхования в строковом формате")
    public String getDisplayedInsuranceSumString() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(driver -> {
            String text = insuranceSumElement.getText();
            return text != null && !text.trim().isEmpty() && text.contains("₽");
        });

        return insuranceSumElement.getText().trim();
    }

    @Step(value = "Нажатие кнопки \"Оформить заявку\"")
    public void clickCheckoutButton() {
        sendApplicationButton.click();
    }

    @Step("Заполнение всех данных на странице \"Коммерческая недвижимость\"")
    public void setInsuranceData(
            String buildingSquare,
            String propertyType,
            String location,
            boolean floodingRisk,
            boolean fireRisk,
            boolean movableProperty,
            String movablePropertySum,
            String paymentFrequency
    ) {
        // Устанавливаем площадь здания
        setBuildingsSquare(buildingSquare);
        // Устанавливаем тип коммерческой недвижимости
        setCommercialPropertyType(propertyType);
        // Выбираем местоположение
        selectLocationField(location);
        // Устанавливаем флаг "Затопление"
        setFloodingCheckbox(floodingRisk);
        // Устанавливаем флаг "Пожар"
        setFireCheckbox(fireRisk);
        // Устанавливаем флаг "Движимое имущество"
        setMovablePropertyField(movableProperty);
        // Устанавливаем сумму страхования для движимого имущества, если опция выбрана
        if (movableProperty) {
            setSumMovablePropertyField(movablePropertySum);
        }
        // Устанавливаем периодичность платежей
        selectPaymentFrequency(paymentFrequency);
    }

}
