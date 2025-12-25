package pages;

import io.qameta.allure.Step;

import org.joda.time.LocalDate;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.ActionsUtil;
import utils.DatesForTests;
import waits.WaitsUtils;

import java.util.ArrayList;
import java.util.List;

import static waits.WaitsUtils.waitPresenceOfElementLocated;

public class InsuranceAviationFormPage extends BasePage {

    DatesForTests dates = new DatesForTests();
    ActionsUtil actions = new ActionsUtil(driver);
    LocalDate currentData = LocalDate.now();

    /*--------------------------- 1 ШАГ Оформления полиса ------------------------------------*/

    // Типы воздушного судна
    @FindBy(xpath = "//div//button[@value = 'SLA']") //Сверхлёгкое ВС
    private static WebElement buttonSla;

    @FindBy(xpath = "//div//button[@value = 'LA']") //Лёгкое ВС
    private static WebElement buttonLa;

    @FindBy(xpath = "//div//button[@value = 'OTHER']") //Другое ВС
    private static WebElement buttonOther;

    // Страхование гражданской ответственности
    @FindBy(xpath = "//input[@name = 'pilotQualification']")
    private WebElement checkboxPilotQualification;

    @FindBy(xpath = "//div[2]/div/div[2]/div/label")
    private List<WebElement> flightPurposeToggles;

    @FindBy(xpath = "//div[@aria-controls= ':r2:']")
    private WebElement insuranceAmount;

    @FindBy(xpath = "//div[@aria-controls= ':r3:']")
    private WebElement insuranceAmountPerCrewMember;

    @FindBy(xpath = "//div[@aria-controls= ':r4:']")
    private WebElement insuranceAmountPerPassenger;

    @FindBy(xpath = "//div[contains(@class, 'MuiMenu-paper css-pwxzbm')]/ul[@role='listbox']/li")
    private List<WebElement> insuranceAmountListBoxesValues;

    // Страхование экипажа и пассажиров
    @FindBy(xpath = "//div[@class = 'MuiBox-root css-0']/button[text() = '-']")
    private List<WebElement> seatCountMinusButtons;

    @FindBy(xpath = "//div[@class = 'MuiBox-root css-0']/button[text() = '+']")
    private List<WebElement> seatCountPlusButtons;

    @FindBy(xpath = "//div[3]/div[1]/div/input")
    private WebElement inputSeatCountForCrew;

    @FindBy(xpath = "//div[4]/div[1]/div/input")
    private WebElement inputSeatCountForPassenger;

    // Дополнительная защита лиц на борту
    @FindBy(xpath = "//input[@name = 'medicine']")
    private WebElement medicineProtectionCheckbox;

    @FindBy(xpath = "//input[@name = 'personalItems']")
    private WebElement personalItemsProtectionCheckbox;

    @FindBy(xpath = "//input[@name = 'policyDate.startDate']")
    private WebElement insuranceAviationStartDateField;

    @FindBy(xpath = "//input[@name = 'policyDate.endDate']")
    private WebElement insuranceAviationEndDateField;

    // Периодичность оплаты
    @FindBy(css = "input[value='ONE']")
    private  WebElement radiobuttonPaymentFrequencyOnce;

    @FindBy(css = "input[value='THREE']")
    private  WebElement radiobuttonPaymentFrequencyThree;

    @FindBy(css = "input[value='SIX']")
    private  WebElement radiobuttonPaymentFrequencySix;

    // Блок информации
    @FindBy(xpath = "//legend[contains(@class, 'MuiTypography-h6')]")
    public List<WebElement> listLabelsAviationInfo;

    // Кнопка перехода к Шаг 2
    @FindBy(xpath = "//div[@class = 'MuiBox-root css-1wg1irl']/button")
    private WebElement goToStepTwoButton;

    @FindBy(xpath = "//form//span/span/*[not(self::span)]")
    private List<WebElement> iconSteps;

    // Сообщения об ошибках для Шаг 1
    @FindBy(xpath = "//p[text() = 'Пожалуйста, выберите тип воздушного судна']")
    private WebElement aircraftTypeError;

    @FindBy(xpath = "//label[contains(@class, 'css-1jaw3da')]/following-sibling::p[text() = 'Пожалуйста, заполните поле']")
    private WebElement pilotQualificationError;

    @FindBy(xpath = "//p[text() = 'Пожалуйста, заполните поле одно или несколько полей']")
    private List<WebElement> flightPurposeErrors;

    @FindBy(xpath = "//p[text() = 'Не может равнятся нулю или быть меньше нуля']")
    private List<WebElement> passengerCountErrors;

    @FindBy(xpath = "//div[@class = 'F7ugMnqH MuiBox-root css-0']//p[text() = 'Пожалуйста, заполните поле']")
    private List<WebElement> dateInputErrors;

    /*--------------------------- 2 ШАГ Оформления полиса ------------------------------------*/

    // Кнопка 'Продолжить'
    @FindBy(xpath = "//div[contains(@class,'css-gg4vpm')]/button[2]")
    private WebElement goToStepThreeButton;

    /*--------------------------- 3 ШАГ Оформления полиса ------------------------------------*/

    @FindBy(xpath = "//div[@class = 'step']//input")
    private List<WebElement> aircraftDataInputs;

    @FindBy(xpath = "//div[@class = 'step']//label")
    private List<WebElement> aircraftDataLabels;

    @FindBy(xpath = "//button[@id = ':r13:']")
    private WebElement submitButtons;

    @FindBy(xpath = "//button[text() = 'Назад']")
    private WebElement goToBackButtons;

    @FindBy(xpath = "//div[@role = 'dialog']")
    private WebElement successDialog;

    @FindBy(xpath = "//div//p[@id = ':rt:-helper-text']")
    private WebElement tailNumberError;

    @FindBy(xpath = "//div//p[@id = ':ru:-helper-text']")
    private WebElement fullNameError;

    @FindBy(xpath = "//div//p[@id = ':rv:-helper-text']")
    private WebElement certificateNumberError;

    @FindBy(xpath = "//div[@class='yUVj3BiE']/child::*[last()]")
    private WebElement expiryDateError;

    public InsuranceAviationFormPage() {
        init();
        open("http://172.17.1.36/insurance/aviation/filling");
    }

    // Шаги для 1 этапа
    @Step("Просмотр выполнения первого этапа")
    public String getIconStepOne() {
        return iconSteps.getFirst().getAttribute("data-testid");
    }

    @Step("Просмотр поля на отсутствие значений")
    public boolean checkAmountSelectionFieldsForFirstStep(String fieldName) {
        return switch (fieldName) {
            case "Дата начала действия полиса" -> insuranceAviationStartDateField.getText().isEmpty();
            case "Дата окончания действия полиса" -> insuranceAviationEndDateField.getText().isEmpty();
            case "Страховая сумма" -> insuranceAmount.getText().isEmpty();
            case "Страховая сумма на одного члена экипажа" -> insuranceAmountPerCrewMember.getText().isEmpty();
            case "Страховая сумма на одного пассажира" -> insuranceAmountPerPassenger.getText().isEmpty();
            default -> throw new IllegalArgumentException("Неизвестное поле");
        };
    }

    @Step("Просмотр поля на наличие плейсхолдера")
    public String getAttributePlaceholderForFirstStep(String fieldName) {
        return switch (fieldName) {
            case "Дата начала действия полиса" -> insuranceAviationStartDateField.getAttribute("placeholder");
            case "Дата окончания действия полиса" -> insuranceAviationEndDateField.getAttribute("placeholder");
            case "Страховая сумма" -> insuranceAmount.getAttribute("placeholder");
            case "Страховая сумма на одного члена экипажа" ->
                    insuranceAmountPerCrewMember.getAttribute("placeholder");
            case "Страховая сумма на одного пассажира" -> insuranceAmountPerPassenger.getAttribute("placeholder");
            default -> throw new IllegalArgumentException("Неизвестное поле");
        };
    }

    @Step("Клик по checkBox - Квалификация пилота")
    public void clickCheckboxPilotQualification() {
        checkboxPilotQualification.click();
    }

    @Step("Клик по toggles в Цели полета")
    public void clickFlightPurposeRadioButtons(int indexPosition) {
        flightPurposeToggles.get(indexPosition).click();
    }

    @Step("Клик по listBox - Сумма страхования и выбор суммы")
    public void clickInsuranceAmountListBoxes(int indexValue) {
        insuranceAmount.click();
        insuranceAmountListBoxesValues.get(indexValue).click();
    }

    @Step("Клик по listBox - Сумма страхования на одного члена экипажа и выбор суммы")
    public void clickInsuranceAmountPerCrewMemberListBoxes(int indexValue) {
        insuranceAmountPerCrewMember.click();
        insuranceAmountListBoxesValues.get(indexValue).click();
    }

    @Step("Клик по listBox - Сумма страхования на одного пассажира и выбор суммы")
    public void clickInsuranceAmountPerPassengerListBoxes(int indexValue) {
        insuranceAmountPerPassenger.click();
        insuranceAmountListBoxesValues.get(indexValue).click();
    }

    @Step("Клик по кнопке для уменьшения кол-ва мест")
    public void clickSeatCountMinusButtons(int indexPosition) {
        seatCountMinusButtons.get(indexPosition).click();
    }

    @Step("Клик по кнопке для увеличения кол-ва мест")
    public void clickSeatCountPlusButtons(int indexPosition) {
        seatCountPlusButtons.get(indexPosition).click();
    }

    @Step("Клик по checkBox - Экстренные медицинские расходы")
    public void clickMedicineProtectionCheckbox() {
        medicineProtectionCheckbox.click();
    }

    @Step("Клик по checkBox - Личные вещи")
    public void clickPersonalItemsProtectionCheckbox() {
        personalItemsProtectionCheckbox.click();
    }

    @Step("Клик по radiobutton - 'paymentFrequency'")
        public void clickRadiobuttonPaymentFrequency(String paymentFrequency) {
            WebElement radiobutton =
                    switch (paymentFrequency) {
                        case "Рассрочка на 6 месяцев" -> radiobuttonPaymentFrequencySix;
                        case "Рассрочка на 3 месяца" -> radiobuttonPaymentFrequencyThree;
                        case "Оплата сразу" -> radiobuttonPaymentFrequencyOnce;
                        default -> null;
                    };

            if (radiobutton != null) {
                radiobutton.click();
            } else {
                System.err.println("Radiobutton " + paymentFrequency + " не найден!");
            }
    }

    @Step("Клик по кнопке - Продолжить")
    public void clickToStepTwoButton() {
        goToStepTwoButton.click();
    }

    @Step("Ввод значения в поле 'Дата начала действия полиса'")
    public void enterInsuranceAviationStartDate(String invalidValue) {
        actions.setValue(insuranceAviationStartDateField, invalidValue);
    }

    @Step("Ввод значения в поле 'Дата окончания действия полиса'")
    public void enterInsuranceAviationEndDate(String invalidValue) {
        actions.setValue(insuranceAviationEndDateField, invalidValue);
    }

    @Step("Получить дату начала действия полиса страхования авиации")
    public String getInsuranceAviationStartDate() {
        return insuranceAviationStartDateField.getAttribute("value");
    }

    @Step("Получить дату окончания действия полиса страхования авиации")
    public String getInsuranceAviationEndDate() {
        return insuranceAviationEndDateField.getAttribute("value");
    }

    @Step("Посмотреть наличие появления ошибки 'Не может равнятся нулю или быть меньше нуля'")
    public boolean isErrorDisplayedForNegativeOrZeroPassengerCount(int indexValue) {
        if (indexValue >= passengerCountErrors.size()) {
            return false;
        }
        return passengerCountErrors.get(indexValue).getText().isEmpty();
    }

    @Step("Получение заголовков")
    public String getFirstTextForAllLabels() {
        StringBuilder firstTexts = new StringBuilder();
        for (WebElement element : listLabelsAviationInfo) {
            String[] texts = element.getText().split("\n");
            if (texts.length > 0) {
                firstTexts.append(texts[0]).append("\n");
            }
        }
        return firstTexts.toString().trim();
    }

    @Step("Клик на кнопку - {aircraftType}")
    public void clickButtonTypes(String aircraftType) {
        switch (aircraftType) {
            case "СВЕРХЛЁГКОЕ ВС":
                buttonSla.click();
                break;
            case "ЛЁГКОЕ ВС":
                buttonLa.click();
                break;
            case "ДРУГОЕ ВС":
                buttonOther.click();
                break;
        }
    }

    @Step("Получение заголовков")
    public String inputAviationInfoLabels(String infoLabel) {
        String[] labels = getFirstTextForAllLabels().split("\n");
        return switch (infoLabel) {
            case "Выберите тип воздушного судна" -> labels[0];
            case "Страхование гражданской ответственности перед третьими лицами" -> labels[1];
            case "Цели полета*:" -> labels[2];
            case "Страхование экипажа" -> labels[3];
            case "Страхование пассажиров" -> labels[4];
            case "Дополнительная защита лиц на борту" -> labels[5];
            case "Периодичность оплаты" -> labels[6];
            default -> throw new IllegalArgumentException("Неизвестный заголовок: " + infoLabel);
        };
    }

    @Step("Получение выбранного типа воздушного судна")
    public String getAircraftType() {

            if (buttonSla.getAttribute("class").contains("css-s13c9")) {
                return buttonSla.getText();
            } else if (buttonLa.getAttribute("class").contains("css-s13c9")) {
                return buttonLa.getText();
            } else if (buttonOther.getAttribute("class").contains("css-s13c9")) {
                return buttonOther.getText();
            } else {
                System.err.println("Ни один тип воздушного судна не выбран!");
                return null;
            }
    }

    @Step("Проверка выбран ли чекбокс 'Квалификация пилота'")
    public boolean isPilotQualificationChecked() {
        return checkboxPilotQualification.isSelected();
    }

    @Step("Получение выбранных целей полета")
    public  String getFlightPurposeText() {
        StringBuilder firstTexts = new StringBuilder();
        for (WebElement element : flightPurposeToggles) {
            String[] texts = element.getText().split("\n");
            if (texts.length > 0) {
                firstTexts.append(texts[0]).append("\n");
            }
        }
        return firstTexts.toString().trim();
    }

        public  String getFlightPurpose(String purposeText) {
            String[] text = getFlightPurposeText().split("\n");
            if (text.length < 4) {
                throw new IllegalStateException("Ожидалось минимум 4 элемента, но получено: " + text.length);
            }
            return switch (purposeText) {
                case "Авиация общего назначения" -> text[0];
                case "Авиаработы" -> text[1];
                case "Коммерческие перевозки" -> text[2];
                case "Учебно-тренировочные полеты" -> text[3];
                default -> throw new IllegalArgumentException("Неизвестное значение: " + purposeText);
            };
    }

    @Step("Получение страховой суммы")
    public String getInsuranceAmount() {
        return insuranceAmount.getText();
    }

    @Step("Получение страховой суммы на одного члена экипажа")
    public String getInsuranceAmountPerCrewMember() {
        return insuranceAmountPerCrewMember.getText();
    }

    @Step("Получение страховой суммы на одного пассажира")
    public String getInsuranceAmountPerPassenger() {
        return insuranceAmountPerPassenger.getText();
    }

    @Step("Получение количества членов экипажа на борту")
    public String getSeatCountForCrew() {
        return inputSeatCountForCrew.getAttribute("value");
    }

    @Step("Получение количества пассажиров на борту")
    public String getSeatCountForPassenger() {
        return inputSeatCountForPassenger.getAttribute("value");
    }

    @Step("Проверка выбран ли чекбокс 'Экстренные медицинские расходы'")
    public boolean isMedicineProtectionChecked() {
        return medicineProtectionCheckbox.isSelected();
    }

    @Step("Проверка выбран ли чекбокс 'Личные вещи'")
    public boolean isPersonalItemsProtectionChecked() {
        return personalItemsProtectionCheckbox.isSelected();
    }

    @Step("Получение выбранного способа оплаты")
        public  String getPaymentFrequency() {

            if (radiobuttonPaymentFrequencySix.isSelected()) {
                return "Рассрочка на 6 месяцев";
            } else if (radiobuttonPaymentFrequencyThree.isSelected()) {
                return "Рассрочка на 3 месяца";
            } else if (radiobuttonPaymentFrequencyOnce.isSelected()) {
                return "Оплата сразу";
            } else {
                System.err.println("Ни один способ оплаты не выбран!");
                return null;
            }
        }

    @Step(value = "Заполнение полей ШАГ-1 валидными значениями без дополнительных функций")
    public void fillValidInsuranceDatesWithoutExtras() {
        clickButtonTypes("СВЕРХЛЁГКОЕ ВС");
        clickCheckboxPilotQualification();
        clickFlightPurposeRadioButtons(0);
        clickInsuranceAmountListBoxes( 0);
        clickInsuranceAmountPerCrewMemberListBoxes(0);
        clickInsuranceAmountPerPassengerListBoxes(0);
        clickSeatCountPlusButtons(0);
        clickSeatCountPlusButtons(0);
        clickSeatCountPlusButtons(1);
        actions.setValue(insuranceAviationStartDateField, dates.getCurrentDate());
        actions.setValue(insuranceAviationEndDateField, currentData.plusMonths(2).toString("dd.MM.yyyy"));
        clickRadiobuttonPaymentFrequency("Оплата сразу");
    }

    @Step(value = "Заполнение полей ШАГ-1 валидными значениями с дополнительными функциями")
    public void fillValidInsuranceDatesWithExtras() {
        clickButtonTypes("ЛЁГКОЕ ВС");
        clickCheckboxPilotQualification();
        clickFlightPurposeRadioButtons(1);
        clickFlightPurposeRadioButtons(3);
        clickSeatCountPlusButtons(0);
        clickSeatCountPlusButtons(0);
        clickSeatCountMinusButtons(0);
        clickSeatCountPlusButtons(1);
        clickSeatCountPlusButtons(1);
        clickInsuranceAmountListBoxes( 1);
        clickInsuranceAmountPerCrewMemberListBoxes(1);
        clickInsuranceAmountPerPassengerListBoxes(1);
        clickMedicineProtectionCheckbox();
        clickPersonalItemsProtectionCheckbox();
        actions.setValue(insuranceAviationStartDateField, dates.getCurrentDate());
        actions.setValue(insuranceAviationEndDateField, currentData.plusMonths(2).toString("dd.MM.yyyy"));
        clickRadiobuttonPaymentFrequency("Рассрочка на 3 месяца");
    }

    @Step(value = "Заполнение полей ШАГ-1 с невалидной датой")
    public void fillFormWithInvalidDates() {
        clickButtonTypes("ЛЁГКОЕ ВС");
        clickCheckboxPilotQualification();
        clickFlightPurposeRadioButtons(1);
        clickSeatCountPlusButtons(0);
        clickSeatCountPlusButtons(1);
        actions.setValue(insuranceAviationStartDateField, "44.44.4444");
        actions.setValue(insuranceAviationEndDateField, "11.11.1111");
    }

    @Step(value = "Заполнение полей ШАГ-1 с одинаковой датой")
    public void fillFormWithSameDates() {
        clickButtonTypes("ЛЁГКОЕ ВС");
        clickCheckboxPilotQualification();
        clickFlightPurposeRadioButtons(1);
        clickSeatCountPlusButtons(0);
        clickSeatCountPlusButtons(1);
        actions.setValue(insuranceAviationStartDateField, dates.getCurrentDate());
        actions.setValue(insuranceAviationEndDateField, dates.getCurrentDate());
    }

    public List<WebElement> getAllEmptyFieldErrorsFirstStep() {
        List<WebElement> emptyFieldErrors = new ArrayList<>();
        emptyFieldErrors.add(aircraftTypeError);
        emptyFieldErrors.add(pilotQualificationError);
        if (flightPurposeErrors.size() >= 4) {
            emptyFieldErrors.add(flightPurposeErrors.get(0));
            emptyFieldErrors.add(flightPurposeErrors.get(1));
            emptyFieldErrors.add(flightPurposeErrors.get(2));
            emptyFieldErrors.add(flightPurposeErrors.get(3));
        } else {
            throw new IllegalStateException("Список flightPurposeErrors содержит меньше 4 элементов.");
        }
        if (passengerCountErrors.size() >= 2) {
            emptyFieldErrors.add(passengerCountErrors.get(0));
            emptyFieldErrors.add(passengerCountErrors.get(1));
        } else {

            throw new IllegalStateException("Список passengerCountErrors содержит меньше 2 элементов.");
        }
        if (dateInputErrors.size() >= 2) {
            emptyFieldErrors.add(dateInputErrors.get(0));
            emptyFieldErrors.add(dateInputErrors.get(1));
        } else {
            throw new IllegalStateException("Список dateInputErrors содержит меньше 2 элементов.");
        }
        return emptyFieldErrors;
    }

    // Шаги для 2 этапа
    @Step("Клик по кнопке - Продолжить")
    public void clickGoToStepThreeButton() {
        goToStepThreeButton.click();
    }

    @Step(value = "Просмотр выполнения второго этапа")
    public String getIconStepTwo() {
        return iconSteps.get(1).getAttribute("data-testid");
    }

    // Шаги для 3 этапа
    @Step("Ввод данных в поле 'Бортовой номер'")
    public void enterAircraftRegistrationNumber(String value) {
        actions.moveToElementAndClick(aircraftDataInputs.getFirst());
        actions.setValue(aircraftDataInputs.getFirst(), value);
    }

    @Step("Ввод данных в поле 'ФИО эксплуатанта'")
    public void enterOperatorFullName(String value) {
        actions.moveToElementAndClick(aircraftDataInputs.get(1));
        actions.setValue(aircraftDataInputs.get(1), value);
    }

    @Step("Ввод данных в поле 'Номер сертификата лётной годности'")
    public void enterAirworthinessCertificateNumber(String value) {
        actions.moveToElementAndClick(aircraftDataInputs.get(2));
        actions.setValue(aircraftDataInputs.get(2), value);
    }

    @Step("Ввод данных в поле 'Дата окончания действия сертификата лётной годности'")
    public void enterAirworthinessCertificateExpiryDate() {
        actions.moveToElementAndClick(aircraftDataInputs.get(3));
        actions.setValue(aircraftDataInputs.get(3), currentData.plusMonths(1).toString("dd.MM.yyyy"));
    }

    @Step("Ввод невалидных данных в поле 'Дата окончания действия сертификата лётной годности'")
    public void enterInvalidAirworthinessCertificateExpiryDate(String invalidValue) {
        actions.moveToElementAndClick(aircraftDataInputs.get(3));
        actions.setValue(aircraftDataInputs.get(3), invalidValue);
    }

    @Step("Клик по кнопке - Отправить")
    public void clickSubmitButton() {
        submitButtons.click();
    }

    @Step("Посмотреть на сообщение об успешном оформлении полиса")
    public boolean checkSuccessMessage() {
        WaitsUtils.waitElementsIsVisible(successDialog);
        return successDialog.isDisplayed();
    }

    @Step("Клик по кнопке - Назад")
    public void clickGoToBackButton() {
        goToBackButtons.click();
    }

    @Step("Просмотр поля на наличие плейсхолдера")
    public String getPlaceholderForThirdStep(String fieldName) {
        return switch (fieldName) {
            case "Бортовой номер" -> aircraftDataLabels.getFirst().getText();
            case "ФИО эксплуатанта" -> aircraftDataLabels.get(1).getText();
            case "Номер сертификата летной годности" -> aircraftDataLabels.get(2).getText();
            case "Дата окончания действия сертификата летной годности" -> aircraftDataLabels.get(3).getText();
            default -> throw new IllegalArgumentException("Неизвестное поле");
        };
    }

    @Step(value = "Просмотр поля на отсутствие значений")
    public boolean checkAmountSelectionFieldsForThirdStep(String fieldName) {
        return switch (fieldName) {
            case "Бортовой номер" -> aircraftDataInputs.getFirst().getText().isEmpty();
            case "ФИО эксплуатанта" -> aircraftDataInputs.get(1).getText().isEmpty();
            case "Номер сертификата летной годности" -> aircraftDataInputs.get(2).getText().isEmpty();
            case "Дата окончания действия сертификата летной годности" -> aircraftDataInputs.get(3).getText().isEmpty();
            default -> throw new IllegalArgumentException("Неизвестное поле");
        };
    }

    @Step(value = "Просмотр сообщения ошибки в поле для ввода данных ВС")
    public String displayInputFieldErrors(String fieldName) {
        return switch (fieldName) {
            case "Бортовой номер" -> tailNumberError.getText();
            case "ФИО эксплуатанта" -> fullNameError.getText();
            case "Номер сертификата летной годности" -> certificateNumberError.getText();
            case "Дата окончания действия сертификата летной годности" -> expiryDateError.getText();
            default -> throw new IllegalArgumentException("Неизвестное поле");
        };
    }

    @Step("Просмотр поля 'ФИО эксплуатанта' на наличие ошибки")
    public boolean checkFieldFullNameError() {
        try {
            waitPresenceOfElementLocated(By.xpath("//div//p[@id = ':ru:-helper-text']"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Получить дату окончания действия сертификата лётной годности")
    public String getAirworthinessCertificateExpiryDate() {
        return aircraftDataInputs.get(3).getAttribute("value");
    }

    public List<WebElement> getAllEmptyFieldErrorsThirdStep() {
        List<WebElement> emptyFieldErrors = new ArrayList<>();
        emptyFieldErrors.add(tailNumberError);
        emptyFieldErrors.add(fullNameError);
        emptyFieldErrors.add(certificateNumberError);
        emptyFieldErrors.add(expiryDateError);
        return emptyFieldErrors;
    }
}