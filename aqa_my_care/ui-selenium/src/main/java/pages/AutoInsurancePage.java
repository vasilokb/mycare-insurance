package pages;
import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ActionsUtil;
import utils.DatesForTests;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import waits.WaitsUtils;
import java.time.Duration;
import java.util.List;

@Getter
public class AutoInsurancePage extends BasePage {

    ActionsUtil actions = new ActionsUtil(driver);
    DatesForTests dates = new DatesForTests();

    public AutoInsurancePage() {
        PageFactory.initElements(driver, this);
        open("http://172.17.1.83/insurance/car/filling");
    }

    /*------------------Параметры страховки--------------------------*/

    //Производитель автомобиля
    @FindBy(xpath = "//input[@name = 'carMake']")
    private WebElement carMakeField;

    //Модель авто
    @FindBy(xpath = "//input[@name='carModel']")
    private WebElement carModelField;

    //Гос.Номер авто
    @FindBy(xpath = "//input[@name='carNumber']")
    private WebElement carNumberField;

    //Год выпуска
    @FindBy(xpath = "//input[@name='carBirth']")
    private WebElement productionDateField;

    //Место регистрации АВТО
    @FindBy(xpath = "//div[@role='combobox' and @aria-controls=':r8:']")
    private WebElement registrationLocationField;

    @FindBy(xpath = "//ul[@role='listbox']//li")
    private List<WebElement> dropdownOptions;

    //Vin
    @FindBy(xpath = "//input[@name='VIN']")
    private WebElement VinField;

    //Дата начала действия полиса
    @FindBy(xpath = "//input[@name='dateDeparture']")
    private WebElement dateDepartureField;

    //Дата окончания действия полиса
    @FindBy(xpath = "//input[@name='dateReturn']")
    private WebElement dateReturnField;

    //Поставлен на учет
    @FindBy(xpath = "//input[@name='registeredCar' and @type='checkbox']")
    private WebElement registeredCarCheckbox;

    //Тип автомобиля
    @FindBy(xpath = "(//div[@id='demo-simple-select'])[2]")
    private WebElement typeCarField;

    //Тип кузова автомобиля
    @FindBy(xpath = "//input[@name='typeBodyCar']")
    private WebElement typeBodyCar;

    //Мощность в л/с
    @FindBy(xpath = "//input[@name='horsePower']")
    private WebElement horsePower;

    //ПТС 1часть
    @FindBy(xpath = "//input[@name='passportCar.firstPart']")
    private WebElement firstPart;

    //ПТС 2часть
    @FindBy(xpath = "//input[@name='passportCar.secondPart']")
    private WebElement secondPart;


    //Вид страхования
    @FindBy(xpath = "//input[@name='typeInsurance']")
    private List<WebElement> typeInsurance;

    //Программа страхования
    @FindBy(xpath = "//input[@name='autoTypes']")
    private List<WebElement> insuranceProgramRadios;

    //Периодичность страхования
    @FindBy(xpath = "//input[@name='paymentFrequency']")
    private List<WebElement> paymentFrequencyRadios;

    // Локатор для суммы страхования
    @FindBy(xpath = "//span[@class = 'MuiTypography-root MuiTypography-subtitle1 css-ujzeow']")
    private WebElement insuranceSumElement;

    //Оформить заявку
    @FindBy(xpath = "//button[text()='Оформить заявку']")
    private WebElement checkoutButton;

    /*--------------------Ошибки заполнения полей расчет---------------------------*/

    //Ошибка под полем "Производитель автомобиля"
    @FindBy(xpath = "//label[contains(text(), 'Производитель автомобиля')]/ancestor::div[contains(@class, 'MuiFormControl-root')]//p[contains(@class, 'MuiFormHelperText-root')]\n")
    private WebElement carMakeFieldError;

    //Ошибка под полем "Модель автомобиля"
    @FindBy(xpath = "//p[@id=':r8:-helper-text']")
    private WebElement carModelFieldError;

    //Ошибка под полем "Гос. номер автомобиля"
    @FindBy(xpath = "//p[@id=':r9:-helper-text']")
    private WebElement carNumberFieldError;

    //Ошибка под полем "Год выпуска автомобиля"
    @FindBy(xpath = "//fieldset[1]/div[2]/div[2]/p")
    private WebElement carBirthFieldError;

    //Ошибка под полем "Место регистрации автомобиля"
    @FindBy(xpath = "//fieldset[1]/div[3]/div[1]/p")
    private WebElement registrationLocationFieldError;

    //Ошибка под полем "Vin"
    @FindBy(xpath = "//p[@id=':rd:-helper-text']")
    private WebElement VinFieldError;

    //Ошибка под полем "Дата начала действия полиса"
    @FindBy(xpath = "//fieldset[2]/div[1]/div[1]/p")
    private WebElement dateDepartureFieldError;

    //Ошибка под полем "Дата окончания действия полиса"
    @FindBy(xpath = "//fieldset[2]/div[1]/div[2]/p")
    private WebElement dateReturnFieldError;

    //Ошибка под полем "Тип автомобиля"
    @FindBy(xpath = "//fieldset[2]/div[3]/div[1]/p")
    private WebElement typeCarFieldError;

    //Ошибка под полем "Тип кузова автомобиля"
    @FindBy(xpath = "//p[@id=':rj:-helper-text']")
    private WebElement typeBodyCarError;

    //Ошибка под полем "Мощность в л/с"
    @FindBy(xpath = "//p[@id=':rk:-helper-text']")
    private WebElement horsePowerError;

    //Ошибка под полем "ПТС.1 часть"
    @FindBy(xpath = "//p[@id=':rl:-helper-text']")
    private WebElement firstPartError;

    //Ошибка под полем "ПТС.2 часть"
    @FindBy(xpath = "//p[@id=':rm:-helper-text']")
    private WebElement secondPartError;


    /*------------------------Персональные данные---------------------------------------*/

    //Имя
    @FindBy(xpath = "//input[@name='firstName']")
    private WebElement firstNameField;

    //Фамилия
    @FindBy(xpath = "//input[@name='lastName']")
    private WebElement lastNameField;

    //Отчество
    @FindBy(xpath = "//input[@name='middleName']")
    private WebElement middleNameField;

    //Дата Рождения
    @FindBy(xpath = "//input[@name='dateOfBirth']")
    private WebElement dateOfBirthField;

    //Серия
    @FindBy(xpath = "//input[@name='seriesPassport']")
    private WebElement seriesPassportField;

    //Номер
    @FindBy(xpath = "//input[@name='numberPassport']")
    private WebElement numberPassportField;

    //Кем выдан
    @FindBy(xpath = "//input[@name='nameFacilityIssued']")
    private WebElement nameFacilityIssuedField;

    //Согласие на обработку
    @FindBy(xpath = "//input[@name='agreement' and @type='checkbox']")
    private WebElement agreementCheckbox;

    //Отправить форму
    @FindBy(xpath = "//button[text()='Отправить']")
    private WebElement submitButton;

    /*--------------------Ошибки заполнения полей оформление---------------------*/

    //Ошибка под полем "Имя"
    @FindBy(xpath = "//p[@id=':rq:-helper-text']")
    private WebElement firstNameFieldError;

    //Ошибка под полем "Фамилия"
    @FindBy(xpath = "//p[@id=':rr:-helper-text']")
    private WebElement lastNameFieldError;

    //Ошибка под полем "Отчество"
    @FindBy(xpath = "//p[@id=':rs:-helper-text']")
    private WebElement middleNameFieldError;

    //Ошибка под полем "Дата рождения"
    @FindBy(xpath = "//div/fieldset[1]/div[2]/div[2]/p")
    private WebElement dateOfBirthFieldError;

    //Ошибка под полем "Серия"
    @FindBy(xpath = "//p[@id=':rv:-helper-text']")
    private WebElement seriesPassportFieldError;

    //Ошибка под полем "Номер"
    @FindBy(xpath = "//p[@id=':r10:-helper-text']")
    private WebElement numberPassportFieldError;

    //Ошибка под полем "Кем Выдан"
    @FindBy(xpath = "//p[@id=':r11:-helper-text']")
    private WebElement nameFacilityIssuedFieldError;

    /*--------------------------------------Методы заполнения полей расчет------------------------------*/

    @Step(value = "Заполнение поля \"Марка автомобиля\"")
    public void setCarMake(String carMake) {
        actions.setValue(carMakeField, carMake);
    }

    @Step(value = "Заполнение поля \"Модель автомобиля\"")
    public void setCarModel(String carModel) {
        actions.setValue(carModelField, carModel);
    }

    @Step(value = "Заполнение поля \"Гос. номер автомобиля\"")
    public void setCarNumber(String carNumber) {
        actions.setValue(carNumberField, carNumber);
    }

    @Step(value = "Заполнение поля \"Год выпуска автомобиля\"")
    public void setProductionDate(String date) {
        actions.altSetValue(productionDateField, date);
    }

    @Step(value = "Выбор места регистрации автомобиля")
    public void selectRegistrationLocation(String location) {
        WaitsUtils.waitElementsIsClickable(registrationLocationField).click();
        WaitsUtils.waitElementsAreVisible(dropdownOptions).stream()
                .filter(option -> option.getText().equals(location))
                .findFirst()
                .ifPresent(WebElement::click);
    }

    @Step(value = "Заполнение поля \"Vin автомобиля\"")
    public void setVin(String vin) {
        actions.setValue(VinField, vin);
    }

    @Step(value = "Заполнение поля \"Дата начала действия полиса\"")
    public void setDateDeparture(String date) {
        actions.setValue(dateDepartureField, date);
    }

    @Step(value = "Заполнение поля \"Дата окончания действия полиса\"")
    public void setDateReturn(String date) {
        actions.setValue(dateReturnField, date);
    }

    @Step(value = "Установка флага \"Поставлен на учет\"")
    public void setRegisteredCarCheckbox(boolean isChecked) {
        actions.setCheckbox(registeredCarCheckbox, isChecked);
    }

    @Step(value = "Заполнение поля \"Тип автомобиля\"")
    public void selectTypeCarField(String typeCar) {
        WaitsUtils.waitElementsIsClickable(typeCarField).click();
        WaitsUtils.waitElementsAreVisible(dropdownOptions).stream()
                .filter(option -> option.getText().equals(typeCar))
                .findFirst()
                .ifPresent(WebElement::click);
    }

    @Step(value = "Заполнение поля \"Тип кузова автомобиля\"")
    public void setTypeBodyCar(String typeBody) {
        actions.setValue(typeBodyCar, typeBody);
    }

    @Step(value = "Заполнение поля \"Мощность в л/с\"")
    public void setHorsePower(String power) {
        actions.setValue(horsePower, power);
    }

    @Step(value = "Заполнение поля \"ПТС 1 часть\"")
    public void setFirstPart(String firstPartValue) {
        actions.setValue(firstPart, firstPartValue);
    }

    @Step(value = "Заполнение поля \"ПТС 2 часть\"")
    public void setSecondPart(String secondPartValue) {
        actions.setValue(secondPart, secondPartValue);
    }

    @Step(value = "Выбор типа страхования")
    public void selectTypeInsurance(String insuranceType) {
        actions.selectRadioButton(typeInsurance, insuranceType);
    }

    @Step(value = "Выбор программы страхования")
    public void selectInsuranceProgram(String program) {
        actions.selectRadioButton(insuranceProgramRadios, program);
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
        checkoutButton.click();
    }

    /*--------------------Методы заполнение полей оформление--------------------------------------*/

    @Step(value = "Заполнение поля \"Имя\"")
    public void setFirstName(String firstName) {
        // Ожидание, пока поле "Имя" станет видимым и кликабельным
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(firstNameField));
        wait.until(ExpectedConditions.elementToBeClickable(firstNameField));
        firstNameField.sendKeys(firstName);
    }

    @Step(value = "Заполнение поля \"Фамилия\"")
    public void setLastName(String lastName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(lastNameField));
        lastNameField.sendKeys(lastName);
    }

    @Step(value = "Заполнение поля \"Отчество\"")
    public void setMiddleName(String middleName) {
        actions.setValue(middleNameField, middleName);
    }

    @Step(value = "Заполнение поля \"Дата рождения\"")
    public void setDateOfBirth(String dateOfBirth) {
        actions.setValue(dateOfBirthField, dateOfBirth);
    }

    @Step(value = "Заполнение поля \"Серия паспорта\"")
    public void setPassportSeries(String series) {
        actions.setValue(seriesPassportField, series);
    }

    @Step(value = "Заполнение поля \"Номер паспорта\"")
    public void setPassportNumber(String number) {
        actions.setValue(numberPassportField, number);
    }

    @Step(value = "Заполнение поля \"Кем выдан паспорт\"")
    public void setNameFacilityIssued(String facility) {
        actions.setValue(nameFacilityIssuedField, facility);
    }

    @Step(value = "Установка флага согласия на обработку данных")
    public void checkAgreementCheckbox() {
        actions.setCheckbox(agreementCheckbox, true);
    }

    @Step(value = "Нажатие кнопки \"Отправить\"")
    public void clickSubmitButton() {
        submitButton.click();
    }


    @Step(value = "Заполнение всех данных на странице \"Параметры страховки\"")
    public void setInsuranceData(
            String productionDate,
            String registrationLocation,
            String insuranceType,
            String insuranceProgram,
            String paymentFrequency)
    {
        setCarMake("Toyota");
        setCarModel("Camry");
        setCarNumber("р111вк11");
        setProductionDate(productionDate);
        selectRegistrationLocation(registrationLocation);
        setVin("12345678901234567");
        setDateDeparture(dates.getCurrentDate());
        setDateReturn(dates.getNextWeekDate());
        setRegisteredCarCheckbox(true);
        selectTypeCarField("Легковой автомобиль");
        setTypeBodyCar("sedan");
        setHorsePower("150");
        setFirstPart("45AB");
        setSecondPart("654321");
        selectTypeInsurance(insuranceType);
        selectInsuranceProgram(insuranceProgram);
        selectPaymentFrequency(paymentFrequency);
    }

    @Step(value = "Заполнение всех данных на странице \"Персональные данные\"")
    public void setPersonalData() {
        setFirstName("Иван");
        setLastName("Иванов");
        setMiddleName("Иванович");
        setDateOfBirth("01.01.1985");
        setPassportSeries("1234");
        setPassportNumber("567890");
        setNameFacilityIssued("УФМС");
        checkAgreementCheckbox();
    }

}
