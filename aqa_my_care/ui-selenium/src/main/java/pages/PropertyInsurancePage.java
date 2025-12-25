package pages;

import io.qameta.allure.Step;
import lombok.Getter;
import lombok.Setter;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ActionsUtil;
import utils.DatesForTests;
import waits.WaitsUtils;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Getter
@Setter
public class PropertyInsurancePage extends BasePage {

    ActionsUtil actions = new ActionsUtil(driver);
    DatesForTests dates = new DatesForTests();
    WaitsUtils waitsUtils = new WaitsUtils();

    public PropertyInsurancePage() {
        PageFactory.initElements(driver, this);
        open("http://172.17.1.36/insurance/flat/filling");
    }


    @FindBy(xpath = "//ul[contains(@class, 'css-r8u8y9')]/li")
    private List<WebElement> dropDownList;

    @FindBy(xpath = "//legend[text()='Периодичность оплаты']/..//span [contains (@class, 'css-tgu552')]")
    private List<WebElement> radioButtons;

    @FindBy(xpath = "//button [text()= 'Оформить заявку']")
    private WebElement submitButton;

    @FindBy(xpath = "//button[contains(@class,'yearButton')]")
    private List<WebElement> dateList;

    @FindBy(xpath = "//button[@aria-label = 'Выберите дату']")
    private WebElement chooseDateButton;

    @FindBy(xpath = "//label [text() ='Город*']/following-sibling::div")
    private WebElement city;

    @FindBy(xpath = "//label[@id=':r4:-label']")
    private WebElement flatSquare;

    @FindBy(xpath = "//label [text() ='Стоимость имущества*'] /following-sibling::div")
    private WebElement propertyValue;

    @FindBy(xpath = "//label [text() ='Год постройки дома*'] /following-sibling::div")
    private WebElement constructionYear;

    @FindBy(xpath = "//label [text() ='Стоимость отделки*'] /following-sibling::div")
    private WebElement finishingValue;

    @FindBy(xpath = "//label [text() ='Покрываемые риски*'] /following-sibling::div")
    private WebElement risksCovered;

    /*-----------------------------------Сообщения об ошибке------------------------------------------*/

    @FindBy(xpath = "//p[@id = ':r4:-helper-text']")
    private WebElement flatSquareErrorMessage;

    @FindBy(xpath = "//p[contains (@class, 'css-fx55lk')]")
    private List<WebElement> fieldErrorMessage;

    /*=========================================Элементы этапа "Оформление"================================================*/

    @FindBy(xpath = "//legend[text() = 'Личные данные:']")
    private WebElement personalData;

    @FindBy(xpath = "//input[contains(@ name,'lastName')]")
    private WebElement lastName;

    @FindBy(xpath = "//input[contains(@ name,'firstName')]")
    private WebElement firstName;

    @FindBy(xpath = "//input[contains(@ name,'middleName')]")
    private WebElement middleName;

    @FindBy(xpath = "label [text() ='Дата рождения*'] /following-sibling::div")
    private WebElement dateOfBirth;

    @FindBy(xpath = "//input[contains(@ name,'seriesPassport')]")
    private WebElement seriesPassport;

    @FindBy(xpath = "//input[contains(@ name,'numberPassport')]")
    private WebElement numberPassport;

    @FindBy(xpath = "//input[contains(@ name,'nameFacilityIssued')]")
    private WebElement nameFacilityIssued;

    @FindBy(xpath = "//input[contains(@ name,'email')]")
    private WebElement email;

    @FindBy(xpath = "//input[contains(@ name,'phoneNumber')]")
    private WebElement phoneNumber;

    @FindBy(xpath = "//input[contains(@ name,'country')]")
    private WebElement country;

    @FindBy(xpath = "//input[contains(@ name,'city')]")
    private WebElement city_off;

    @FindBy(xpath = "//input[contains(@ name,'district')]")
    private WebElement district;

    @FindBy(xpath = "//input[contains(@ name,'region')]")
    private WebElement region;

    @FindBy(xpath = "//input[contains(@ name,'street')]")
    private WebElement street;

    @FindBy(xpath = "//input[contains(@ name,'houseNumber')]")
    private WebElement houseNumber;

    @FindBy(xpath = "//input[contains(@ name,'buildNumber')]")
    private WebElement buildNumber;

    @FindBy(xpath = "//input[contains(@ name,'apartNumber')]")
    private WebElement apartNumber;

    @FindBy(xpath = "//input[contains(@ name,'insuranceStartDate')]")
    private WebElement insuranceStartDate;

    @FindBy(xpath = "//input[contains(@ name,'insuranceEndDate')]")
    private WebElement insuranceEndDate;

    @FindBy(xpath = "//button[text() ='Выбрать файл']")
    private WebElement buttonForFile;

    @FindBy(xpath = "//button[text() ='Назад']")
    private WebElement buttonBack;

    @FindBy(xpath = "//button[text() ='Отправить']")
    private WebElement buttonSend;

    @FindBy(xpath = "//input[contains(@ name,'agreement')]")
    private WebElement checkboxАgree;

    @FindBy(xpath = "//p[text() ='Необходимо заполнить форму']")
    private List<WebElement> messageError;

    @FindBy(xpath = "//p[contains(@class, '1hv7mfu')]")
    private List<WebElement> messageErrorForValidate;

    /*-----------------------------------Элементы панели быстрого расчёта------------------------------------------*/
    @FindBy(xpath = "//label[contains(text(), 'Город')]/ancestor::div//input")
    private WebElement selectedCity;

    @FindBy(xpath = "//label[text()='Площадь квартиры (м2)*']/following-sibling::div//input[@name='squareFlat']")
    private WebElement selectedFlatSquare;


    @FindBy(xpath = "//label[contains(text(), 'Стоимость имущества')]/ancestor::div//input")
    private WebElement selectedPropertyValue;

    @FindBy(xpath = "//label[contains(text(), 'Год постройки дома')]/ancestor::div//input")
    private WebElement selectedConstructionYear;

    @FindBy(xpath = "//label[contains(text(), 'Стоимость отделки')]/ancestor::div//input")
    private WebElement selectedFinishingValue;

    @FindBy(xpath = "//label[contains(text(), 'Покрываемые риски')]/ancestor::div//input")
    private WebElement selectedRisksCovered;

    @FindBy(xpath = "//p[contains(text(),'Точный расчет')]/span")
    private WebElement preciseCalculation;

    /*-----------------------------------Мапы для хранения коэффициентов расчета в зависимости от выбранного диопазона параметров------------------------------------------*/

    public Map<String, Double> yearBuiltCoefficient = new HashMap<>() {
        {
            put("1930-1969", 1.2);
            put("1970-1999", 1.1);
            put("2000-2024", 1.0);
        }
    };

    public Map<String, Double> locationCoefficient = new HashMap<>() {
        {
            put("Красноярск, Хабаровск, Владивосток", 1.0);
            put("Екатеринбург, Нижний Новгород, Новосибирск, Ростов-на-Дону, Казань, Саратов, Самара, Челябинск", 2.2);
            put("Санкт-Петербург", 2.0);
            put("Москва", 2.5);
        }
    };

    public Map<Integer, Double> riskCoefficient = new HashMap<>() {
        {
            put(1, 1.0);
            put(2, 1.1);
            put(3, 1.2);
            put(4, 1.3);
        }
    };

    public Map<String, Double> finishingCoefficient = new HashMap<>() {
        {
            put("До 500 тыс.", 1.0);
            put("500 тыс. - 1 млн.", 1.2);
            put("Более 1 млн.", 1.5);
        }
    };

    public Map<String, Double> propertyValueCoefficient = new HashMap<>() {
        {
            put("До 100 тыс.", 1.0);
            put("100 тыс. - 200 тыс.", 1.2);
            put("Более 200 тыс.", 1.5);
        }
    };

    public Map<String, Double> periodCoefficient = new HashMap<>() {
        {
            put("раз в месяц", 0.083);
            put("раз в 3 месяца", 0.25);
            put("раз в 6 месяцев", 0.5);
            put("Целиком", 1.0);
        }
    };

    // Метод выбора стоимости имущества
    public void selectPropertyValue(String value) {
        try {
            propertyValue.click();
            dropDownList.stream()
                    .filter(option -> option.getText().equals(value))
                    .findFirst()
                    .ifPresent(this::clickUsingJS);
            System.out.println("Стоимость имущества выбрана: " + value);
        } catch (Exception e) {
            System.err.println("Ошибка при выборе стоимости имущества: " + e.getMessage());
            e.printStackTrace();
        }
    }
    // Метод проверки выбора стоимости имущества
    public boolean isPropertyValueSelected(String value) {
        String selectedValue = selectedPropertyValue.getText().trim();
        System.out.println("Текущее значение стоимости имущества: " + selectedValue);
        return selectedValue.equals(value);
    }

    // Метод ввода года постройки с использованием JS-клика
    public void enterYearBuild(String year) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            WebElement selectedYearBuild = getYearBuildElement();

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", selectedYearBuild);

            ((JavascriptExecutor) driver).executeScript("arguments[0].value='';", selectedYearBuild);

            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", selectedYearBuild);

            selectedYearBuild.sendKeys(year);

            wait.until(ExpectedConditions.textToBePresentInElementValue(selectedYearBuild, year));

            System.out.println("Успешно введен год постройки: " + year);
        } catch (TimeoutException e) {
            System.err.println("Не удалось найти элемент 'Год постройки' в течение заданного времени.");
            throw e;
        } catch (Exception e) {
            System.err.println("Произошла ошибка при вводе года постройки: " + e.getMessage());
            throw e;
        }
    }

    // Метод получения элемента "Год постройки"
    public WebElement getYearBuildElement() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//input[contains(@name, 'yearBuild') or contains(@placeholder, 'ГГГГ')]")
            ));
        } catch (TimeoutException e) {
            System.err.println("Не удалось найти элемент 'Год постройки' в течение заданного времени.");
            throw e;
        } catch (Exception e) {
            System.err.println("Ошибка при поиске элемента 'Год постройки': " + e.getMessage());
            throw e;
        }
    }
    // Метод получения значения года постройки
    public String getYearBuild() {
        try {
            WebElement element = getYearBuildElement();
            return element.getAttribute("value").trim();
        } catch (Exception e) {
            System.err.println("Ошибка при получении значения года постройки: " + e.getMessage());
            throw e;
        }
    }
    // Метод выбора стоимости отделки
    public void selectFinishingValue(String value) {
        finishingValue.click();
        dropDownList.stream()
                .filter(option -> option.getText().equals(value))
                .findFirst()
                .ifPresent(this::clickUsingJS);
    }


    // Метод проверки выбора стоимости отделки
    public boolean isFinishingValueSelected(String value) {
        return selectedFinishingValue.getAttribute("value").equals(value);
    }
    // Метод выбора рисков
    public void selectRiskLevel(List<String> risks) {
        risksCovered.click();
        for (String risk : risks) {
            dropDownList.stream()
                    .filter(option -> option.getText().equals(risk))
                    .findFirst()
                    .ifPresent(this::clickUsingJS);
        }
    }

// Метод проверки выбранных рисков
    public boolean areRisksSelected(List<String> risks) {
        List<String> selectedRisks = dropDownList.stream()
                .filter(WebElement::isDisplayed)
                .map(WebElement::getText)
                .collect(Collectors.toList());
        System.out.println("Выбранные риски: " + selectedRisks);
        return selectedRisks.containsAll(risks);
    }
    // Метод выбора периода оплаты
    public void selectPaymentPeriod(String period) {
        radioButtons.stream()
                .filter(button -> button.getText().equals(period))
                .findFirst()
                .ifPresent(WebElement::click);
    }

    // Метод проверки выбранного периода оплаты
    public boolean isPaymentPeriodSelected(String period) {
        return radioButtons.stream()
                .anyMatch(button -> button.getText().equals(period) && button.isSelected());
    }
    public void enterFlatSquare(String square) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            WebElement selectedFlatSquare = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//label[text()='Площадь квартиры (м2)*']/following-sibling::div//input[@name='squareFlat']")
            ));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", selectedFlatSquare);

            selectedFlatSquare.clear();

            selectedFlatSquare.sendKeys(square);

            wait.until(ExpectedConditions.textToBePresentInElementValue(selectedFlatSquare, square));

            String enteredValue = selectedFlatSquare.getAttribute("value").trim();
            System.out.println("Введенное значение: " + enteredValue);

            if (!enteredValue.equals(square)) {
                throw new AssertionError("Площадь не соответствует ожидаемой: " + enteredValue);
            }
        } catch (TimeoutException e) {
            System.err.println("Не удалось найти элемент 'Площадь квартиры (м2)' в течение заданного времени.");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Произошла ошибка при вводе площади квартиры: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public WebElement getFlatSquareElement() {
        return driver.findElement(By.xpath("//label[text()='Площадь квартиры (м2)*']/following-sibling::div//input[@name='squareFlat']"));
    }
    public String getFlatSquare() {
        WebElement flatSquareInput = getFlatSquareElement();
        return flatSquareInput.getAttribute("value").trim();
    }



    public boolean isCitySelected(String cityName) {
        return selectedCity.getAttribute("value").equals(cityName);
    }
    public void selectCity(String cityName) {
        city.click();
        dropDownList.stream()
                .filter(option -> option.getText().equals(cityName))
                .findFirst()
                .ifPresent(WebElement::click);
    }

    public void clickUsingJS(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    // Метод проверки всех значений выпадающего списка
    public boolean areAllDropDownValuesPresent(WebElement dropdown, List<String> expectedValues) {
        try {
            dropdown.click();

            List<String> actualValues = dropDownList.stream()
                    .map(WebElement::getText)
                    .collect(Collectors.toList());

            System.out.println("Фактические значения: " + actualValues);
            System.out.println("Ожидаемые значения: " + expectedValues);

            return actualValues.containsAll(expectedValues);
        } catch (Exception e) {
            System.err.println("Ошибка при проверке выпадающего списка: " + e.getMessage());
            return false;
        }
    }
    @Step(value = "Клик на поле")
    public List<String> getDropDownTextList(WebElement field) {
        field.click();
        List<String> positionValue = dropDownList.stream().map(d -> d.getText()).collect(Collectors.toList());
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.elementFromPoint(170, 532).click();");
        return positionValue;
    }

    @Step(value = "Выбор элемента из выпадающего списка")
    public void chooseElementFromList(WebElement field, String value) {
        field.click();
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> dropDownList.size() > 1);
        dropDownList.stream().filter(x -> x.getText().equals(value)).toList().getFirst().click();

    }

    @Step(value = "Выбор элемента из выпадающего списка рисков")
    public void chooseListElementFromList(WebElement field, List<String> values) {
        risksCovered.click();
        for (String value : values) {
            dropDownList.stream().filter(x -> x.getText().equals(value)).findFirst().ifPresent(WebElement::click);
        }
    }

    @Step(value = "Выбор даты из календаря")
    public void chooseDate(String value) {
        chooseDateButton.click();
        dateList.stream().filter(x -> x.getText().equals(value)).toList().getFirst().click();
    }

    @Step(value = "Выбор радиобаттона")
    public void clickRadiobutton(String valueRadioButton) {
        radioButtons.stream().filter(x -> x.getText().equals(valueRadioButton)).toList().getFirst().click();
    }

    @Step(value = "Заполнение поля")
    public void setFlatSquare(String squareValue) {
        actions.setValue(flatSquare, squareValue);
    }

    @Step(value = "Заполнение всех элементов на странице РАСЧЕТ валидными данными")
    public void setCalculatorValidData() {
        actions.setFieldValue( flatSquare,"23");
        chooseElementFromList(city, "Хабаровск");
        chooseElementFromList(propertyValue, "Более 200 тыс.");
        chooseElementFromList(finishingValue, "Более 1 млн.");
        chooseElementFromList(risksCovered, "Затопление");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.elementFromPoint(170, 532).click();");
        clickRadiobutton("раз в 3 месяца");
        chooseDate("2023");
    }

    @Step(value = "Заполнение всех элементов на странице РАСЧЕТ валидными данными для проверки быстрого калькулятора")
    public void setQuickCalculator(String city, String flatSquare, String propertyValue, String finishingValue, List<String> riskLevelList, String paymentPeriod, String yearBuild) {
        chooseElementFromList(this.city, city);
        setFlatSquare(flatSquare);
        chooseElementFromList(this.propertyValue, propertyValue);
        chooseElementFromList(this.finishingValue, finishingValue);
        chooseListElementFromList(risksCovered, riskLevelList);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.elementFromPoint(170, 532).click();");
        clickRadiobutton(paymentPeriod);
        chooseDate(yearBuild);
    }

    @Step(value = "Получение коэфициента в зависимости от выбранного года постройки")
    public BigDecimal getCoefficientForYear(int year) {
        for (Map.Entry<String, Double> entry : yearBuiltCoefficient.entrySet()) {
            String[] years = entry.getKey().split("-");
            int startYear = Integer.parseInt(years[0]);
            int endYear = Integer.parseInt(years[1]);
            if (year >= startYear && year <= endYear) {
                return BigDecimal.valueOf(entry.getValue());
            }
        }
        return BigDecimal.ONE;
    }

    @Step(value = "Получение коэфициента в зависимости от выбранного города")
    public BigDecimal getCoefficientForCity(String city) {
        for (Map.Entry<String, Double> entry : locationCoefficient.entrySet()) {
            String[] cities = entry.getKey().split(", ");
            for (String c : cities) {
                if (c.equals(city)) {
                    return BigDecimal.valueOf(entry.getValue());
                }
            }
        }
        return BigDecimal.ONE;
    }

    @Step(value = "Получение коэфициента в зависимости от выбранного диапозона стоимости конечной отделки")
    public BigDecimal getCoefficientForFinishing(String finishingValue) {
        return BigDecimal.valueOf(finishingCoefficient.get(finishingValue));
    }

    @Step(value = "Получение коэфициента в зависимости от выбранного количества рисков")
    public BigDecimal getCoefficientForRisk(int riskNumber) {
        return BigDecimal.valueOf(riskCoefficient.get(riskNumber));
    }

    @Step(value = "Получение коэфициента в зависимости от выбранного диапозона стоимости имущества")
    public BigDecimal getCoefficientForPropertyValue(String propertyValue) {
        return BigDecimal.valueOf(propertyValueCoefficient.get(propertyValue));
    }

    @Step(value = "Получение коэфициента в зависимости от выбранного периода погашения")
    public BigDecimal getCoefficientForPeriod(String paymentPeriod) {
        return BigDecimal.valueOf(periodCoefficient.get(paymentPeriod));
    }

    @Step(value = "Калькуляция итоговой суммы по заявленной формуле")
    public BigDecimal getCalculationSum(String city, String flatSquare, String propertyValue, String yearBuild, String finishingValue, List<String> riskLevel, String paymentPeriod) {
        BigDecimal baseValue = new BigDecimal("3000.00");
        setQuickCalculator(city, flatSquare, propertyValue, finishingValue, riskLevel, paymentPeriod, yearBuild);
        BigDecimal propertyValueCoeff = getCoefficientForPropertyValue(propertyValue);
        BigDecimal finishingCoeff = getCoefficientForFinishing(finishingValue);
        BigDecimal locationCoeff = getCoefficientForCity(city);
        BigDecimal yearBuiltCoeff = getCoefficientForYear(Integer.parseInt(yearBuild));
        int riskLevelNumber = riskLevel.size();
        BigDecimal riskCoeff = getCoefficientForRisk(riskLevelNumber);
        BigDecimal periodCoeff = getCoefficientForPeriod(paymentPeriod);
        int flatSquareValue = Integer.parseInt(flatSquare);
        BigDecimal expectedSettlement = baseValue
                .multiply(new BigDecimal(flatSquareValue))
                .multiply(finishingCoeff.add(propertyValueCoeff))
                .multiply(locationCoeff.add(yearBuiltCoeff))
                .multiply(riskCoeff) .multiply(periodCoeff);
        return expectedSettlement;
    }

    @Step(value = "Заполнение всех элементов на странице ОФОРМЛЕНИЕ валидными данными")
    public void setFieldValidDate() {
        actions.setFieldValue(firstName, "Наташа");
        actions.setFieldValue(lastName, "Фигурина");
        actions.setFieldValue(middleName, "Алексеевна");
        actions.setFieldValue(dateOfBirth, "18.02.1991");
        actions.setFieldValue(seriesPassport, "1203");
        actions.setFieldValue(numberPassport, "111111");
        actions.setFieldValue(nameFacilityIssued, "Фрунзенским");
        actions.setFieldValue(email, "rutkevichn@mail.ru");
        actions.setFieldValue(phoneNumber, "+7(293)321-54-52");
        actions.setFieldValue(region, "Северный");
        actions.setFieldValue(city_off, "Москва");
        actions.setFieldValue(district, "Северный");
        actions.setFieldValue(street, "Московская");
        actions.setFieldValue(houseNumber, "1");
        actions.setFieldValue(buildNumber, "1");
        actions.setFieldValue(apartNumber, "1");
        actions.setFieldValue(insuranceStartDate, "06.01.2025");
        actions.setFieldValue(insuranceEndDate, "31.01.2025");
        actions.setCheckbox(checkboxАgree, true);
        buttonSend.click();
    }

    @Step(value = "Заполнение инпут-полей")
    public void setFieldValue(WebElement webElement, String value) {
        webElement.click();
        webElement.clear();
        webElement.sendKeys(value);
    }
}
