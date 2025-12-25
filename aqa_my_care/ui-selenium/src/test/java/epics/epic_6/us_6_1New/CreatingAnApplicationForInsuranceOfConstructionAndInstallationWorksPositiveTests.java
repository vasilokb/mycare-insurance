package epics.epic_6.us_6_1New;

import core.BaseTestsNew;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;
import pages.CommercialPropertyInsurancePage;
import pages.CommercialRealEstateCalculationPage;
import pages.MainPageNew;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CreatingAnApplicationForInsuranceOfConstructionAndInstallationWorksPositiveTests extends BaseTestsNew {

    MainPageNew mainPageNew = new MainPageNew();
    CommercialPropertyInsurancePage commercialPropertyInsurancePage = new CommercialPropertyInsurancePage();
    CommercialRealEstateCalculationPage commercialRealEstateCalculationPage = new CommercialRealEstateCalculationPage();

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Даты для доверенности
    LocalDate currentDate = LocalDate.now().plusDays(1);
    String choosingStartDateDocumentDay = currentDate.format(formatter);

    LocalDate futureDay = currentDate.plusMonths(1);
    String choosingEndDateDocument = futureDay.format(formatter);

    // Даты для страховки
    LocalDate currentDateInsurance = LocalDate.now().plusDays(1);
    String choosingInsuranceStartDate = currentDateInsurance.format(formatter);

    LocalDate futureDayInsurance = LocalDate.now().plusYears(1);
    String choosingInsuranceEndDate = futureDayInsurance.format(formatter);

    @Test
    @Description("Позитивный сценарий создания заявки страхование строительно-монтажных работ")
    void applicationForm() {
        mainPageNew.clickToCorporateClientsButton()
                .pointToRisc()
                .clickToInsuranceOfConstructionAndInstallationWorksButton();
        commercialPropertyInsurancePage.clickToSubmitButton();
        commercialRealEstateCalculationPage.selectCityInsuranceDropDownList(CommercialRealEstateCalculationPage.City.ST_PETERSBURG)
                .sendTextToAreaOfThePremisesTextField("120")
                .selectObjectType(CommercialRealEstateCalculationPage.ObjectType.CONSTRUCTION_SITES)
                .selectTypeOfRisc(CommercialRealEstateCalculationPage.TypeOfRisk.COMPREHENSIVE)
                .sendTextToInsuredAmountOfTheObjectTextField("120000")
                .selectPaymentFrequency(CommercialRealEstateCalculationPage.PaymentFrequency.ONCE_EVERY_THREE_MONTHS)
                .clickToSubmitAnApplicationButton()
                .sendDateOfBirth("10101992")
                .sendDateOfBirthIssued("02072013")
                .sendDateIssuedDocument("02072038")
                .choosingADocumentType(CommercialRealEstateCalculationPage.DocumentType.CHARTER)
                .choosingStartDateDocument(choosingStartDateDocumentDay)
                .choosingEndDateDocument(choosingEndDateDocument)
                .sendCountry("Россия")
                .addAttachment()
                .sendInsuranceStartDate(choosingInsuranceStartDate)
                .sendInsuranceEndDate(choosingInsuranceEndDate)
                .sendAgreementCheckbox()
                .clickSendButton();
    }
}
