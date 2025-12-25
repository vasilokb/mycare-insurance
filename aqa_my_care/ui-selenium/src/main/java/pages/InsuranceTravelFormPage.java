package pages;

import io.qameta.allure.Step;
import java.util.List;
import org.joda.time.LocalDate;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.ActionsUtil;
import utils.DatesForTests;

public class InsuranceTravelFormPage extends BasePage {

     DatesForTests dates = new DatesForTests();
     ActionsUtil actions = new ActionsUtil(driver);
     LocalDate currentData = LocalDate.now();

    // Названия заголовков

    @FindBy(xpath = "//legend[contains(@class, 'css-1utftnu')]")
    private  List<WebElement> titleNames;

    // Параметры страховки

    @FindBy(xpath = "//input[@id = ':r3:']")
    private  WebElement inputIdUser;

    @FindBy(xpath = "//div[@aria-controls = ':r4:']")
    private  WebElement inputVisitCountry;

    @FindBy(xpath = "//ul[@role = 'listbox']/li")
    private  List<WebElement> countryListBoxesValues;

    @FindBy(xpath = "//input[@name = 'insuredBirthDate']")
    private  WebElement inputInsuredBirthDate;

    @FindBy(xpath = "//input[@name = 'travelDate.visitStartDate']")
    private  WebElement inputVisitStartDate;

    @FindBy(xpath = "//input[@name = 'travelDate.visitEndDate']")
    private  WebElement inputVisitEndDate;

    @FindBy(xpath = "//div[@aria-controls = ':rb:']")
    private  WebElement inputSportTypes;

    @FindBy(xpath = "//ul[@role = 'listbox']/li")
    private  List<WebElement> sportTypesListBoxesValues;

    // Пакеты страхования

    @FindBy(xpath = "//button[contains(text(), 'BASIC')]")
    private  WebElement buttonBasic;

    @FindBy(xpath = "//button[contains(text(), 'CLASSIC')]")
    private  WebElement buttonClassic;

    @FindBy(xpath = "//button[contains(text(), 'MAXIMUM')]")
    private  WebElement buttonMaximum;

    // Услуги страхования

    @FindBy(xpath = "//*[contains(@class, 'css-o7koym')]")
    private  List<WebElement> namesInsuranceServices;

    // Дополнительные услуги

    @FindBy(xpath = "//input[@name = 'cancelVisit']")
    private  WebElement cancelVisitCheckbox;

    @FindBy(xpath = "//input[@name = 'accident']")
    private  WebElement accidentCheckbox;

    @FindBy(xpath = "//input[@name = 'personalBelongings']")
    private  WebElement personalBelongingsCheckbox;

    @FindBy(xpath = "//input[@name = 'apartment']")
    private  WebElement apartmentCheckbox;

    @FindBy(xpath = "//input[@name = 'pregnancyComplication']")
    private  WebElement pregnancyComplicationCheckbox;

    @FindBy(xpath = "//div[@role = 'radiogroup']/label")
    private List<WebElement> radiobuttonsPaymentFrequency;

    @FindBy(css = "input[value='3 платёжа']")
    private  WebElement radiobuttonPaymentFrequencyThree;

    @FindBy(css = "input[value='2 платёжа']")
    private  WebElement radiobuttonPaymentFrequencySix;

    @FindBy(css = "input[value='1 платёж']")
    private  WebElement radiobuttonPaymentFrequencyOnce;

    // Кнопка "Оформить заявку"

    @FindBy(xpath = "//button[contains(text(), 'Оформить заявку')]")
    private  WebElement buttonSubmitAnApplication;

    // Страница после нажатия на кнопку "Оформить заявку"

    @FindBy(xpath = "//*[@id = 'modal-modal-title']")
    private  WebElement successfulApplication;

    // Сообщения об ошибках

    @FindBy(xpath = "//p[contains(text(), 'Пожалуйста, заполните поле')]")
    private List<WebElement> errorMessageText;

    @FindBy(xpath = "//p[contains(text(), 'Для вашего возраста страхование не предоставляется')]")
    private WebElement errorMessageForInsuredBirthDate;

    @FindBy(xpath = "//p[contains(text(), 'Дата окончания поездки не может быть раньше даты начала поездки')]")
    private WebElement errorMessageForVisitEndDate;

    @FindBy(xpath = "//p[contains(text(), 'Некорректная дата')]")
    private WebElement errorMessageForVisitStartDate;

    public InsuranceTravelFormPage() {
        init();
        open("http://172.17.1.36/insurance/travel/filling");
  }

  // Шаги

    @Step("Просмотр поля на отсутствие значений")
    public  boolean checkFieldsForEmptySpaces(String fieldName) {
        String value = switch (fieldName) {
            case "Id user" -> inputIdUser.getAttribute("value");
            case "Страна посещения" -> inputVisitCountry.getAttribute("value");
            case "Дата рождения застрахованного" -> inputInsuredBirthDate.getAttribute("value");
            case "Начало поездки" -> inputVisitStartDate.getAttribute("value");
            case "Конец поездки" -> inputVisitEndDate.getAttribute("value");
            case "Виды спорта" -> inputSportTypes.getAttribute("value");
            default -> throw new IllegalArgumentException("Неизвестное поле");
        };
        boolean isEmpty = value == null || value.isEmpty();
        System.out.println("Поле '" + fieldName + "' пустое: " + isEmpty);
        return isEmpty;
    }

    @Step("Проверка поля на наличие плейсхолдера")
    public  String checkAttributePlaceholder(String fieldName) {
      return switch (fieldName) {
          case "Дата рождения застрахованного" -> inputInsuredBirthDate.getAttribute("placeholder");
          case "Начало поездки" -> inputVisitStartDate.getAttribute("placeholder");
          case "Конец поездки" -> inputVisitEndDate.getAttribute("placeholder");
          default -> throw new IllegalArgumentException("Неизвестное поле");
      };
    }

    @Step("Получение заголовков в блоке информации")
    public  String getTextForTitleNames() {
        StringBuilder firstTexts = new StringBuilder();
        for (WebElement element : titleNames) {
            String[] texts = element.getText().split("\n");
            if (texts.length > 0) {
                firstTexts.append(texts[0]).append("\n");
            }
        }
        return firstTexts.toString().trim();
    }

    public  String getTitleNames(String infoText) {
        String[] text = getTextForTitleNames().split("\n");
        if (text.length < 4) {
            throw new IllegalStateException("Ожидалось минимум 4 элемента, но получено: " + text.length);
        }
        return switch (infoText) {
            case "Выберите параметры страховки" -> text[0];
            case "Выберите пакет страхования" -> text[1];
            case "Выберите нужные услуги страхования" -> text[2];
            case "Дополнительные услуги" -> text[3];
            default -> throw new IllegalArgumentException("Неизвестное значение: " + infoText);
        };
    }

    @Step("Получение названий услуг страхования")
    public  String getTextForInsuranceServices() {
        StringBuilder firstTexts = new StringBuilder();
        for (WebElement element : namesInsuranceServices) {
            String[] texts = element.getText().split("\n");
            if (texts.length > 0) {
                firstTexts.append(texts[0]).append("\n");
            }
        }
        return firstTexts.toString().trim();
    }
    public  String getNamesInsuranceServices(String insuranceServicesText) {
        String[] text = getTextForInsuranceServices().split("\n");
        if (text.length < 16) {
            throw new IllegalStateException("Ожидалось минимум 16 элементов, но получено: " + text.length);
        }
        return switch (insuranceServicesText) {
        case "Медицинские расходы" -> text[0];
        case "Медицинская транспортировка" -> text[1];
        case "Репатриация" -> text[2];
        case "Транспортные расходы" -> text[3];
        case "Отправка срочных сообщений" -> text[4];
        case "Потеря и похищение документов" -> text[5];
        case "Экстренная стоматология" -> text[6];
        case "Юридическая помощь" -> text[7];
        case "Ответственность перед третьими лицами" -> text[8];
        case "Страхование багажа" -> text[9];
        case "Обсервация" -> text[10];
        case "Отмена поездки" -> text[11];
        case "Несчастный случай" -> text[12];
        case "Страхование личных вещей" -> text[13];
        case "Страхование квартиры на время путешествия" -> text[14];
        case "На случай осложнения беременности" -> text[15];
        default -> throw new IllegalArgumentException("Неизвестное значение: " + insuranceServicesText);
    };
    }

    @Step("Клик по полю id user")
    public  void clickIdUser() {
        inputIdUser.click();
    }

    @Step("Клик по listBox - Страна посещения")
    public  void clickCountryListBoxes(int indexValue) {
        inputVisitCountry.click();
        countryListBoxesValues.get(indexValue).click();
    }

    @Step("Клик по listBox - Виды спорта")
    public  void clickSportTypesListBoxes(int indexValue) {
        inputSportTypes.click();
        sportTypesListBoxesValues.get(indexValue).click();
    }

    @Step("Клик на кнопку - 'insurancePackage'")
    public  void clickButtonInsurancePackages(String insurancePackage) {
        WebElement button = switch (insurancePackage) {
            case "BASIC" -> buttonBasic;
            case "CLASSIC" -> buttonClassic;
            case "MAXIMUM" -> buttonMaximum;
            default -> null;
        };

        if(button != null) {
            button.click();
        } else {
        System.err.println("Кнопка " + insurancePackage + " не найдена!");
        }
    }

    @Step("Клик по checkBox - Отмена поездки")
    public  void clickCancelVisitCheckbox() {
        cancelVisitCheckbox.click();
    }

    @Step("Клик по checkBox - Несчастный случай")
    public  void clickAccidentCheckbox() {
        accidentCheckbox.click();
    }

    @Step("Клик по checkBox - Страхование личных вещей")
    public  void clickPersonalBelongingsCheckbox() {
        personalBelongingsCheckbox.click();
    }

    @Step("Клик по checkBox - Страхование квартиры на время путешествия")
    public  void clickApartmentCheckbox() {
        apartmentCheckbox.click();
    }

    @Step("Клик по checkBox - На случай осложнения беременности")
    public  void clickPregnancyComplicationCheckbox() {
        pregnancyComplicationCheckbox.click();
    }

    @Step("Клик по radiobutton - 'paymentFrequency'")
    public  void clickRadiobuttonPaymentFrequency(String paymentFrequency) {
        WebElement radiobutton =
            switch (paymentFrequency) {
            case "3 платёжа" -> radiobuttonPaymentFrequencyThree;
            case "2 платёжа" -> radiobuttonPaymentFrequencySix;
            case "1 платёж" -> radiobuttonPaymentFrequencyOnce;
            default -> null;
        };

        if (radiobutton != null) {
        radiobutton.click();
        } else {
        System.err.println("Radiobutton " + paymentFrequency + " не найден!");
        }
    }

    @Step("Клик по кнопке 'Оформить заявку'")
    public  boolean clickButtonSubmitAnApplication() {
        try {
            buttonSubmitAnApplication.click();
            return successfulApplication.isDisplayed();
        } catch (Exception e) {
            System.err.println("Модальное окно не отобразилось: " + e.getMessage());
            return false;
        }
    }

    @Step("Заполнение формы валидными значениями с дополнительными функциями и тарифом BASIC")
    public  void fillWithValidValuesWithExtrasBasic() {
        clickIdUser();
        inputIdUser.sendKeys("463df2c1-2869-4e0b-9b90-84911db39cfe");
        clickCountryListBoxes(0);
        actions.setValue(inputInsuredBirthDate, currentData.minusYears(19).toString("dd.MM.yyyy"));
        actions.setValue(inputVisitStartDate, dates.getCurrentDate());
        actions.setValue(inputVisitEndDate, currentData.plusDays(1).toString("dd.MM.yyyy"));
        clickSportTypesListBoxes(2);
        clickButtonInsurancePackages("CLASSIC");
        clickCancelVisitCheckbox();
        clickAccidentCheckbox();
        clickPersonalBelongingsCheckbox();
        clickApartmentCheckbox();
        clickPregnancyComplicationCheckbox();
        clickRadiobuttonPaymentFrequency("3 платёжа");
        clickButtonSubmitAnApplication();
    }

    @Step("Заполнение формы валидными значениями без дополнительных функций и тарифом CLASSIC")
    public  void fillWithValidValuesWithoutExtrasClassic() {
        clickIdUser();
        inputIdUser.sendKeys("463df2c1-2869-4e0b-9b90-84911db39cfe");
        clickCountryListBoxes(0);
        actions.setValue(inputInsuredBirthDate, currentData.minusYears(19).toString("dd.MM.yyyy"));
        actions.setValue(inputVisitStartDate, dates.getCurrentDate());
        actions.setValue(inputVisitEndDate, currentData.plusYears(1).toString("dd.MM.yyyy"));
        clickSportTypesListBoxes(0);
        clickButtonInsurancePackages("BASIC");
        clickRadiobuttonPaymentFrequency("2 платёжа");
        clickButtonSubmitAnApplication();
    }

    @Step("Заполнение формы валидными значениями с дополнительными функциями и тарифом MAXIMUM")
    public  void fillWithValidValuesWithExtrasMaximum() {
        clickIdUser();
        inputIdUser.sendKeys("463df2c1-2869-4e0b-9b90-84911db39cfe");
        clickCountryListBoxes(0);
        actions.setValue(inputInsuredBirthDate, currentData.minusYears(19).toString("dd.MM.yyyy"));
        actions.setValue(inputVisitStartDate, dates.getCurrentDate());
        actions.setValue(inputVisitEndDate, currentData.plusYears(1).toString("dd.MM.yyyy"));
        clickSportTypesListBoxes(0);
        clickButtonInsurancePackages("MAXIMUM");
        clickApartmentCheckbox();
        clickPregnancyComplicationCheckbox();
        clickRadiobuttonPaymentFrequency("1 платёж");
        clickButtonSubmitAnApplication();
    }

    @Step("Получение выбранной страны")
    public  String getCountry() {
        return inputVisitCountry.getText();
    }

    @Step("Получение выбранного вида спорта")
    public  String getSportTypes() {
        return inputSportTypes.getText();
    }

    @Step("Получение выбранного пакета страхования")
    public  String getSelectedInsurancePackage() {

    if (buttonBasic.getAttribute("class").contains("css-1eyevw7")) {
          return buttonBasic.getText();
      } else if (buttonClassic.getAttribute("class").contains("css-1eyevw7")) {
          return buttonClassic.getText();
      } else if (buttonMaximum.getAttribute("class").contains("css-1eyevw7")) {
          return buttonMaximum.getText();
      } else {
          System.err.println("Ни один пакет страхования не выбран!");
          return null;
        }
    }
    @Step("Проверка выбран ли чекбокс 'Отмена поездки'")
    public  boolean isCancelVisitChecked() {
        return cancelVisitCheckbox.isSelected();
    }

    @Step("Проверка выбран ли чекбокс 'Несчастный случай'")
    public  boolean isAccidentChecked() {
        return accidentCheckbox.isSelected();
    }

    @Step("Проверка выбран ли чекбокс 'Страхование личных вещей'")
    public  boolean isPersonalBelongingsChecked() {
        return personalBelongingsCheckbox.isSelected();
    }

    @Step("Проверка выбран ли чекбокс 'Страхование квартиры на время путешествия'")
    public  boolean isApartmentChecked() {
        return apartmentCheckbox.isSelected();
    }

    @Step("Проверка выбран ли чекбокс 'На случай осложнения беременности'")
    public  boolean isPregnancyComplicationChecked() {
        return pregnancyComplicationCheckbox.isSelected();
    }

    @Step("Получение выбранного способа оплаты")
    public  String getPaymentFrequency() {

        if (radiobuttonPaymentFrequencyThree.isSelected()) {
            return "3 платёжа";
          } else if (radiobuttonPaymentFrequencySix.isSelected()) {
              return "2 платёжа";
          } else if (radiobuttonPaymentFrequencyOnce.isSelected()) {
              return "1 платёж";
          } else {
              System.err.println("Ни один способ оплаты не выбран!");
              return null;
          }
    }

    @Step("Ввод значения в поле 'Дата рождения застрахованного'")
    public  void enterInsuredBirthDate(String invalidValue) {
        actions.setValue(inputInsuredBirthDate, invalidValue);
    }

    @Step("Получить дату рождения застрахованного")
    public  String getInsuredBirthDate() {
        return inputInsuredBirthDate.getAttribute("value");
    }

    @Step("Ввод значения в поле 'Начало поездки'")
    public  void enterVisitStartDate(String invalidValue) {
        actions.setValue(inputVisitStartDate, invalidValue);
    }

    @Step("Получить дату начала поездки")
    public  String getVisitStartDate() {
        return inputVisitStartDate.getAttribute("value");
    }

    @Step("Ввод значения в поле 'Конец поездки'")
    public  void enterVisitEndDate(String invalidValue) {
        actions.setValue(inputVisitEndDate, invalidValue);
    }

    @Step("Получить дату конца поездки")
    public  String getVisitEndDate() {
        return inputVisitEndDate.getAttribute("value");
    }

    @Step("Получение сообщений об ошибке при незаполненных обязательных полях")
    public  String getTextErrorMessages() {
        StringBuilder firstTexts = new StringBuilder();
        for (WebElement element : errorMessageText) {
            String[] texts = element.getText().split("\n");
            if (texts.length > 0) {
                firstTexts.append(texts[0]).append("\n");
            }
        }
        return firstTexts.toString().trim();
    }

    @Step("Заполнение поля 'Дата рождения застрахованного' некорректной датой")
    public void fillInvalidValuesInInsuredBirthDate() {
        actions.setValue(inputInsuredBirthDate, currentData.minusMonths(841).toString("dd.MM.yyyy"));  // 70 лет и 1 месяц
    }

    @Step("Получение сообщения об ошибке при вводе невалидной даты рождения застрахованного")
    public String getTextErrorMessageInvalidInsuredBirthDate() {
        return errorMessageForInsuredBirthDate.getText();
    }

    @Step("Заполнение поля 'Начало поездки' некорректной датой")
    public void fillInvalidValuesInVisitStartDate() {
        actions.setValue(inputVisitStartDate, "30.02.2030");
    }

    @Step("Получение сообщения об ошибке при вводе некорректной даты начала поездки")
    public String getTextErrorMessageInvalidVisitStartDate() {
        return errorMessageForVisitStartDate.getText();
    }

    @Step("Заполнение поля 'Конец поездки' невалидной датой")
    public void fillInvalidValuesInVisitEndDate() {
        actions.setValue(inputVisitStartDate, dates.getCurrentDate());
        actions.setValue(inputVisitEndDate, currentData.minusMonths(1).toString("dd.MM.yyyy"));
    }

    @Step("Получение сообщения об ошибке при вводе невалидной даты конца поездки")
    public String getTextErrorMessageInvalidVisitEndDate() {
        return errorMessageForVisitEndDate.getText();
    }
}

